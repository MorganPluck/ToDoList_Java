package com.example.todolist_proj6;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements TodoAdapter.OnTodoClickListener {
    private TodoAdapter todoAdapter;
    private List<TodoItem> todoList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        todoList = new ArrayList<>();

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        todoAdapter = new TodoAdapter(todoList, this);
        recyclerView.setAdapter(todoAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        Button addButton = findViewById(R.id.add_button);
        addButton.setOnClickListener(v -> showAddDialog());
    }

    private void showAddDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_todo, null);
        final EditText taskEditText = dialogView.findViewById(R.id.task_edit_text);

        new AlertDialog.Builder(this)
                .setTitle("Add New Task")
                .setView(dialogView)
                .setPositiveButton("Add", (dialog, which) -> {
                    String taskText = taskEditText.getText().toString();
                    if (!taskText.isEmpty()) {
                        TodoItem newTodo = new TodoItem(
                                todoList.size() + 1,
                                taskText,
                                false
                        );
                        todoList.add(newTodo);
                        todoAdapter.notifyItemInserted(todoList.size() - 1);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showUpdateDialog(int position, TodoItem todoItem) {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_todo, null);
        final EditText taskEditText = dialogView.findViewById(R.id.task_edit_text);
        taskEditText.setText(todoItem.getTask());

        new AlertDialog.Builder(this)
                .setTitle("Update Task")
                .setView(dialogView)
                .setPositiveButton("Update", (dialog, which) -> {
                    String taskText = taskEditText.getText().toString();
                    if (!taskText.isEmpty()) {
                        TodoItem updatedTodo = new TodoItem(
                                todoItem.getId(),
                                taskText,
                                todoItem.isCompleted()
                        );
                        todoList.set(position, updatedTodo);
                        todoAdapter.notifyItemChanged(position);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void onTodoClick(int position) {
        TodoItem todo = todoList.get(position);
        TodoItem updatedTodo = new TodoItem(
                todo.getId(),
                todo.getTask(),
                !todo.isCompleted()
        );
        todoList.set(position, updatedTodo);
        todoAdapter.notifyItemChanged(position);
    }

    @Override
    public void onTodoLongClick(int position) {
        new AlertDialog.Builder(this)
                .setTitle("Task Options")
                .setItems(new String[]{"Edit", "Delete"}, (dialog, which) -> {
                    switch (which) {
                        case 0:
                            showUpdateDialog(position, todoList.get(position));
                            break;
                        case 1:
                            todoList.remove(position);
                            todoAdapter.notifyItemRemoved(position);
                            break;
                    }
                })
                .show();
    }
}