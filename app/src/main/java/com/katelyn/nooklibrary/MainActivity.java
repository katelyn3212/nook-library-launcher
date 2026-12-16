package com.katelyn.nooklibrary;

import android.os.Bundle;
import android.app.Activity;
import android.content.Intent;
import android.content.ComponentName;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Intent intent = new Intent();

        intent.setComponent(new ComponentName(
                "com.nook.partner",
                "com.nook.partner.FacadeLauncherActivity"
        ));

        try {
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(
                    this,
                    "Unable to open NOOK Library",
                    Toast.LENGTH_LONG
            ).show();
        }

        finish();
    }
}