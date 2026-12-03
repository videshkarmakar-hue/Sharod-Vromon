package com.example.update;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Launch-time update gate.
 *
 * Checks the latest GitHub release in the background. When the release is newer
 * than the installed build and carries a direct .apk asset, a non-cancellable
 * dialog is shown. The dialog downloads the APK in-app and hands it straight to
 * the system installer. The user is never sent to GitHub and cannot skip a
 * confirmed update.
 */
public final class UpdateGate {

    private static final String API_URL =
            "https://api.github.com/repos/videshkarmakar-hue/Sharod-Vromon/releases/latest";
    private static final String USER_AGENT = "Sharod-Vromon-Updater";
    private static final long CHECK_THROTTLE_MS = 5L * 60L * 1000L;

    private static final Object LOCK = new Object();
    private static final Handler MAIN = new Handler(Looper.getMainLooper());

    private static volatile boolean fetching = false;
    private static volatile long lastCheckAt = 0L;
    private static WeakReference<AlertDialog> activeDialog = new WeakReference<>(null);

    private UpdateGate() {
    }

    /** Manual check from the UI: ignores the throttle window. */
    public static void checkNow(Activity activity) {
        lastCheckAt = 0L;
        check(activity);
    }

    /** Call from Activity.onResume(). Safe to call repeatedly. */
    public static void check(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()) {
            return;
        }
        AlertDialog showing = activeDialog.get();
        if (showing != null && showing.isShowing()) {
            return;
        }
        long now = System.currentTimeMillis();
        synchronized (LOCK) {
            if (fetching) {
                return;
            }
            if (now - lastCheckAt < CHECK_THROTTLE_MS) {
                return;
            }
            fetching = true;
            lastCheckAt = now;
        }

