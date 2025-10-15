package com.example.ac_acelerometrosensor_14_10_2025;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements SensorEventListener {

    private SensorManager sensorManager;
    private Sensor acelerometro, magnetometro, giroscopio;

    private TextView valorAcelerometroX, valorAcelerometroY, valorAcelerometroZ;
    private TextView valorMagnetometroX, valorMagnetometroY, valorMagnetometroZ;
    private TextView valorGiroscopioX, valorGiroscopioY, valorGiroscopioZ;

    private TextView estado1, precision1;
    private TextView estado2, precision2;
    private TextView estado3, precision3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);

        acelerometro = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        magnetometro = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD);
        giroscopio = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE);

        valorAcelerometroX = findViewById(R.id.xAcel);
        valorAcelerometroY = findViewById(R.id.yAcel);
        valorAcelerometroZ = findViewById(R.id.zAcel);

        valorMagnetometroX = findViewById(R.id.xMag);
        valorMagnetometroY = findViewById(R.id.yMag);
        valorMagnetometroZ = findViewById(R.id.zMag);

        valorGiroscopioX = findViewById(R.id.xGiro);
        valorGiroscopioY = findViewById(R.id.yGiro);
        valorGiroscopioZ = findViewById(R.id.zGiro);

        estado1 = findViewById(R.id.estado1);
        precision1 = findViewById(R.id.precision1);
        estado2 = findViewById(R.id.estado2);
        precision2 = findViewById(R.id.precision2);
        estado3 = findViewById(R.id.estado3);
        precision3 = findViewById(R.id.precision3);

        if (acelerometro != null)
            sensorManager.registerListener(this, acelerometro, SensorManager.SENSOR_DELAY_NORMAL);
        if (magnetometro != null)
            sensorManager.registerListener(this, magnetometro, SensorManager.SENSOR_DELAY_NORMAL);
        if (giroscopio != null)
            sensorManager.registerListener(this, giroscopio, SensorManager.SENSOR_DELAY_NORMAL);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        Sensor sensor = event.sensor;

        if (sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            // Mostrar valores dentro del card
            float x1 = event.values[0];
            float y1 = event.values[1];
            float z1 = event.values[2];

            valorAcelerometroX.setText(String.format("X: %.2f", x1));
            valorAcelerometroY.setText(String.format("Y: %.2f", y1));
            valorAcelerometroZ.setText(String.format("Z: %.2f", z1));

            double magnitud = Math.sqrt(x1 * x1 + y1 * y1 + z1 * z1);
            if (magnitud > 11) {
                estado1.setText("¡Demasiado movimiento! Cuidado con el terremoto");
            } else if (magnitud < 9) {
                estado1.setText("¡Estás inclinando mucho el teléfono!");
            } else {
                estado1.setText("Todo estable. ¡Buen control de gravedad!");
            }
        }
        else if (sensor.getType() == Sensor.TYPE_MAGNETIC_FIELD) {
            float x2 = event.values[0];
            float y2 = event.values[1];
            float z2 = event.values[2];

            valorMagnetometroX.setText(String.format("X: %.2f", x2));
            valorMagnetometroY.setText(String.format("Y: %.2f", y2));
            valorMagnetometroZ.setText(String.format("Z: %.2f", z2));
        }
        else if (sensor.getType() == Sensor.TYPE_GYROSCOPE) {
            float x3 = event.values[0];
            float y3 = event.values[1];
            float z3 = event.values[2];

            valorGiroscopioX.setText(String.format("X: %.2f", x3));
            valorGiroscopioY.setText(String.format("Y: %.2f", y3));
            valorGiroscopioZ.setText(String.format("Z: %.2f", z3));
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        String precisionTexto = "";
        String estadoTexto = "Activo";

        switch (accuracy) {
            case SensorManager.SENSOR_STATUS_UNRELIABLE:
                precisionTexto = "Baja";
                break;
            case SensorManager.SENSOR_STATUS_ACCURACY_LOW:
                precisionTexto = "Media";
                break;
            case SensorManager.SENSOR_STATUS_ACCURACY_MEDIUM:
                precisionTexto = "Buena";
                break;
            case SensorManager.SENSOR_STATUS_ACCURACY_HIGH:
                precisionTexto = "Alta";
                break;
        }

        if (sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            estado1.setText(estadoTexto);
            precision1.setText(precisionTexto);
        }
        else if (sensor.getType() == Sensor.TYPE_MAGNETIC_FIELD) {
            estado2.setText(estadoTexto);
            precision2.setText(precisionTexto);
        }
        else if (sensor.getType() == Sensor.TYPE_GYROSCOPE) {
            estado3.setText(estadoTexto);
            precision3.setText(precisionTexto);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (acelerometro != null)
            sensorManager.registerListener(this, acelerometro, SensorManager.SENSOR_DELAY_NORMAL);
        if (magnetometro != null)
            sensorManager.registerListener(this, magnetometro, SensorManager.SENSOR_DELAY_NORMAL);
        if (giroscopio != null)
            sensorManager.registerListener(this, giroscopio, SensorManager.SENSOR_DELAY_NORMAL);
    }
}
