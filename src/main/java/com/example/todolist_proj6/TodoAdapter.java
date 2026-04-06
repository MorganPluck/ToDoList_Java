package com.example.todolist_proj6;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TodoAdapter extends RecyclerView.Adapter <TodoAdapter.TodoViewHolder> {
    private final List<TodoItem> todoList;
    private final OnTodoClickListener listener;

    public interface OnTodoClickListener {
        void onTodoClick(int position);
        void onTodoLongClick(int position);
    }

    public TodoAdapter(List<TodoItem> todoList, OnTodoClickListener listener) {
        this.todoList = todoList;
        this.listener = listener;
    }

    public static class TodoViewHolder extends RecyclerView.ViewHolder {
        public CheckBox taskCheckBox;

        public TodoViewHolder(@NonNull View itemView) {
            super(itemView);
            taskCheckBox = itemView.findViewById(R.id.task_checkbox);
        }
    }

    @NonNull
    @Override
    public TodoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.todo_item, parent, false);
        return new TodoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TodoViewHolder holder, int position) {
        TodoItem currentItem = todoList.get(position);
        holder.taskCheckBox.setText(currentItem.getTask());
        holder.taskCheckBox.setChecked(currentItem.isCompleted());

        holder.taskCheckBox.setOnClickListener(v -> {
            int adapterPosition = holder.getAdapterPosition();
            if (adapterPosition != RecyclerView.NO_POSITION) {
                listener.onTodoClick(adapterPosition);
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            int adapterPosition = holder.getAdapterPosition();
            if (adapterPosition != RecyclerView.NO_POSITION) {
                listener.onTodoLongClick(adapterPosition);
                return true;
            }
            return false;
        });
    }

    @Override
    public int getItemCount() {
        return todoList.size();
    }
}
