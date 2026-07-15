package com.cyber.posb.features.list;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.MenuProvider;
import androidx.fragment.app.Fragment;

import com.cyber.posb.R;
import com.cyber.posb.common.dialogs.DateDialogUtils;
import com.cyber.posb.core.device.UserPrefs;
import com.cyber.posb.features.login.LoginFragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class ListFragment extends Fragment {
    private TextInputEditText startDateText, endDateText;
    private ImageButton searchButton;
    private MaterialButton applyButton;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        createMenu();
        init(view);
        setupListeners();
    }

    private void createMenu() {
        requireActivity().addMenuProvider(new MenuProvider() {
            @Override
            public void onCreateMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
                menuInflater.inflate(R.menu.list_menu, menu);
            }

            @Override
            public boolean onMenuItemSelected(@NonNull MenuItem menuItem) {
                if (menuItem.getItemId() == R.id.itmLogout) {
                    UserPrefs.clearAll(requireContext());
                    requireActivity().getSupportFragmentManager()
                            .beginTransaction()
                            .replace(R.id.fragmentContainer, new LoginFragment())
                            .commit();
                    return true;
                }
                return false;
            }
        }, getViewLifecycleOwner());
    }

    private void init(View view) {
        Toolbar toolbar = view.findViewById(R.id.toolbar);
        toolbar.setTitle("Sales List");
        ((AppCompatActivity) requireActivity()).setSupportActionBar(toolbar);

        startDateText = view.findViewById(R.id.txtStartDate);
        endDateText = view.findViewById(R.id.txtEndDate);
        searchButton = view.findViewById(R.id.btnSearch);
        applyButton = view.findViewById(R.id.btnApply);
    }

    private void setupListeners() {
        DateDialogUtils.attachDateRangePicker(getParentFragmentManager(), startDateText, endDateText);
    }

}
