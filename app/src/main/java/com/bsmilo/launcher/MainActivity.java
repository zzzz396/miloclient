package com.bsmilo.launcher;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bs.cloner.VirtualEngine;
import com.bs.cloner.WhNative;

public final class MainActivity extends Activity {
    private static final String GAME = WhNative.getTargetPackage();
    private static final int BG = 0xff101523, CARD = 0xff1D2535, MINT = 0xffA5F1C7;
    private static final int WHITE = 0xffF4F7FF, MUTED = 0xffB2BED1;
    private TextView status;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setBackgroundColor(BG);
        root.setPadding(dp(24), dp(24), dp(24), dp(24));
        root.setOnApplyWindowInsetsListener((view, insets) -> {
            view.setPadding(dp(24) + insets.getSystemWindowInsetLeft(),
                dp(24) + insets.getSystemWindowInsetTop(),
                dp(24) + insets.getSystemWindowInsetRight(),
                dp(24) + insets.getSystemWindowInsetBottom());
            return insets;
        });
        setContentView(root);
        root.requestApplyInsets();
        try { VirtualEngine.nativeDisableAutofill(root); } catch (Throwable ignored) {}

        TextView mark = text("M", 42, MINT, true);
        mark.setGravity(Gravity.CENTER);
        mark.setBackground(round(CARD, 24));
        root.addView(mark, new LinearLayout.LayoutParams(dp(88), dp(88)));
        root.addView(space(20));
        TextView title = text("BSMILO", 36, WHITE, true);
        title.setGravity(Gravity.CENTER);
        root.addView(title);
        root.addView(space(6));
        TextView subtitle = text("Brawl Stars Launcher", 16, MUTED, false);
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle);
        root.addView(space(32));
        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(dp(20),dp(20),dp(20),dp(20));
        panel.setBackground(round(CARD, 20));
        root.addView(panel, new LinearLayout.LayoutParams(-1,-2));
        panel.addView(text("Brawl Stars", 20, WHITE, true));
        panel.addView(space(8));
        status = text("", 15, MUTED, false);
        status.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);
        panel.addView(status);
        panel.addView(space(20));
        Button button = new Button(this);
        button.setText("LAUNCH");
        button.setTextColor(BG);
        button.setTextSize(17);
        button.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        button.setBackground(round(MINT, 14));
        button.setOnClickListener(v -> launchGame());
        panel.addView(button, new LinearLayout.LayoutParams(-1, dp(56)));
    }

    @Override protected void onResume() {
        super.onResume();
        if (status != null) {
            status.setText(getPackageManager().getLaunchIntentForPackage(GAME) == null
                ? "Oyun telefonda bulunamadı." : "Oyun hazır.");
        }
    }

    private void launchGame() {
        Intent launch = getPackageManager().getLaunchIntentForPackage(GAME);
        if (launch == null) {
            status.setText("Önce resmî Brawl Stars uygulamasını yükle.");
            return;
        }
        try { startActivity(launch); }
        catch (ActivityNotFoundException | SecurityException ex) {
            status.setText("Oyun açılamadı. Resmî uygulamayı kontrol et.");
        }
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
    private View space(int height) {
        View view = new View(this);
        view.setLayoutParams(new LinearLayout.LayoutParams(1, dp(height)));
        return view;
    }
    private TextView text(String value, int size, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        if (bold) view.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return view;
    }
    private GradientDrawable round(int color, int radius) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(dp(radius));
        return bg;
    }
}
