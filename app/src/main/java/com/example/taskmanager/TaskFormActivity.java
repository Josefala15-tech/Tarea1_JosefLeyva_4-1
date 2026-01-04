package com.example.taskmanager;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TaskFormActivity extends AppCompatActivity {

    EditText edtTitle, edtDescription, edtDate;
    TaskDatabase db;
    int taskId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_form);

        //  Referencias a vistas
        edtTitle = findViewById(R.id.edtTitle);
        edtDescription = findViewById(R.id.edtDescription);
        edtDate = findViewById(R.id.edtDate);
        Button btnSave = findViewById(R.id.btnSave);

        //  Base de datos
        db = TaskDatabase.getInstance(this);

        // Obtener ID de la tarea
        taskId = getIntent().getIntExtra("TASK_ID", -1);

        if (taskId != -1) {
            Task task = db.taskDao().getTaskById(taskId);
            if (task != null) {
                edtTitle.setText(task.task_title);
                edtDescription.setText(task.task_description);
                edtDate.setText(task.created_at);
            }
        }

        //  Botón Guardar
        btnSave.setOnClickListener(v -> {

            // Validación
            if (edtTitle.getText().toString().trim().isEmpty() ||
                    edtDate.getText().toString().trim().isEmpty()) {

                Toast.makeText(
                        this,
                        "El título y la fecha son obligatorios",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            if (taskId == -1) {
                // ➕ NUEVA TAREA
                Task task = new Task();
                task.task_title = edtTitle.getText().toString();
                task.task_description = edtDescription.getText().toString();
                task.created_at = edtDate.getText().toString();
                task.is_completed = false;

                db.taskDao().insert(task);

            } else {
                // ✏️ EDITAR TAREA
                Task task = db.taskDao().getTaskById(taskId);
                if (task != null) {
                    task.task_title = edtTitle.getText().toString();
                    task.task_description = edtDescription.getText().toString();
                    task.created_at = edtDate.getText().toString();

                    db.taskDao().update(task);
                }
            }

            finish(); // volver a MainActivity
        });
    }
}

