package com.example.stepcounter;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity implements SensorEventListener {
    private static final int PERMISSION_REQUEST_ACTIVITY_RECOGNITION = 1001;
    
    private TextView stepsCountText;
    private TextView statusText;
    private Button resetButton;
    
    private SensorManager sensorManager;
    private Sensor stepSensor;
    
    private int stepCount = 0;
    private boolean sensorPresent = false;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        initializeViews();
        initializeSensors();
        setupClickListeners();
        
        // Check for permission
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACTIVITY_RECOGNITION) 
                != PackageManager.PERMISSION_GRANTED) {
            requestActivityRecognitionPermission();
        }
    }
    
    private void initializeViews() {
        stepsCountText = findViewById(R.id.steps_count_text);
        statusText = findViewById(R.id.status_text);
        resetButton = findViewById(R.id.reset_button);
    }
    
    private void initializeSensors() {
        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        
        // Check if step counter sensor is available
        stepSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER);
        
        if (stepSensor != null) {
            sensorPresent = true;
            statusText.setText("Step sensor detected");
        } else {
            sensorPresent = false;
            statusText.setText("Step sensor not available");
            Toast.makeText(this, "Step counter sensor not available on this device", 
                    Toast.LENGTH_LONG).show();
        }
    }
    
    private void setupClickListeners() {
        resetButton.setOnClickListener(v -> resetSteps());
    }
    
    private void requestActivityRecognitionPermission() {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.permission_required)
                    .setMessage(R.string.permission_message)
                    .setPositiveButton(R.string.grant_permission, (dialog, which) -> {
                        ActivityCompat.requestPermissions(this,
                                new String[]{Manifest.permission.ACTIVITY_RECOGNITION},
                                PERMISSION_REQUEST_ACTIVITY_RECOGNITION);
                    })
                    .setNegativeButton(R.string.cancel, (dialog, which) -> {
                        statusText.setText("Permission denied - step counting may not work");
                    })
                    .show();
        }
    }
    
    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        
        if (requestCode == PERMISSION_REQUEST_ACTIVITY_RECOGNITION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                statusText.setText("Permission granted - step counting enabled");
            } else {
                statusText.setText("Permission denied - step counting may not work");
                Toast.makeText(this, "Permission denied. Step counting may not work properly.", 
                        Toast.LENGTH_LONG).show();
            }
        }
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        
        // Register sensor listener
        if (sensorPresent && stepSensor != null) {
            sensorManager.registerListener(this, stepSensor, SensorManager.SENSOR_DELAY_UI);
            statusText.setText("Counting steps...");
        }
    }
    
    @Override
    protected void onPause() {
        super.onPause();
        
        // Unregister sensor listener
        if (sensorPresent && stepSensor != null) {
            sensorManager.unregisterListener(this);
        }
    }
    
    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_STEP_COUNTER) {
            // The step counter sensor returns the total number of steps since the device was booted
            // We need to track the initial value to calculate steps during app usage
            stepCount = (int) event.values[0];
            stepsCountText.setText(String.valueOf(stepCount));
        }
    }
    
    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // Not used in this app
    }
    
    private void resetSteps() {
        stepCount = 0;
        stepsCountText.setText("0");
        statusText.setText("Steps reset to zero");
        Toast.makeText(this, "Step count reset", Toast.LENGTH_SHORT).show();
    }
}