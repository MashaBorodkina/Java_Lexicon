package se.lexicon.mb.OOP.TODO.DAO;

import se.lexicon.mb.OOP.TODO.Person;
import se.lexicon.mb.OOP.TODO.TodoItem;
import se.lexicon.mb.OOP.TODO.TodoItemTask;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class TodoItemTaskDaoImpl implements TodoItemTaskDao{
    // List to store all registered users
    private List<TodoItemTask> tasks = new ArrayList<>();

    // Singleton

    private static TodoItemTaskDaoImpl instance;

    private TodoItemTaskDaoImpl() {}

    public static TodoItemTaskDaoImpl getInstance() {
        if (instance==null){
            instance = new TodoItemTaskDaoImpl();
        }
        return instance;
    }

    @Override
    public TodoItemTask persist (TodoItemTask task){
        tasks.add(task);
        return task;
    }

    @Override
    public List<TodoItemTask> findAll(){
        return tasks;
    }

    @Override
    public TodoItemTask findById(int id) {
        return tasks.stream().filter(task -> task.getId()==id)
                .findFirst().orElse(null);
    }

    @Override
    public Collection<TodoItemTask> findByAssignedStatus(boolean status) {
        return tasks.stream().filter(task -> task.isAssigned()==status)
                .collect(Collectors.toList());
    }

    @Override
    public Collection<TodoItemTask> findByPersonId(int personId) {
        return tasks.stream().filter(task -> task.getAssignee().getId() == personId)
                .collect(Collectors.toList());
    }

    @Override
    public void remove (int id){
        tasks.stream().filter(task -> task.getId()==id)
                .findFirst().ifPresent(tasks::remove);
    }
}
