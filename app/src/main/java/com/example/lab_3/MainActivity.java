package com.example.lab_3;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    EditText editText;
    SwitchCompat switchUrgent;
    Button buttonAdd;

    List<TodoItem> todoList = new ArrayList<>();
    TodoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView   = findViewById(R.id.listView);
        editText   = findViewById(R.id.editText);
        switchUrgent = findViewById(R.id.switchUrgent);
        buttonAdd  = findViewById(R.id.buttonAdd);

        adapter = new TodoAdapter(this, todoList);
        listView.setAdapter(adapter);

        // Add butonuna tıklanınca
        buttonAdd.setOnClickListener(v -> {
            String text = editText.getText().toString().trim();
            if (!text.isEmpty()) {
                boolean isUrgent = switchUrgent.isChecked();
                todoList.add(new TodoItem(text, isUrgent));
                editText.setText("");
                switchUrgent.setChecked(false);
                adapter.notifyDataSetChanged();
            }
        });

        // Satıra uzun basınca AlertDialog
        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            new AlertDialog.Builder(this)
                    .setTitle(getString(R.string.dialog_title))
                    .setMessage(getString(R.string.dialog_message) + position)
                    .setPositiveButton(getString(R.string.btn_yes), (dialog, which) -> {
                        todoList.remove(position);
                        adapter.notifyDataSetChanged();
                    })
                    .setNegativeButton(getString(R.string.btn_no), null)
                    .show();
            return true;
        });
    }
}