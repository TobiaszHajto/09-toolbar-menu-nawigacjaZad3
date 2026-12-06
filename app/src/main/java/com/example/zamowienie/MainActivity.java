package com.example.zamowienie;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private EditText etName;
    private View sectionForm;
    private View sectionSettings;

    private SwitchCompat swNotifications;
    private SwitchCompat swDark;
    private SwitchCompat swSound;
    private SwitchCompat swAutoSave;
    private TextView tvSettingsSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        setTitle(R.string.title_form);

        etName = findViewById(R.id.etName);
        sectionForm = findViewById(R.id.sectionForm);
        sectionSettings = findViewById(R.id.sectionSettings);

        swNotifications = findViewById(R.id.swNotifications);
        swDark = findViewById(R.id.swDark);
        swSound = findViewById(R.id.swSound);
        swAutoSave = findViewById(R.id.swAutoSave);
        tvSettingsSummary = findViewById(R.id.tvSettingsSummary);

        setUpBottomNavigation();
        setUpSettingsListeners();
    }

    private void setUpBottomNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_form) {
                showSection(true);
                return true;
            } else if (id == R.id.nav_settings) {
                showSection(false);
                return true;
            }

            return false;
        });
    }

    private void showSection(boolean form) {
        sectionForm.setVisibility(form ? View.VISIBLE : View.GONE);
        sectionSettings.setVisibility(form ? View.GONE : View.VISIBLE);
    }

    private void setUpSettingsListeners() {
        CompoundButton.OnCheckedChangeListener listener =
                (buttonView, isChecked) -> updateSettingsSummary();

        swNotifications.setOnCheckedChangeListener(listener);
        swDark.setOnCheckedChangeListener(listener);
        swSound.setOnCheckedChangeListener(listener);
        swAutoSave.setOnCheckedChangeListener(listener);

        updateSettingsSummary();
    }

    // Tworzy tekst z nazwami wszystkich włączonych opcji.
    private void updateSettingsSummary() {
        String aktywne = "";

        if (swNotifications.isChecked()) {
            aktywne += getString(R.string.setting_notifications) + ", ";
        }
        if (swDark.isChecked()) {
            aktywne += getString(R.string.setting_dark) + ", ";
        }
        if (swSound.isChecked()) {
            aktywne += getString(R.string.setting_sound) + ", ";
        }
        if (swAutoSave.isChecked()) {
            aktywne += getString(R.string.setting_auto_save) + ", ";
        }

        if (aktywne.isEmpty()) {
            tvSettingsSummary.setText(R.string.settings_summary_none);
        } else {
            // Usuwa ostatni przecinek i spację.
            aktywne = aktywne.substring(0, aktywne.length() - 2);
            tvSettingsSummary.setText(getString(R.string.settings_summary, aktywne));
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_share) {
            share();
            return true;
        } else if (id == R.id.action_clear) {
            clearForm();
            return true;
        } else if (id == R.id.action_about) {
            startActivity(new Intent(this, AboutActivity.class));
            return true;
        } else if (id == R.id.action_reset) {
            showResetDialog();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Pyta użytkownika, czy na pewno przywrócić ustawienia.
    private void showResetDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.reset_title)
                .setMessage(R.string.reset_message)
                .setPositiveButton(R.string.reset_yes, (dialog, which) -> resetSettings())
                .setNegativeButton(R.string.reset_cancel, (dialog, which) -> dialog.dismiss())
                .show();
    }

    // Ustawia wszystkie przełączniki na false.
    private void resetSettings() {
        swNotifications.setChecked(false);
        swDark.setChecked(false);
        swSound.setChecked(false);
        swAutoSave.setChecked(false);
        updateSettingsSummary();
    }

    private void clearForm() {
        etName.setText("");
        Toast.makeText(this, R.string.cleared, Toast.LENGTH_SHORT).show();
    }

    private void share() {
        String text = etName.getText().toString().trim();

        if (text.isEmpty()) {
            Toast.makeText(this, R.string.nothing_to_share, Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, text);

        try {
            startActivity(Intent.createChooser(intent, getString(R.string.share_via)));
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, R.string.error_no_app, Toast.LENGTH_SHORT).show();
        }
    }
}