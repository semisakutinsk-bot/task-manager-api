package com.example.taskmanager.service;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;
import com.example.taskmanager.dto.CreateTaskRequest;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // 📌 получить все задачи
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // 📌 создать задачу
    public Task createTask(CreateTaskRequest request) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());

        return taskRepository.save(task);
    }

    // 📌 получить задачу по id
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
    }

    // 📌 удалить задачу
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}