package com.example.a2411500057_tugas2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etEnglish;
    private EditText etIndonesia;
    private TextView tvMessage;
    private DictionaryDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etEnglish = findViewById(R.id.etEnglish);
        etIndonesia = findViewById(R.id.etIndonesia);
        tvMessage = findViewById(R.id.tvMessage);

        dbHelper = new DictionaryDbHelper(this);
    }

    public void translate(View view) {

        tvMessage.setVisibility(View.GONE);

        String english = etEnglish.getText().toString().trim();

        String indonesia = dbHelper.queryTranslation(english);

        if (indonesia != null) {

            etIndonesia.setText(indonesia);

        } else {

            etIndonesia.setText("");

            tvMessage.setText("Data not found");
            tvMessage.setVisibility(View.VISIBLE);
        }
    }

    public void addData(View view) {

        Intent intent = new Intent(this, AddDataActivity.class);
        startActivity(intent);
    }

    public void viewAll(View view) {
        Intent intent = new Intent(this, WordListActivity.class);
        startActivity(intent);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        dbHelper.close();
    }
}