package com.cyber.posb.core.device;

import android.content.Context;
import android.content.SharedPreferences;

public class UserPrefs {
    private static final String PREFS_NAME = "UserPrefs";
    private static final String LOGGED_IN_USERNAME_KEY = "loggedInUsername";

    // Clear prefs
    public static void clearAll(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, android.content.Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
    }

    // User info
    public static boolean isLoggedIn(Context context) {
        String username = getLoggedInUsername(context);
        return username != null && !username.trim().isEmpty();
    }

    public static String getLoggedInUsername(Context context) {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .getString(LOGGED_IN_USERNAME_KEY, "");
    }

    public static void setLoggedInUsername(Context context, String username) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit()
                .putString(LOGGED_IN_USERNAME_KEY, username)
                .apply();
    }
}
