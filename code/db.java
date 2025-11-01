public class MainActivity extends AppCompatActivity {

    SQLiteDatabase db;
    EditText item, price;
    Button track, refresh;
    TextView result, total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        item = findViewById(R.id.item);
        price = findViewById(R.id.price);
        track = findViewById(R.id.track);
        refresh = findViewById(R.id.refresh);
        result = findViewById(R.id.result);
        total = findViewById(R.id.total);

        db = openOrCreateDatabase("expense.db", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS expense (item TEXT, price REAL)");

        track.setOnClickListener(v -> {
            String itemName = item.getText().toString().trim();
            float itemPrice = Float.parseFloat(price.getText().toString().trim());

            try{
             db.execSQL("INSERT INTO expense(item, price) VALUES (?, ?)", new Object[]{itemName, itemPrice});
                Toast.makeText(this, "Tracked Successfully", Toast.LENGTH_SHORT).show();
            } catch (SQLException e) {
                e.printStackTrace();
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        refresh.setOnClickListener(v -> {
            try{
                Cursor cur = db.rawQuery("SELECT * FROM expense", null);
                Cursor cur2 = db.rawQuery("SELECT SUM(price) from expense", null);
                if (cur.getCount() == 0){
                    result.setText("None");
                }
                else{
                    StringBuilder sb = new StringBuilder();
                    while(cur.moveToNext()){
                        sb.append(cur.getString(0)).append("  ").append(cur.getFloat(1)).append("\n");
                    }
                    result.setText(sb);
                    cur2.moveToFirst();
                    total.setText("Total: " + cur2.getFloat(0));
                }
                cur.close();
                cur2.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

    }
}