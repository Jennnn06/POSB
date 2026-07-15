package com.cyber.posb.core.data.network._config.interceptors;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;

import com.cyber.posb.core.data.network._config.ApiConfig;
import com.cyber.posb.core.device.SettingsPrefs;

import java.io.IOException;

import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/**
 * An interceptor that dynamically updates the base URL of outgoing requests
 * based on the current URL stored in TerminalPrefs.
 */
public class BaseUrlInterceptor implements Interceptor {
    private static final String TAG = "BaseUrlInterceptor";
    private final Context context;

    public BaseUrlInterceptor(Context context) {
        this.context = context;
    }

    @NonNull
    @Override
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        HttpUrl oldUrl = request.url();

        // 1. Intercept if it's our placeholder OR if it already contains the API path
        if (!shouldIntercept(oldUrl)) {
            return chain.proceed(request);
        }

        // 2. Get validated base URL from Prefs
        HttpUrl newBase = getValidatedBaseUrl();
        if (newBase == null) {
            // If no URL is set, we can't redirect. 
            // Requests to 'placeholder' will likely fail with UnknownHostException here.
            return chain.proceed(request);
        }

        // 3. Rebuild the URL using the new base
        HttpUrl newUrl = rebuildUrl(oldUrl, newBase);
        
        Log.d(TAG, "Redirecting: " + oldUrl + " -> " + newUrl);
        
        return chain.proceed(request.newBuilder().url(newUrl).build());
    }

    private boolean shouldIntercept(HttpUrl url) {
        String host = url.host();
        String path = url.encodedPath();
        // Catch the placeholder host OR any path that's already meant for the API
        return host.equals("placeholder") || path.contains(ApiConfig.API_PATH);
    }

    private HttpUrl getValidatedBaseUrl() {
        String baseUrl = SettingsPrefs.getServerUrl(context);

        if (baseUrl == null || baseUrl.trim().isEmpty()) {
            return null;
        }

        baseUrl = baseUrl.trim();

        // Ensure scheme exists (default to http if missing)
        if (!baseUrl.toLowerCase().startsWith("http://") && !baseUrl.toLowerCase().startsWith("https://")) {
            baseUrl = "http://" + baseUrl;
        }

        // Ensure trailing slash
        if (!baseUrl.endsWith("/")) {
            baseUrl += "/";
        }

        // Build the full API base (e.g., http://192.168.1.1/SPELUNKER/back/v2/api/)
        return HttpUrl.parse(baseUrl + ApiConfig.API_PATH);
    }

    private HttpUrl rebuildUrl(HttpUrl oldUrl, HttpUrl newBase) {
        String oldPath = oldUrl.encodedPath();
        String relativePath = extractRelativePath(oldPath);

        HttpUrl.Builder builder = newBase.newBuilder();
        
        // Add the endpoint (e.g., "validate-cloud-id")
        if (!relativePath.isEmpty()) {
            builder.addPathSegments(relativePath);
        }

        return builder.encodedQuery(oldUrl.encodedQuery())
                .build();
    }

    private String extractRelativePath(String oldPath) {
        int index = oldPath.indexOf(ApiConfig.API_PATH);
        if (index != -1) {
            // If API_PATH is already there, get what's after it
            String relative = oldPath.substring(index + ApiConfig.API_PATH.length());
            return relative.replaceAll("^/", "");
        }
        // If it's a direct call to placeholder (e.g., /validate-cloud-id)
        return oldPath.replaceAll("^/", "");
    }
}
