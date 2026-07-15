package com.cyber.posb.common.dialogs;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentManager;

import com.cyber.posb.R;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class DateDialogUtils {
    public interface DateRangeCallback {
        void onDateRangeSelected(String startDate, String endDate);
    }

    public static void attachDateRangePicker(
            @NonNull FragmentManager fragmentManager,
            @NonNull TextInputEditText startField,
            @NonNull TextInputEditText endField
    ) {
        View.OnClickListener openPicker = v ->
                showDateRangePicker(
                        fragmentManager,
                        (start, end) -> {
                            startField.setText(start);
                            endField.setText(end);
                        }
                );

        startField.setOnClickListener(openPicker);
        endField.setOnClickListener(openPicker);
    }

    public static void showDateRangePicker(
            @NonNull FragmentManager fragmentManager,
            @NonNull DateRangeCallback callback
    ) {
        MaterialDatePicker<Pair<Long, Long>> picker =
                MaterialDatePicker.Builder.dateRangePicker()
                        .setTitleText("Select Date Range")
                        .setSelection(
                                new Pair<>(
                                        MaterialDatePicker.thisMonthInUtcMilliseconds(),
                                        MaterialDatePicker.todayInUtcMilliseconds()
                                )
                        )
                        .build();

        picker.addOnPositiveButtonClickListener(selection -> {
            String startDate = formatDate(selection.first);
            String endDate = formatDate(selection.second);
            callback.onDateRangeSelected(startDate, endDate);
        });

        picker.show(fragmentManager, "DATE_RANGE_PICKER");
    }

    // Helper
    private static String formatDate(long utcMillis) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
        return sdf.format(new Date(utcMillis));
    }
}
