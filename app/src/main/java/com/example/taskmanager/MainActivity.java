package com.example.taskmanager;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import androidx.appcompat.app.AlertDialog;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    TaskDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerTasks);
        Button btnAdd = findViewById(R.id.btnAddTask);

        db = TaskDatabase.getInstance(this);

        loadTasks();

        btnAdd.setOnClickListener(v -> {
            startActivity(new Intent(this, TaskFormActivity.class));
        });
    }

    private void loadTasks() {

        List<Task> taskList = db.taskDao().getAllTasks();

        TaskAdapter adapter = new TaskAdapter(taskList, new TaskAdapter.OnTaskClickListener() {

            // CLIC NORMAL → EDITAR
            @Override
            public void onTaskClick(Task task) {
                Intent intent = new Intent(MainActivity.this, TaskFormActivity.class);
                intent.putExtra("TASK_ID", task.id);
                startActivity(intent);
            }

            // CLIC LARGO → BORRAR
            @Override
            public void onTaskLongClick(Task task) {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Eliminar tarea")
                        .setMessage("¿Deseas eliminar esta tarea?")
                        .setPositiveButton("Sí", (dialog, which) -> {
                            db.taskDao().delete(task);
                            loadTasks();
                        })
                        .setNegativeButton("No", null)
                        .show();
            }

        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }


    @Override
    protected void onResume() {
        super.onResume();
        loadTasks();
    }
}
