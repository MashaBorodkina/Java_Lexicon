package se.lexicon.mb.OOP.TODO.DAO;

import se.lexicon.mb.OOP.TODO.TodoItemTask;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of the TodoItemTaskDao interface.
 * Stores tasks in memory (List) and provides methods to add, search, and remove them.
 * Uses the Singleton pattern to ensure only one DAO instance exists in the application.
 */

public class TodoItemTaskDaoImpl implements TodoItemTaskDao{
    // List to store all registered users
    private List<TodoItemTask> tasks = new ArrayList<>();

    // ---------------- Singleton ----------------

    /**
     * Static variable to hold the single instance of the class.
     */
    private static TodoItemTaskDaoImpl instance;

    /**
     * Private constructor prevents creating objects from outside the class.
     */
    private TodoItemTaskDaoImpl() {}

    /**
     * Returns the single instance of the class.
     * If it has not been created yet, it creates it.
     */
    public static TodoItemTaskDaoImpl getInstance() {
        if (instance==null){
            instance = new TodoItemTaskDaoImpl();
        }
        return instance;
    }

    // ---------------- CRUD methods ----------------

    /**
     * Adds a new task to the list.
     *
     * @param task the task to be saved
     * @return the same task (for method chaining)
     */
    @Override
    public TodoItemTask persist (TodoItemTask task){
        tasks.add(task);
        return task;
    }

    /**
     * Returns all tasks stored in memory.
     */
    @Override
    public List<TodoItemTask> findAll(){
        return tasks;
    }

    /**
     * Finds a task by its unique ID.
     *
     * @param id the unique identifier of the task
     * @return the found task or null if not found
     */
    @Override
    public TodoItemTask findById(int id) {
        return tasks.stream().filter(task -> task.getId()==id)
                .findFirst().orElse(null);
    }

    /**
     * Returns a collection of tasks filtered by their assigned status.
     *
     * @param status true for assigned tasks, false for unassigned
     */
    @Override
    public Collection<TodoItemTask> findByAssignedStatus(boolean status) {
        return tasks.stream().filter(task -> task.isAssigned()==status)
                .collect(Collectors.toList());
    }

    /**
     * Returns all tasks assigned to a specific person.
     *
     * @param personId the ID of the assignee
     */
    @Override
    public Collection<TodoItemTask> findByPersonId(int personId) {
        return tasks.stream().filter(task -> task.getAssignee().getId() == personId)
                .collect(Collectors.toList());
    }

    /**
     * Removes a task from the list by its ID.
     *
     * @param id the unique identifier of the task to remove
     */
    @Override
    public void remove (int id){
        tasks.stream().filter(task -> task.getId()==id)
                .findFirst().ifPresent(tasks::remove);
    }
}
