package org.openprivacy.smarttvshield;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * Privacy-first settings launcher for Android TV / Google TV.
 *
 * This MVP does not inspect other apps, change their permissions, or filter traffic.
 * It only opens system settings after an explicit remote-control click.
 */
public class MainActivity extends Activity {
    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(36), dp(28), dp(36), dp(28));
        page.setFocusableInTouchMode(true);
        scroll.addView(page);

        TextView title = new TextView(this);
        title.setText("Smart TV Privacy Shield");
        title.setTextSize(30);
        title.setTextColor(0xFFFFFFFF);
        title.setPadding(0, 0, 0, dp(12));
        page.addView(title);

        TextView intro = new TextView(this);
        intro.setText("Review your TV's privacy controls. Nothing is changed until you choose an option in Android settings.");
        intro.setTextSize(18);
        intro.setTextColor(0xFFE0E0E0);
        intro.setPadding(0, 0, 0, dp(22));
        page.addView(intro);

        addAction(page, "Open Privacy settings", this::openPrivacySettings);
        addAction(page, "Open Wi-Fi / Network settings", this::openNetworkSettings);
        addAction(page, "Open this app's settings", this::openAppSettings);

        TextView note = new TextView(this);
        note.setText(
            "\nImportant\n" +
            "• Camera and microphone access are controlled by Android and the TV manufacturer. Review the system privacy controls and each app's permissions.\n" +
            "• This MVP does not monitor camera or microphone use.\n" +
            "• This MVP does not block ads yet. A future DNS filter must be opt-in and easy to disable.\n" +
            "• Menu names and available controls vary by TV model and Android version."
        );
        note.setTextSize(16);
        note.setTextColor(0xFFCCCCCC);
        note.setPadding(0, dp(18), 0, dp(12));
        page.addView(note);

        scroll.setBackgroundColor(0xFF101820);
        setContentView(scroll);
        page.requestFocus();
    }

    private void addAction(LinearLayout parent, String label, View.OnClickListener listener) {
        Button button = new Button(this);
        button.setText(label);
        button.setTextSize(18);
        button.setAllCaps(false);
        button.setFocusable(true);
        button.setOnClickListener(listener);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, dp(64));
        params.bottomMargin = dp(12);
        parent.addView(button, params);
    }

    private void launchSettings(String action, String fallback) {
        try {
            startActivity(new Intent(action));
        } catch (ActivityNotFoundException | SecurityException firstError) {
            try {
                startActivity(new Intent(fallback));
            } catch (ActivityNotFoundException | SecurityException ignored) {
                // Some TV vendors restrict settings intents. The user can use the TV's
                // physical remote Home > Settings menu instead.
            }
        }
    }

    private void openPrivacySettings(View view) {
        launchSettings(Settings.ACTION_PRIVACY_SETTINGS, Settings.ACTION_SETTINGS);
    }

    private void openNetworkSettings(View view) {
        launchSettings(Settings.ACTION_WIFI_SETTINGS, Settings.ACTION_SETTINGS);
    }

    private void openAppSettings(View view) {
        try {
            Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            intent.setData(Uri.fromParts("package", getPackageName(), null));
            startActivity(intent);
        } catch (ActivityNotFoundException | SecurityException ignored) {
            launchSettings(Settings.ACTION_SETTINGS, Settings.ACTION_SETTINGS);
        }
    }
}
