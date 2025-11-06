package com.example.todolist;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.todolist.model.DataManager;
import com.example.todolist.model.Task;

public class MainActivity extends AppCompatActivity {

    private LinearLayout containerTasks;
    private Button btnAddTask;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        containerTasks = findViewById(R.id.container_tasks);
        btnAddTask = findViewById(R.id.btn_add_task);

        btnAddTask.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddTaskActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        displayTasks();
    }

    private void displayTasks() {
        Log.d("MainActivity", "displayTasks() dipanggil. Jumlah tugas: " + DataManager.taskList.size());
        containerTasks.removeAllViews();

        if (DataManager.taskList.isEmpty()) {
            TextView emptyText = new TextView(this);
            emptyText.setText("Belum ada tugas.");
            emptyText.setPadding(16,16,16,16);
            containerTasks.addView(emptyText);
            return;
        }

        for (int i = 0; i < DataManager.taskList.size(); i++) {
            Task task = DataManager.taskList.get(i);
            final int index = i;
            View itemView = getLayoutInflater().inflate(R.layout.item_task_row, containerTasks, false);
            TextView tv = itemView.findViewById(R.id.tv_task_info);
            Button btnDelete = itemView.findViewById(R.id.btn_delete);

            tv.setText("📌 " + task.title + "\nDeadline: " + task.deadline);
            tv.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, AddTaskActivity.class);
                intent.putExtra("edit_index", index);
                startActivity(intent);
            });
            btnDelete.setOnClickListener(v -> {
                DataManager.taskList.remove(index);
                displayTasks();
                Toast.makeText(MainActivity.this, "Tugas dihapus", Toast.LENGTH_SHORT).show();
            });
            containerTasks.addView(itemView);
        }
    }
}
