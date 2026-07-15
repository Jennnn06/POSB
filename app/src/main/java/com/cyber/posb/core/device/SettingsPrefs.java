package com.cyber.posb.core.device;

import android.content.Context;
import android.content.SharedPreferences;

public class SettingsPrefs {
    private static final String PREFS_NAME = "SettingsPrefs";
    private static final String SERVER_URL_KEY = "serverURL";
    private static final String BRANCH_KEY = "branch";
    private static final String CLOUD_ID_KEY = "cloudId";

    public static void clearAll(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
    }

    // Server
    public static String getServerUrl(Context context) {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .getString(SERVER_URL_KEY, "");
    }

    public static void setServerUrl(Context context, String server) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit()
                .putString(SERVER_URL_KEY, server)
                .apply();
    }

    // Branch
    public static String getBranch(Context context) {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .getString(BRANCH_KEY, "");
    }

    public static void setBranch(Context context, String branch) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit()
                .putString(BRANCH_KEY, branch)
                .apply();
    }

    // Cloud ID
    public static String getCloudId(Context context) {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .getString(CLOUD_ID_KEY, "");
    }

    public static void setCloudId(Context context, String cloudId) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit()
                .putString(CLOUD_ID_KEY, cloudId)
                .apply();
    }
}
