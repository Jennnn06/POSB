package com.cyber.posb.features;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.cyber.posb.R;
import com.cyber.posb.core.device.UserPrefs;
import com.cyber.posb.features.list.ListFragment;
import com.cyber.posb.features.login.LoginFragment;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Load fragment
        if (savedInstanceState == null) {
            Fragment startFragment = UserPrefs.isLoggedIn(this)
                    ? new ListFragment()
                    : new LoginFragment();

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragmentContainer, startFragment)
                    .commit();
        }
    }
}
