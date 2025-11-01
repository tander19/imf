Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.audio);

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button playAudio = findViewById(R.id.audioBtn);
        Button playVideo = findViewById(R.id.videoBtn);
        VideoView videoPlayer = findViewById(R.id.videoView);


        MediaPlayer mp = MediaPlayer.create(this, R.raw.audio);
        playAudio.setOnClickListener( v ->{

            if(mp.isPlaying()){
                playAudio.setText("Start Audio");
                mp.pause();
            }
            else{
                mp.start();
                playAudio.setText("Pause Audio");
            }
        });


        videoPlayer.setOnClickListener( v -> {

            Uri uri = Uri.parse("https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4");
            videoPlayer.setVideoURI(uri);

            MediaController mc = new MediaController(this);
            videoPlayer.setMediaController(mc);
            mc.setAnchorView(videoPlayer);

            videoPlayer.start();

        });

    }