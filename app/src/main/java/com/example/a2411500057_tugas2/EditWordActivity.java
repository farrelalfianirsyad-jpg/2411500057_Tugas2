package com.example.a2411500057_tugas2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditWordActivity extends AppCompatActivity {

    EditText edtEnglish, edtIndonesia;
    Button btnSave;

    DictionaryDbHelper dbHelper;

    int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_word);

        edtEnglish = findViewById(R.id.edtEnglish);
        edtIndonesia = findViewById(R.id.edtIndonesia);
        btnSave = findViewById(R.id.btnSave);

        dbHelper = new DictionaryDbHelper(this);

        id = getIntent().getIntExtra("id", -1);

        edtEnglish.setText(
                getIntent().getStringExtra("english")
        );

        edtIndonesia.setText(
                getIntent().getStringExtra("indonesia")
        );

        btnSave.setOnClickListener(v -> {

            int result = dbHelper.updateWord(
                    id,
                    edtEnglish.getText().toString(),
                    edtIndonesia.getText().toString()
            );

            if (result > 0) {

                Toast.makeText(
                        this,
                        "Data berhasil diupdate",
                        Toast.LENGTH_SHORT
                ).show();

                finish();
            }
        });
    }
}