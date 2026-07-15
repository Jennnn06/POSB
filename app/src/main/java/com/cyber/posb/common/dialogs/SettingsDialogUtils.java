package com.cyber.posb.common.dialogs;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.cyber.posb.R;
import com.cyber.posb.core.device.SettingsPrefs;
import com.cyber.posb.core.domain.model.Servers;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;

import java.util.List;

public class SettingsDialogUtils {

    public interface CloudSetupCallback {
        void onSetupEntered(@NonNull String url, @NonNull String branch, @NonNull String cloudId);
    }

    public static void showCloudIDDialog(
            @NonNull Context context,
            List<Servers> servers,
            @NonNull CloudSetupCallback callback
    ) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.dialog_settings, null);

        MaterialAutoCompleteTextView txtServer = view.findViewById(R.id.txtServer);
        TextInputEditText txtBranch = view.findViewById(R.id.txtBranch);
        TextInputEditText txtCloudId = view.findViewById(R.id.txtCloudID);

        // Setup Server Dropdown
        final Servers[] selectedServer = {null};
        if (servers != null && !servers.isEmpty()) {
            String[] serverNames = new String[servers.size()];
            for (int i = 0; i < servers.size(); i++) {
                serverNames[i] = servers.get(i).getServer_name();
            }

            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    context,
                    android.R.layout.simple_dropdown_item_1line,
                    serverNames
            );
            txtServer.setAdapter(adapter);

            selectedServer[0] = servers.get(0);
            txtServer.setText(serverNames[0], false);
            txtServer.setOnItemClickListener((parent, v, position, id) ->
                    selectedServer[0] = servers.get(position)
            );
        }

        // Pre-populate if exist
        String savedBranch = SettingsPrefs.getBranch(context);
        String savedCloudId = SettingsPrefs.getCloudId(context);

        if (!savedBranch.isEmpty()) {
            txtBranch.setText(savedBranch);
        }

        if (!savedCloudId.isEmpty()) {
            txtCloudId.setText(savedCloudId);
        }

        new MaterialAlertDialogBuilder(context)
                .setTitle("Server Configuration")
                .setView(view)
                .setCancelable(false)
                .setPositiveButton("OK", (dialog, which) -> {
                    String url = selectedServer[0] != null ? selectedServer[0].getServer_url() : "";
                    String branch = txtBranch.getText() != null ? txtBranch.getText().toString().trim() : "";
                    String cloudId = txtCloudId.getText() != null ? txtCloudId.getText().toString().trim() : "";

                    if (url.isEmpty()) {
                        url = SettingsPrefs.getServerUrl(context);
                    }

                    if (url.isEmpty() || branch.isEmpty() || cloudId.isEmpty()) {
                        Toast.makeText(context, "All fields are required", Toast.LENGTH_SHORT).show();
                    } else {
                        callback.onSetupEntered(url, branch, cloudId);
                    }
                })
                .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                .show();
    }
}