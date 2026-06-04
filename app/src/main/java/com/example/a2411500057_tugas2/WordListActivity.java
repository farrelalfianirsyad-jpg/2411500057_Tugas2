package com.example.a2411500057_tugas2;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import android.content.Intent;

public class WordListActivity extends AppCompatActivity {

    private RecyclerView recyclerWords;
    private WordAdapter adapter;

    private final List<Word> words = new ArrayList<>();

    private DictionaryDbHelper dbHelper;

    private TextView tvEmpty;
    private EditText edtSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_word_list);

        dbHelper = new DictionaryDbHelper(this);

        recyclerWords = findViewById(R.id.recyclerWords);
        tvEmpty = findViewById(R.id.tvEmpty);
        edtSearch = findViewById(R.id.edtSearch);

        Button btnBack = findViewById(R.id.btnBack);
        Button btnDeleteSelected = findViewById(R.id.btnDeleteSelected);
        Button btnEdit = findViewById(R.id.btnEdit);
        btnEdit.setOnClickListener(v -> editSelected());
        recyclerWords.setLayoutManager(
                new LinearLayoutManager(this)
        );

        adapter = new WordAdapter(words);
        recyclerWords.setAdapter(adapter);

        edtSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                List<Word> result =
                        dbHelper.searchWord(s.toString());

                words.clear();
                words.addAll(result);

                adapter.notifyDataSetChanged();

                updateEmptyView();
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        btnBack.setOnClickListener(v -> finish());

        btnDeleteSelected.setOnClickListener(v -> deleteSelected());

        loadWords();
    }

    private void deleteSelected() {

        int pos = adapter.getSelectedPosition();

        if (pos == -1) {

            Toast.makeText(
                    this,
                    "Pilih data terlebih dahulu",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi")
                .setMessage("Yakin ingin menghapus data ini?")
                .setPositiveButton("Ya", (dialog, which) -> {

                    Word w = words.get(pos);

                    int deleted = dbHelper.deleteById(w.id);

                    if (deleted > 0) {

                        loadWords();

                        Toast.makeText(
                                this,
                                "Data berhasil dihapus",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                })
                .setNegativeButton("Tidak", null)
                .show();
    }

    private void editSelected() {

        int pos = adapter.getSelectedPosition();

        if (pos == -1) {

            Toast.makeText(
                    this,
                    "Pilih data terlebih dahulu",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        Word word = words.get(pos);

        Intent intent =
                new Intent(this, EditWordActivity.class);

        intent.putExtra("id", word.id);
        intent.putExtra("english", word.english);
        intent.putExtra("indonesia", word.indonesia);

        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadWords();
    }

    private void loadWords() {

        List<Word> list = dbHelper.listAll();

        words.clear();

        words.addAll(list);

        adapter.notifyDataSetChanged();

        updateEmptyView();
    }

    private void updateEmptyView() {

        if (words.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
        } else {
            tvEmpty.setVisibility(View.GONE);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}