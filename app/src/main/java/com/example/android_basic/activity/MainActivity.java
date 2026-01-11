package com.example.android_basic.activity;

import android.content.DialogInterface;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.android_basic.R;

import java.util.Objects;

public class MainActivity extends AppCompatActivity {

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        Objects.requireNonNull(getSupportActionBar()).hide();

        Button submitBtn = findViewById(R.id.submitBtn);

        submitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //showAlertDialog();
                setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
            }
        });
    }


    private void showAlertDialog() {
        // Instantiate the AlertDialog.Builder
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        // Set the dialog title and message
        builder.setTitle("Important Alert")
                .setMessage("This is the custom message displayed to the user when the button is clicked. It informs them of a certain condition or action.");

        // Set a positive button (e.g., "OK" or "Accept") and its click listener
        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int id) {
                // User clicked OK button
                // You can add an action here, like closing the dialog or performing a task
                Toast.makeText(MainActivity.this, "Your message here", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            }
        });

        // Set a negative button (e.g., "Cancel") and its click listener (optional)
        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int id) {
                // User cancelled the dialog
                dialog.cancel();
            }
        });

        // Create the AlertDialog object from the Builder
        AlertDialog dialog = builder.create();

        // Show the dialog
        dialog.show();
    }
}
