package se.lexicon.mb.OOP.TODO.DAO;

import com.fasterxml.jackson.core.type.TypeReference;

import se.lexicon.mb.OOP.TODO.AppUser;
import se.lexicon.mb.OOP.TODO.JsonUtil;
import se.lexicon.mb.OOP.TODO.TodoItem;
import se.lexicon.mb.OOP.TODO.sequencer.TodoItemIdSequencer;

import java.util.ArrayList;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Implementation of the AppUserDao interface.
 * Stores AppUser objects in memory and provides CRUD operations.
 * Uses the Singleton pattern to ensure only one DAO instance exists.
 */
public class AppUserDaoImpl implements AppUserDao{
    // List to store all registered users
    private List<AppUser> users = new ArrayList<>();

    // Path to Json file
    private final Path file = Path.of("data/users.json");

    // --------------- Singleton --------------------

    /**
     * Holds the single instance of this DAO implementation.
     */
    private static AppUserDaoImpl instance;

    /**
     * Private constructor prevents instantiation from outside the class.
     */
    private AppUserDaoImpl(){}

    /**
     * Returns the single instance of this DAO.
     * Creates it if it does not already exist.
     *
     * @return the single AppUserDaoImpl instance
     */
    public static AppUserDaoImpl getInstance(){
        if (instance == null) {
            instance = new AppUserDaoImpl();
        }
        return instance;
    }

    // ---------------- CRUD methods ----------------

    /**
     * Adds a new AppUser to the list if it does not already exist.
     *
     * @param user the AppUser object to be added
     * @return the same AppUser object if added, or null if it already exists
     */
    @Override
    public AppUser persist (AppUser user) {
        if (!users.contains(user)){
            users.add(user);
            return user;
        } return null;
    }

    /**
     * Retrieves all AppUser objects.
     *
     * @return a list containing all AppUser objects
     */
    @Override
    public List<AppUser> findAll(){
        return users;
    }

    /**
     * Finds an AppUser by their username.
     *
     * @param username the username to search for (case-insensitive)
     * @return the found AppUser or null if not found
     */
    @Override
    public AppUser findByUsername(String username){
        return users.stream().filter(appUser -> appUser.getUsername()
                .equalsIgnoreCase(username)).findFirst().orElse(null);
    }
    /*
    @Override
    public void remove(String username){
        AppUser userToRemove = null;
        for(AppUser user:users) {
             if(user.getUsername().equalsIgnoreCase(username)){
                 userToRemove = user;
             }
        }
        users.remove(userToRemove);
    }
    */

    /**
     * Removes an AppUser from the list by their username.
     *
     * @param username the username of the AppUser to remove
     */
    @Override
    public void remove (String username){
       users.remove(users.stream().filter(appUser -> appUser.getUsername()
                    .equalsIgnoreCase(username)).findFirst().orElse(null));
    }

    // ===== JSON persistence =====
    public void saveAll() {
        JsonUtil.writeToFile(users, file);
    }

    public void loadAll() {
        try {
            if (!Files.exists(file)) return; // First run — file does not exist
            List<AppUser> list = JsonUtil.readFromFile(
                    file,
                    new TypeReference<List<AppUser>>() {
                    }
            );
            users.clear();
            users.addAll(list);

            } catch (Exception e) {
            throw new RuntimeException("Failed to load AppUser from JSON", e);
        }
    }
}