        final Activity host = activity;
        Thread worker = new Thread(new Runnable() {
            @Override
            public void run() {
                Release release = null;
                try {
                    release = fetchLatest();
                } catch (Throwable ignored) {
                    // A failed check must never block the app.
                }
                final Release found = release;
                MAIN.post(new Runnable() {
                    @Override
                    public void run() {
                        synchronized (LOCK) {
                            fetching = false;
                        }
                        if (host.isFinishing()) {
                            return;
                        }
                        if (Build.VERSION.SDK_INT >= 17 && host.isDestroyed()) {
                            return;
                        }
                        if (found == null || found.apkUrl == null) {
                            return;
                        }
                        if (found.versionCode <= installedVersionCode(host)) {
                            return;
                        }
                        try {
                            showDialog(host, found);
                        } catch (Throwable ignored) {
                            // Never let the gate take the app down.
                        }
                    }
                });
            }
        }, "update-gate-check");
        worker.setDaemon(true);
        worker.start();
    }

    /* ------------------------------------------------------------------ */
    /* GitHub                                                             */
    /* ------------------------------------------------------------------ */

    private static Release fetchLatest() throws Exception {
        HttpURLConnection connection = (HttpURLConnection) new URL(API_URL).openConnection();
        connection.setConnectTimeout(10000);
        connection.setReadTimeout(15000);
        connection.setInstanceFollowRedirects(true);
        connection.setRequestProperty("Accept", "application/vnd.github+json");
        connection.setRequestProperty("User-Agent", USER_AGENT);
        try {
            int status = connection.getResponseCode();
            if (status != 200) {
                throw new IOException("HTTP " + status);
            }
            String json = readAll(connection.getInputStream());
            JSONObject release = new JSONObject(json);

            String tag = release.optString("tag_name", "").trim();
            if (tag.length() == 0) {
                tag = release.optString("name", "").trim();
            }
            if (tag.length() == 0) {
                return null;
            }
            String notes = release.optString("body", "");
            long versionCode = parseVersionCode(notes, tag);
            if (versionCode <= 0L) {
                return null;
            }
            String apkUrl = pickApkUrl(release.optJSONArray("assets"));
            return new Release(tag, versionCode, apkUrl);
        } finally {
            connection.disconnect();
        }
    }

    private static long parseVersionCode(String notes, String tag) {
        Matcher matcher = Pattern
                .compile("versionCode\\s*[:=]\\s*(\\d+)", Pattern.CASE_INSENSITIVE)
                .matcher(notes == null ? "" : notes);
        if (matcher.find()) {
            try {
                long value = Long.parseLong(matcher.group(1));
                if (value > 0L) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // fall through to the tag digits
            }
        }
        String digits = tag.replaceAll("[^0-9]", "");
        if (digits.length() == 0 || digits.length() > 18) {
            return -1L;
        }
        try {
            return Long.parseLong(digits);
        } catch (NumberFormatException ignored) {
            return -1L;
        }
    }

    private static String pickApkUrl(JSONArray assets) {
        if (assets == null) {
            return null;
        }
        String fallback = null;
        for (int i = 0; i < assets.length(); i++) {
            JSONObject asset = assets.optJSONObject(i);
            if (asset == null) {
                continue;
            }
            String name = asset.optString("name", "");
            String url = asset.optString("browser_download_url", "");
            if (name.length() == 0 || url.length() == 0) {
                continue;
            }
            String lower = name.toLowerCase();
            if (!lower.endsWith(".apk") || !url.startsWith("https://")) {
                continue;
            }
            if (lower.contains("unsigned") || lower.contains("unaligned")) {
                continue;
            }
            if (lower.contains("signed")) {
                return url;
            }
            if (fallback == null) {
                fallback = url;
            }
        }
        return fallback;
    }

    private static String readAll(InputStream stream) throws IOException {
        try {
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            byte[] chunk = new byte[8192];
            int read;
            while ((read = stream.read(chunk)) != -1) {
                buffer.write(chunk, 0, read);
            }
            return buffer.toString("UTF-8");
        } finally {
            try {
                stream.close();
            } catch (IOException ignored) {
                // nothing useful to do
            }
        }
    }

    /* ------------------------------------------------------------------ */
    /* Dialog                                                             */
    /* ------------------------------------------------------------------ */

    private static void showDialog(final Activity activity, final Release release) {
        final boolean dark = (activity.getResources().getConfiguration().uiMode
                & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
        final int background = dark ? 0xFF21253A : 0xFFFFFFFF;
        final int foreground = dark ? 0xFFEDEFFA : 0xFF20243D;
        final int muted = dark ? 0xFF9CA3C0 : 0xFF8A90A6;
        final int accent = dark ? 0xFF8F93FF : 0xFF5B5FEF;

        final File updatesDir = new File(activity.getCacheDir(), "updates");
        if (!updatesDir.exists()) {
            updatesDir.mkdirs();
        }
        final File apkFile = new File(updatesDir, "update.apk");

        FrameLayout frame = new FrameLayout(activity);
        frame.setPadding(dp(activity, 18), dp(activity, 18), dp(activity, 18), dp(activity, 18));

        LinearLayout root = new LinearLayout(activity);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(activity, 22), dp(activity, 22), dp(activity, 22), dp(activity, 20));
        GradientDrawable panel = new GradientDrawable();
        panel.setColor(background);
        panel.setCornerRadius(dp(activity, 24));
        root.setBackground(panel);
        frame.addView(root, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView kicker = makeText(activity, "UPDATE AVAILABLE", 10, accent, Typeface.BOLD);
        kicker.setLetterSpacing(0.18f);
        root.addView(kicker, wrap());

        TextView title = makeText(activity, "Update required", 22, foreground, Typeface.BOLD);
        title.setPadding(0, dp(activity, 9), 0, dp(activity, 9));
        root.addView(title, wrap());

        String installedName = installedVersionName(activity);
        TextView body = makeText(activity,
                "Version " + release.versionName + " is ready. You are on " + installedName
                        + ". Install it now to keep using the app.",
                13, muted, Typeface.NORMAL);
        body.setLineSpacing(dp(activity, 3), 1f);
        root.addView(body, wrap());

        final ProgressBar progress = new ProgressBar(
                activity, null, android.R.attr.progressBarStyleHorizontal);
        progress.setMax(100);
        progress.setProgress(0);
        progress.setVisibility(View.GONE);
        try {
            progress.setProgressTintList(android.content.res.ColorStateList.valueOf(accent));
            progress.setProgressBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(dark ? 0xFF2E3350 : 0xFFE6E7F2));
        } catch (Throwable ignored) {}
        LinearLayout.LayoutParams progressParams =
                new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(activity, 4));
        progressParams.topMargin = dp(activity, 18);
        root.addView(progress, progressParams);

        final TextView status = makeText(activity, "", 12, muted, Typeface.NORMAL);
        status.setVisibility(View.GONE);
        LinearLayout.LayoutParams statusParams = wrap();
        statusParams.topMargin = dp(activity, 10);
        root.addView(status, statusParams);

        final Button action = new Button(activity);
        action.setText("Update now");
        action.setTextColor(Color.WHITE);
        action.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        action.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        action.setAllCaps(false);
        action.setLetterSpacing(0.01f);
        action.setMinHeight(0);
        action.setMinimumHeight(0);
        action.setPadding(dp(activity, 18), dp(activity, 15), dp(activity, 18), dp(activity, 15));
        GradientDrawable buttonBackground = new GradientDrawable();
        buttonBackground.setColor(accent);
        buttonBackground.setCornerRadius(dp(activity, 16));
        action.setBackground(buttonBackground);
        LinearLayout.LayoutParams actionParams =
                new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT);
        actionParams.topMargin = dp(activity, 16);
        root.addView(action, actionParams);

        final AlertDialog dialog = new AlertDialog.Builder(activity)
                .setView(frame)
                .setCancelable(false)
                .create();
        dialog.setCanceledOnTouchOutside(false);
        dialog.setOnDismissListener(d -> activeDialog = new WeakReference<>(null));
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().setDimAmount(0.5f);
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT);
            dialog.getWindow().setSoftInputMode(
                    WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);
        }
        // Consume the back key so the update cannot be skipped.
        dialog.setOnKeyListener((d, keyCode, event) ->
                keyCode == android.view.KeyEvent.KEYCODE_BACK
                        && event.getAction() == android.view.KeyEvent.ACTION_DOWN);

        activeDialog = new WeakReference<>(dialog);
        // Re-check on the next resume if this dialog ever goes away (for example
        // after an activity recreation) so a required update is never dropped.
        lastCheckAt = 0L;
        dialog.show();

        action.setOnClickListener(v -> {
            if (apkFile.exists() && apkFile.length() > 0) {
                String cachedError = validate(activity, apkFile);
                if (cachedError == null) {
                    if (canInstall(activity)) {
                        install(activity, apkFile, status, action);
                    } else {
                        openInstallPermission(activity);
                        watchInstallPermission(activity, dialog, apkFile, status, action);
                    }
                    return;
                }
                // Stale or invalid cached APK (e.g. older build from previous loop).
                apkFile.delete();
            }
            startDownload(activity, release.apkUrl, apkFile, progress, status, action);
        });
    }

    private static void startDownload(final Activity activity, final String url,
                                      final File target, final ProgressBar progress,
                                      final TextView status, final Button action) {
        action.setEnabled(false);
        action.setText("Downloading...");
        progress.setVisibility(View.VISIBLE);
        progress.setIndeterminate(true);
        status.setVisibility(View.VISIBLE);
        status.setText("Starting download...");

        final File temp = new File(target.getParentFile(), "update.apk.part");
        Thread worker = new Thread(new Runnable() {
            @Override
            public void run() {
                String error = null;
                try {
                    download(url, temp, progress, status);
                    if (target.exists()) {
                        target.delete();
                    }
                    if (!temp.renameTo(target)) {
                        throw new IOException("Could not finalise the download.");
                    }
                    String validation = validate(activity, target);
                    if (validation != null) {
                        target.delete();
                        throw new IOException(validation);
                    }
                } catch (Throwable t) {
                    if (temp.exists()) {
                        temp.delete();
                    }
                    error = t.getMessage();
                    if (error == null || error.length() == 0) {
                        error = "Download failed.";
                    }
                }
                final String failure = error;
                MAIN.post(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            progress.setIndeterminate(false);
                            if (failure == null) {
                                progress.setProgress(100);
                                status.setText("Download complete.");
                                if (canInstall(activity)) {
                                    install(activity, target, status, action);
                                } else {
                                    action.setEnabled(true);
                                    action.setText("Allow installs");
                                    status.setText(
                                            "Allow installs from this app to finish the update.");
                                }
                            } else {
                                progress.setVisibility(View.GONE);
                                action.setEnabled(true);
                                action.setText("Retry");
                                status.setText(failure
                                        + " Check your connection and try again.");
                            }
                        } catch (Throwable ignored) {
                            // The dialog may already be gone.
                        }
                    }
                });
            }
        }, "update-gate-download");
        worker.setDaemon(true);
        worker.start();
    }

    private static void download(String url, File temp, final ProgressBar progress,
                                 final TextView status) throws IOException {
        HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
        connection.setConnectTimeout(15000);
        connection.setReadTimeout(60000);
        connection.setInstanceFollowRedirects(true);
        connection.setRequestProperty("User-Agent", USER_AGENT);
        try {
            int code = connection.getResponseCode();
            if (code != 200) {
                throw new IOException("Download failed (HTTP " + code + ").");
            }
            final long total = connection.getContentLengthLong();
            InputStream input = connection.getInputStream();
            FileOutputStream output = new FileOutputStream(temp);
            try {
                byte[] buffer = new byte[16384];
                long written = 0L;
                int read;
                while ((read = input.read(buffer)) != -1) {
                    output.write(buffer, 0, read);
                    written += read;
                    final int percent = total > 0L
                            ? (int) Math.min(100L, (written * 100L) / total)
                            : -1;
                    MAIN.post(new Runnable() {
                        @Override
                        public void run() {
                            if (percent >= 0) {
                                progress.setIndeterminate(false);
                                progress.setProgress(percent);
                                status.setText(percent + "% downloaded");
                            }
                        }
                    });
                }
                output.flush();
            } finally {
                try {
                    output.close();
                } catch (IOException ignored) {
                    // nothing useful to do
                }
                try {
                    input.close();
                } catch (IOException ignored) {
                    // nothing useful to do
                }
            }
        } finally {
            connection.disconnect();
        }
    }

    private static String validate(Activity activity, File apk) {
        if (!apk.exists() || apk.length() == 0L) {
            return "The downloaded update file is empty.";
        }
        PackageManager pm = activity.getPackageManager();
        PackageInfo info = pm.getPackageArchiveInfo(apk.getAbsolutePath(), 0);
        if (info == null) {
            return "The downloaded update file is not a valid APK.";
        }
        if (!activity.getPackageName().equals(info.packageName)) {
            return "The downloaded update belongs to a different app.";
        }
        long code = Build.VERSION.SDK_INT >= 28
                ? info.getLongVersionCode()
                : info.versionCode;
        if (code <= installedVersionCode(activity)) {
            return "The downloaded build is not newer than the installed app.";
        }
        return null;
    }

    private static void watchInstallPermission(final Activity activity, final AlertDialog dialog,
                                               final File apk, final TextView status,
                                               final Button action) {
        final Handler handler = new Handler(Looper.getMainLooper());
        final int[] attempts = {0};
        Runnable watch = new Runnable() {
            @Override
            public void run() {
                if (!dialog.isShowing()) {
                    return;
                }
                if (canInstall(activity)) {
                    action.setEnabled(true);
                    action.setText("Install update");
                    status.setText("Permission granted. Finishing the update.");
                    install(activity, apk, status, action);
                    return;
                }
                attempts[0]++;
                if (attempts[0] < 150) {
                    handler.postDelayed(this, 800L);
                }
            }
        };
        handler.postDelayed(watch, 800L);
    }

    private static void openInstallPermission(Activity activity) {
        try {
            Intent intent = new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES);
            intent.setData(Uri.parse("package:" + activity.getPackageName()));
            activity.startActivity(intent);
        } catch (Throwable ignored) {
            // Some OEM builds do not expose this screen; the installer still
            // asks for the permission when it is launched.
        }
    }

    private static boolean canInstall(Activity activity) {
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        try {
            return activity.getPackageManager().canRequestPackageInstalls();
        } catch (Throwable ignored) {
            return true;
        }
    }

    private static void install(Activity activity, File apk, TextView status, Button action) {
        try {
            Class<?> provider = Class.forName("androidx.core.content.FileProvider");
            Method getUriForFile = provider.getMethod(
                    "getUriForFile", Context.class, String.class, File.class);
            Uri uri = (Uri) getUriForFile.invoke(
                    null, activity, activity.getPackageName() + ".fileprovider", apk);

            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setDataAndType(uri, "application/vnd.android.package-archive");
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            activity.startActivity(intent);

            action.setEnabled(true);
            action.setText("Install again");
            status.setText("Complete the install in the system dialog to continue.");
        } catch (Throwable t) {
            action.setEnabled(true);
            action.setText("Retry install");
            String message = t.getMessage();
            status.setText("Could not open the installer"
                    + (message == null || message.length() == 0 ? "." : ": " + message));
        }
    }

    /* ------------------------------------------------------------------ */
    /* Helpers                                                            */
    /* ------------------------------------------------------------------ */

    private static long installedVersionCode(Context context) {
        try {
            PackageInfo info = context.getPackageManager()
                    .getPackageInfo(context.getPackageName(), 0);
            return Build.VERSION.SDK_INT >= 28 ? info.getLongVersionCode() : info.versionCode;
        } catch (Throwable ignored) {
            return 0L;
        }
    }

    private static String installedVersionName(Context context) {
        try {
            PackageInfo info = context.getPackageManager()
                    .getPackageInfo(context.getPackageName(), 0);
            if (info.versionName != null && info.versionName.length() > 0) {
                return info.versionName;
            }
        } catch (Throwable ignored) {
            // fall through
        }
        return "the current build";
    }

    private static TextView makeText(Context context, String value, int sizeSp,
                                     int color, int style) {
        TextView view = new TextView(context);
        view.setText(value);
        view.setTextSize(TypedValue.COMPLEX_UNIT_SP, sizeSp);
        view.setTextColor(color);
        view.setTypeface(Typeface.create("sans-serif", style));
        return view;
    }

    private static LinearLayout.LayoutParams wrap() {
        return new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    private static int dp(Context context, int value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }

    private static final class Release {
        final String versionName;
        final long versionCode;
        final String apkUrl;

        Release(String versionName, long versionCode, String apkUrl) {
            this.versionName = versionName;
            this.versionCode = versionCode;
            this.apkUrl = apkUrl;
        }
    }
}
