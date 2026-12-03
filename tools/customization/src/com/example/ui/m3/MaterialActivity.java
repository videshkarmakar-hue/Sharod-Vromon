package com.example.ui.m3;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;

import com.example.ui.settings.AppPrefs;

/** Launcher host for the Material 3 shell. */
public final class MaterialActivity extends Activity {

    private Shell shell;
    private long lastBackAt = 0L;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppPrefs.init(this);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        applyWindow();
        try {
            shell = new Shell(this);
            setContentView(shell.build());
        } catch (Throwable error) {
            android.util.Log.e("SharodVromon", "Shell failed to initialise", error);
            try {
                Intent fallback = new Intent();
                fallback.setClassName(this, "com.example.MainActivity");
                fallback.putExtra("full_guide", true);
                startActivity(fallback);
            } catch (Throwable ignored) {}
            finish();
            return;
        }

        if (Build.VERSION.SDK_INT >= 33) {
            try {
                getOnBackInvokedDispatcher().registerOnBackInvokedCallback(
                        android.window.OnBackInvokedDispatcher.PRIORITY_DEFAULT,
                        new android.window.OnBackInvokedCallback() {
                            @Override
                            public void onBackInvoked() {
                                handleBack();
                            }
                        });
            } catch (Throwable ignored) {}
        }
    }

    private void applyWindow() {
        Window window = getWindow();
        boolean dark = AppPrefs.darkMode();
        int canvas = dark ? 0xFF11131B : 0xFFF9FAFF;
        window.setBackgroundDrawable(new ColorDrawable(canvas));
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                window.setStatusBarColor(Color.TRANSPARENT);
                window.setNavigationBarColor(Color.TRANSPARENT);
                WindowInsetsController controller = window.getInsetsController();
                if (controller != null) {
                    int light = WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                            | WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS;
                    controller.setSystemBarsAppearance(dark ? 0 : light, light);
                }
            } catch (Throwable ignored) {}
        } else {
            try {
                window.setStatusBarColor(canvas);
                window.setNavigationBarColor(dark ? 0xFF14161F : 0xFFFFFFFF);
                int flags = 0;
                if (!dark) {
                    flags = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
                    if (Build.VERSION.SDK_INT >= 26) {
                        flags |= View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
                    }
                }
                window.getDecorView().setSystemUiVisibility(flags);
            } catch (Throwable ignored) {}
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            Class<?> gate = Class.forName("com.example.update.UpdateGate");
            gate.getMethod("check", Activity.class).invoke(null, this);
        } catch (Throwable ignored) {
            // An update check must never block the guide.
        }
    }

    @Override
    public void onBackPressed() {
        handleBack();
    }

    private void handleBack() {
        long now = android.os.SystemClock.uptimeMillis();
        if (now - lastBackAt < 320L) return;
        lastBackAt = now;
        if (shell != null && shell.onBack()) return;
        finish();
    }
}
