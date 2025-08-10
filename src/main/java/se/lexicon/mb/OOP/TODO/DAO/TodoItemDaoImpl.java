package se.lexicon.mb.OOP.TODO.DAO;

import com.fasterxml.jackson.core.type.TypeReference;

import se.lexicon.mb.OOP.TODO.JsonUtil;
import se.lexicon.mb.OOP.TODO.TodoItem;
import se.lexicon.mb.OOP.TODO.sequencer.TodoItemIdSequencer;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Implementation of the TodoItemDao interface.
 * Stores tasks in memory (List) and provides methods to add, search, and remove them.
 * Uses the Singleton pattern to ensure only one DAO instance exists in the application.
 */

public class TodoItemDaoImpl implements TodoItemDao{
    // List to store all registered users
    private List<TodoItem> items = new ArrayList<>();

    // Path to Json file
    private final Path file = Path.of("data/todo-items.json");

    //---------------Singleton--------------------
    /**
     * Static variable to hold the single instance of the class.
     */
    private static TodoItemDaoImpl instance;

    private TodoItemDaoImpl(){}

    public static TodoItemDaoImpl getInstance(){
        if(instance==null) {
            instance = new TodoItemDaoImpl();
        }
        return instance;
    }

    // ---------------- CRUD methods ----------------
    /**
     * Adds a new TodoItem to the list.
     *
     * @param item the TodoItem to be added
     * @return the same TodoItem object
     */
    @Override
    public TodoItem persist (TodoItem item) {
        if(!items.contains(item))
            item.setId(TodoItemIdSequencer.getInstance().nextId());
        items.add(item);
            return item;
    }

    /**
     * Retrieves all TodoItems.
     *
     * @return a list containing all TodoItems
     */
    @Override
    public List<TodoItem> findAll(){
        return items;
    }

    /**
     * Finds a TodoItem by its ID.
     *
     * @param id the unique identifier of the TodoItem
     * @return the found TodoItem or null if not found
     */
    @Override
    public TodoItem findById(int id){
        return items.stream().filter(todoItem -> todoItem.getId()==id)
                .findFirst().orElse(null);
    }

    /**
     * Finds all TodoItems with a given "done" status.
     *
     * @param done true to find completed items, false for incomplete
     * @return a collection of matching TodoItems
     */
    @Override
    public Collection<TodoItem> findAllByDoneStatus(boolean done){
        return items.stream().filter(todoItem -> todoItem.isDone()==done)
                .collect(Collectors.toList());
    }

    /**
     * Finds all TodoItems whose title contains the given string.
     *
     * @param title the text to search for (case-insensitive)
     * @return a collection of matching TodoItems
     */

    @Override
    public Collection<TodoItem> findByTitleContains(String title){
        return items.stream().filter(todoItem -> todoItem.getTitle()
                .toLowerCase().contains(title.toLowerCase())).collect(Collectors.toList());
    }

    /**
     * Finds all TodoItems created by a specific person.
     *
     * @param personId the ID of the creator
     * @return a collection of matching TodoItems
     */
    @Override
    public Collection<TodoItem> findByPersonId(int personId){
        return items.stream().filter(todoItem -> todoItem.getCreator().getId()==personId)
                .collect(Collectors.toList());
    }

    /**
     * Finds all TodoItems whose deadline is before the given date.
     *
     * @param date the date to compare deadlines with
     * @return a collection of matching TodoItems
     */
    @Override
    public  Collection<TodoItem> findByDeadlineBefore(LocalDate date){
        return items.stream().filter(todoItem -> todoItem.getDeadline().isBefore(date))
                .collect(Collectors.toList());
    }

    /**
     * Finds all TodoItems whose deadline is after the given date.
     *
     * @param date the date to compare deadlines with
     * @return a collection of matching TodoItems
     */
    @Override
    public Collection<TodoItem> findByDeadlineAfter(LocalDate date) {
        return items.stream().filter(todoItem -> todoItem.getDeadline().isAfter(date))
                .collect(Collectors.toList());
    }

    /**
     * Removes a TodoItem by its ID.
     *
     * @param id the unique identifier of the TodoItem to remove
     */
    @Override
    public void remove (int id){
        items.stream().filter(todoItem -> todoItem.getId()==id)
                .findFirst().ifPresent(items::remove);
    }

    // ===== JSON persistence =====
    public void saveAll() {
        JsonUtil.writeToFile(items, file);
    }

    public void loadAll() {
        try {
            if (!Files.exists(file)) return; // First run — file does not exist
            List<TodoItem> list = JsonUtil.readFromFile(
                    file,
                    new TypeReference<List<TodoItem>>() {
                    }
            );
            items.clear();
            items.addAll(list);

            // Ensure the sequencer continues from the highest existing ID after loading items
             int maxId = items.stream().mapToInt(TodoItem::getId).max().orElse(0);
             TodoItemIdSequencer.setCurrentId(maxId);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load TodoItems from JSON", e);
        }
    }
}
