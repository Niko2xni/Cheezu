package com.fengsu.cheezu;

import android.content.Context;
import android.content.SharedPreferences;

public class ThemeManager {
    public static final int THEME_FUN = 0;
    public static final int THEME_MINIMALISTIC = 1;

    private static final String PREF_NAME = "theme";
    private static final String KEY_THEME = "theme";

    // Save the selected theme to SharedPreferences
    public static void setThemePref(Context context, int theme) {
        SharedPreferences.Editor editor = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE).edit();
        editor.putInt(KEY_THEME, theme);
        editor.apply();
    }

    // Retrieve the saved theme, default to FUN
    public static int getThemePref(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getInt(KEY_THEME, THEME_FUN);
    }

    // Apply the correct theme based on activity and saved preference
    public static void applyTheme(Context context) {
        int theme = getThemePref(context);
        String activityName = context.getClass().getSimpleName();

        switch (activityName) {
            case "MainActivity":
                context.setTheme(theme == THEME_FUN ? R.style.Theme1_Main : R.style.Theme2_Main);
                break;
            case "LoadingActivity":
                context.setTheme(theme == THEME_FUN ? R.style.Theme1_Loading : R.style.Theme2_Loading);
                break;
            case "Camerax":
                context.setTheme(theme == THEME_FUN ? R.style.Theme1_Camerax : R.style.Theme2_Camerax);
                break;
            case "Settings":
                context.setTheme(theme == THEME_FUN ? R.style.Theme1_Settings : R.style.Theme2_Settings);
                break;
            case "AboutUs":
                context.setTheme(theme == THEME_FUN ? R.style.Theme1_AboutUs : R.style.Theme2_AboutUs);
                break;
            case "Filters":
                context.setTheme(theme == THEME_FUN ? R.style.Theme1_Filters : R.style.Theme2_Filters);
                break;
            case "Description":
                context.setTheme(theme == THEME_FUN ? R.style.Theme1_Description : R.style.Theme2_Description);
                break;
            case "Developers":
                context.setTheme(theme == THEME_FUN ? R.style.Theme1_Developers : R.style.Theme2_Developers);
                break;
            case "ToolUsed":
                context.setTheme(theme == THEME_FUN ? R.style.Theme1_ToolUsed : R.style.Theme2_ToolUsed);
                break;
            default:
                context.setTheme(R.style.BaseAppTheme);
                break;
        }
    }
}

