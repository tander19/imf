public class MainActivity extends AppCompatActivity {

    boolean isOn = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        TextView result = findViewById(R.id.result);
        Button btn = findViewById(R.id.btn);

        CameraManager cameraManager = (CameraManager) getSystemService(CAMERA_SERVICE);
        String camId = null;

        try{
            camId = cameraManager.getCameraIdList()[0];
        }
        catch (CameraAccessException e){
            e.printStackTrace();
        }

        String finalCamId = camId;

        btn.setOnClickListener( v ->{
            try{
                if(isOn == false){
                    cameraManager.setTorchMode(finalCamId, true);
                    isOn = true;
                    result.setText("Camera falsh is on");
                }
                else{
                    cameraManager.setTorchMode(finalCamId, false);
                    isOn = false;
                    result.setText("Camera falsh is OFF");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

    }