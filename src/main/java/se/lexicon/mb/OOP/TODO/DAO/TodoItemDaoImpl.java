package se.lexicon.mb.OOP.TODO.DAO;

import se.lexicon.mb.OOP.TODO.Person;
import se.lexicon.mb.OOP.TODO.TodoItem;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class TodoItemDaoImpl implements TodoItemDao{
    // List to store all registered users
    private List<TodoItem> items = new ArrayList<>();

    //Singleton

    private static TodoItemDaoImpl instance;
    private TodoItemDaoImpl(){}

    private static TodoItemDaoImpl getInstance(){
        if(instance==null) {
            instance = new TodoItemDaoImpl();
        }
        return instance;
    }

    @Override
    public TodoItem persist (TodoItem item) {
        items.add(item);
            return item;
    }

    @Override
    public List<TodoItem> findAll(){
        return items;
    }

    @Override
    public TodoItem findById(int id){
        return items.stream().filter(todoItem -> todoItem.getId()==id)
                .findFirst().orElse(null);
    }

    @Override
    public Collection<TodoItem> findAllByDoneStatus(boolean done){
        return items.stream().filter(todoItem -> todoItem.getDone()==done)
                .collect(Collectors.toList());
    }

    @Override
    public Collection<TodoItem> findByTitleContains(String title){
        return items.stream().filter(todoItem -> todoItem.getTitle()
                .toLowerCase().contains(title.toLowerCase())).collect(Collectors.toList());
    }

    @Override
    public Collection<TodoItem> findByPersonId(int personId){
        return items.stream().filter(todoItem -> todoItem.getCreator().getId()==personId)
                .collect(Collectors.toList());
    }

    @Override
    public  Collection<TodoItem> findByDeadlineBefore(LocalDate date){
        return items.stream().filter(todoItem -> todoItem.getDeadline().isBefore(date))
                .collect(Collectors.toList());
    }

    @Override
    public Collection<TodoItem> findByDeadlineAfter(LocalDate date) {
        return items.stream().filter(todoItem -> todoItem.getDeadline().isAfter(date))
                .collect(Collectors.toList());
    }
    @Override
    public void remove (int id){
        items.stream().filter(todoItem -> todoItem.getId()==id)
                .findFirst().ifPresent(items::remove);
    }
}
