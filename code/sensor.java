

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        TextView result = findViewById(R.id.sensors);
        Button btn = findViewById(R.id.btn);

        btn.setOnClickListener( v ->{
            SensorManager sm = (SensorManager) getSystemService(SENSOR_SERVICE);
            List<Sensor> sensors = sm.getSensorList(Sensor.TYPE_ALL);
            StringBuilder stringBuilder = new StringBuilder();

            for(Sensor s : sensors){
                stringBuilder.append(s.getName()).append("\n");
            }

            result.setText(stringBuilder);
        });
    }
}


public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ConstraintLayout layout = findViewById(R.id.main);
        SensorManager sm = (SensorManager) getSystemService(SENSOR_SERVICE);
        Sensor accelerometer = sm.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        Random r = new Random();

        SensorEventListener listener = new SensorEventListener() {
            @Override
            public void onAccuracyChanged(Sensor sensor, int accuracy) {

            }

            @Override
            public void onSensorChanged(SensorEvent event) {
                float x = event.values[0];
                float y = event.values[1];
                float z = event.values[2];

                if(Math.abs(x) > 15 || Math.abs(y) > 15 || Math.abs(z) > 15){
                    int red = r.nextInt(256);
                    int green = r.nextInt(256);
                    int blue = r.nextInt(256);

                    layout.setBackgroundColor(Color.rgb(red, green, blue));
                }
            }
        };

        sm.registerListener(listener, accelerometer, SensorManager.SENSOR_DELAY_NORMAL);
    }
}