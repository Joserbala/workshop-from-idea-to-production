package com.taskflow.service;

import com.taskflow.model.Task;
import com.taskflow.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * The service layer contains the business logic of the application.
 *
 * It sits between the controller (HTTP layer) and the repository (database layer).
 * Controllers should NEVER talk directly to repositories – always go through a service.
 *
 * @Service tells Spring to create a single shared instance (singleton bean) of this class.
 *
 * =========================================================================
 * CHECKPOINT 2 – Implement the service methods below
 * =========================================================================
 */
@Service
public class TaskService {

    // Spring automatically injects TaskRepository here (constructor injection).
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

	public List<Task> getAllTasks() {
		return taskRepository.findAll();
	}

	public Task getTaskById(Long id) {
		var optionalTask = taskRepository.findById(id);

		if (optionalTask.isPresent()) {
			return optionalTask.get();
		}

		throw new RuntimeException("Task not found");
	}

    public Task createTask(Task task) {
		return taskRepository.save(task);
    }

	public Task updateTask(Long id, Task updatedTask) {
		var task = getTaskById(id);

		task.setDescription(updatedTask.getDescription());
		task.setStatus(updatedTask.getStatus());
		task.setTitle(updatedTask.getTitle());

		return taskRepository.save(task);
	}

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}
