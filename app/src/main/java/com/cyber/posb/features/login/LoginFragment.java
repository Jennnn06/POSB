package com.cyber.posb.features.login;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.cyber.posb.R;
import com.cyber.posb.common.base.BaseResult;
import com.cyber.posb.common.dialogs.SettingsDialogUtils;
import com.cyber.posb.core.device.SettingsPrefs;
import com.cyber.posb.core.device.UserPrefs;
import com.cyber.posb.core.domain.model.Servers;
import com.cyber.posb.features.list.ListFragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.List;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class LoginFragment extends Fragment {
    private TextInputEditText usernameText, passwordText;
    private TextView settingsText;
    private MaterialButton loginButton;
    private LoginViewModel viewModel;

    // Data
    private List<Servers> serversList = null;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        init(view);
        setupObservers();
        setupListeners();
    }

    private void init(View view) {
        usernameText = view.findViewById(R.id.txtUsername);
        passwordText = view.findViewById(R.id.txtPassword);
        settingsText = view.findViewById(R.id.txtSettings);
        loginButton = view.findViewById(R.id.btnLogin);
        viewModel = new ViewModelProvider(this).get(LoginViewModel.class);
    }

    private void setupObservers() {
        viewModel.getServers().observe(getViewLifecycleOwner(), servers -> {
            if (servers == null || servers.isEmpty()) return;

            serversList = servers;
        });
    }

    private void setupListeners() {
        settingsText.setOnClickListener(v -> onSettingsClick());

        loginButton.setOnClickListener(v -> onLoginClick());
    }

    // Click handlers
    private void onSettingsClick() {
        SettingsDialogUtils.showCloudIDDialog(requireContext(), serversList, (url, branch, cloudId) -> {
            SettingsPrefs.setServerUrl(requireContext(), url);
            SettingsPrefs.setBranch(requireContext(), branch);
            SettingsPrefs.setCloudId(requireContext(), cloudId);
        });
    }

    private void onLoginClick() {
        String username = usernameText.getText() != null ? usernameText.getText().toString().trim() : "";
        String password = passwordText.getText() != null ? passwordText.getText().toString().trim() : "";

        // Validations
        if (username.isEmpty()) {
            usernameText.setError("Username is required.");
            usernameText.requestFocus();
            return;
        }
        if (password.isEmpty()) {
            passwordText.setError("Password is required.");
            passwordText.requestFocus();
            return;
        }

        String branch = SettingsPrefs.getBranch(requireContext());
        if (branch.trim().isEmpty()) {
            Toast.makeText(requireContext(), "Branch is not configured. Please set it up first.", Toast.LENGTH_SHORT).show();
            return;
        }

        loginButton.setEnabled(false);

        // Execute login
        viewModel.login(branch, username, password, result -> {
            if (!isAdded()) return;

            requireActivity().runOnUiThread(() -> {
                loginButton.setEnabled(true);

                if (result.getStatus() == BaseResult.Status.SUCCESS) {
                    UserPrefs.setLoggedInUsername(requireContext(), username);

                    requireActivity().getSupportFragmentManager()
                            .beginTransaction()
                            .replace(R.id.fragmentContainer, new ListFragment())
                            .commit();
                } else {
                    Toast.makeText(requireContext(), result.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        });
    }
}
