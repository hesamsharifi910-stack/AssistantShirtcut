package com.hesam.assistantshortcut;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

/**
 * A one-purpose shortcut: launching this app immediately invokes the
 * phone's default digital assistant (in assistant mode, not as an app),
 * then closes itself.
 */
public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        try {
            Intent assist = new Intent(Intent.ACTION_ASSIST);
            assist.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(assist);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this,
                    "No default assistant is set on this phone.",
                    Toast.LENGTH_LONG).show();
        }

        finish();
    }
}
