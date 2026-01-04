package com.example.taskmanager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

 interface OnTaskClickListener {
    void onTaskClick(Task task);
    void onTaskLongClick(Task task);
}

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    interface OnTaskClickListener {
        void onTaskClick(Task task);
        void onTaskLongClick(Task task);
    }

    List<Task> tasks;
    OnTaskClickListener listener;

    public TaskAdapter(List<Task> tasks, OnTaskClickListener listener) {
        this.tasks = tasks;
        this.listener = listener;
    }



    // Crea cada fila (item)
    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    // Asigna datos a cada fila
    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = tasks.get(position);

        holder.txtTitle.setText(task.task_title);
        holder.txtDescription.setText(task.task_description);
        holder.txtDate.setText(task.created_at);

        // CLIC NORMAL → EDITAR
        holder.itemView.setOnClickListener(v -> {
            listener.onTaskClick(task);
        });

        // CLIC LARGO → BORRAR
        holder.itemView.setOnLongClickListener(v -> {
            listener.onTaskLongClick(task);
            return true;
        });
    }


    // Cuántos elementos hay
    @Override
    public int getItemCount() {
        return tasks.size();
    }

    // Clase interna ViewHolder
    static class TaskViewHolder extends RecyclerView.ViewHolder {

        TextView txtTitle, txtDescription, txtDate;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.txtTitle);
            txtDescription = itemView.findViewById(R.id.txtDescription);
            txtDate = itemView.findViewById(R.id.txtDate);
        }
    }
}
