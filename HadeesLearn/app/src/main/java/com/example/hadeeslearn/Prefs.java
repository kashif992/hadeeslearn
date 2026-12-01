package com.example.hadeeslearn;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatDelegate;

/** App settings stored in SharedPreferences. */
public class Prefs {
    private static SharedPreferences p(Context c) { return c.getSharedPreferences("settings", Context.MODE_PRIVATE); }

    public static boolean dark(Context c) { return p(c).getBoolean("dark", false); }
    public static void setDark(Context c, boolean v) { p(c).edit().putBoolean("dark", v).apply(); }
    public static boolean showTr(Context c) { return p(c).getBoolean("show_tr", true); }
    public static void setShowTr(Context c, boolean v) { p(c).edit().putBoolean("show_tr", v).apply(); }
    public static int arabicSize(Context c) { return p(c).getInt("ar_size", 28); }
    public static void setArabicSize(Context c, int v) { p(c).edit().putInt("ar_size", v).apply(); }
    public static int lastRead(Context c) { return p(c).getInt("last_read_hadith", 1); }
    public static void setLastRead(Context c, int number) { p(c).edit().putInt("last_read_hadith", number).apply(); }

    public static void applyTheme(Context c) {
        SharedPreferences prefs = p(c);
        if (!prefs.contains("dark")) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
        } else {
            AppCompatDelegate.setDefaultNightMode(dark(c) ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
        }
    }
}
