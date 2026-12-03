package com.example.data.update;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import kotlin.Result;
import kotlin.ResultKt;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Normalises a GitHub release JSON object into the app's UpdateManifest.
 *
 * Returns a Kotlin Result (unboxed / constructor-impl form) so the existing
 * UpdateRepository can consume it without changes.
 */
public final class GithubReleaseParser {

    private GithubReleaseParser() {
    }

    private static Object failure(String message) {
        return Result.constructorImpl(ResultKt.createFailure(new IllegalArgumentException(message)));
    }

    public static Object parse(JSONObject json) {
        try {
            String tag = json.optString("tag_name", "").trim();
            if (tag.length() == 0) {
                tag = json.optString("name", "").trim();
            }
            if (tag.length() == 0) {
                return failure("Unable to check for updates: Missing release tag.");
            }

            String body = json.optString("body", "");

            long versionCode = -1L;
            Matcher matcher = Pattern.compile("versionCode\\s*[:=]\\s*(\\d+)").matcher(body);
            if (matcher.find()) {
                try {
                    versionCode = Long.parseLong(matcher.group(1));
                } catch (NumberFormatException ignored) {
                    versionCode = -1L;
                }
            }
            if (versionCode <= 0L) {
                String digits = tag.replaceAll("[^0-9]", "");
                if (digits.length() > 0) {
                    try {
                        versionCode = Long.parseLong(digits);
                    } catch (NumberFormatException ignored) {
                        versionCode = -1L;
                    }
                }
            }
            if (versionCode <= 0L) {
                return failure("Unable to check for updates: Release is missing a valid versionCode.");
            }

            String signedApk = "";
            String fallbackApk = "";
            JSONArray assets = json.optJSONArray("assets");
            if (assets != null) {
                for (int i = 0; i < assets.length(); i++) {
                    JSONObject asset = assets.optJSONObject(i);
                    if (asset == null) continue;
                    String name = asset.optString("name", "");
                    String url = asset.optString("browser_download_url", "");
                    if (name.length() == 0 || url.length() == 0) continue;
                    String lower = name.toLowerCase();
                    if (!lower.endsWith(".apk")) continue;
                    if (!url.toLowerCase().startsWith("https://")) continue;
                    if (lower.contains("unsigned") || lower.contains("unaligned")) continue;
                    if (lower.contains("signed")) {
                        signedApk = url;
                        break;
                    }
                    if (fallbackApk.length() == 0) {
                        fallbackApk = url;
                    }
                }
            }
            String apkUrl = signedApk.length() > 0 ? signedApk : fallbackApk;
            if (apkUrl.length() == 0) {
                return failure("A new update (" + tag
                        + ") is available, but this release does not include a direct APK download. Please try again later.");
            }

            List<String> notes = new ArrayList<String>();
            String trimmed = body.trim();
            if (trimmed.length() > 0) {
                String[] lines = trimmed.split("\\r?\\n");
                for (int i = 0; i < lines.length && notes.size() < 10; i++) {
                    String line = lines[i].trim();
                    if (line.length() > 0) {
                        notes.add(line);
                    }
                }
            }

            boolean mandatory = json.optBoolean("mandatory", false);
            UpdateManifest manifest = new UpdateManifest(tag, versionCode, apkUrl, notes, mandatory);
            return Result.constructorImpl(manifest);
        } catch (Throwable t) {
            return Result.constructorImpl(
                    ResultKt.createFailure(
                            new IllegalArgumentException("Unable to check for updates: Invalid GitHub release metadata.", t)));
        }
    }
}
