package se.lexicon.mb.OOP.TODO.DAO;

import com.fasterxml.jackson.core.type.TypeReference;

import se.lexicon.mb.OOP.TODO.JsonUtil;
import se.lexicon.mb.OOP.TODO.Person;
import se.lexicon.mb.OOP.TODO.sequencer.PersonIdSequencer;


import java.util.ArrayList;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Implementation of the PersonDao interface.
 * Stores tasks in memory (List) and provides methods to add, search, and remove them.
 * Uses the Singleton pattern to ensure only one DAO instance exists in the application.
 */
public class PersonDaoImpl implements PersonDao {
    // List to store all registered users
    private List<Person> persons = new ArrayList<>();

    // Path to Json file
    private final Path file = Path.of("data/person.json");

    //---------------Singleton--------------------
    /**
     * Static variable to hold the single instance of the class.
     */
    private static PersonDaoImpl instance;


    private PersonDaoImpl() {}

   public static PersonDaoImpl getInstance() {
        if(instance==null){
            instance = new PersonDaoImpl();
        }
        return instance;
    }

    // ---------------- CRUD methods ----------------

    /**
     * Adds a new Person to the list if it does not already exist.
     *
     * @param person the Person to be added
     * @return the same Person object if added, or null if it already exists
     */

    @Override
    public Person persist (Person person) {
        if (person == null) return null;
        String email = person.getEmail();
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        // reject duplicate emails (case-insensitive)
        if (findByEmail(email) != null) {
            return null;
        }
        person.setId(PersonIdSequencer.getInstance().nextId());
        persons.add(person);
        return person;
    }

    /**
     * Retrieves all Person objects.
     *
     * @return a list containing all Person objects
     */
    @Override
    public List<Person> findAll(){
        return persons;
    }

    /**
     * Finds a Person by their ID.
     *
     * @param id the unique identifier of the Person
     * @return the found Person or null if not found
     */
    @Override
    public Person findById(int id){
        return persons.stream().filter(person -> person.getId()==id)
                .findFirst().orElse(null);
    }

    /**
     * Finds a Person by their email address.
     *
     * @param email the email address to search for (case-insensitive)
     * @return the found Person or null if not found
     */
    @Override
    public Person findByEmail(String email){
        return persons.stream().filter(person -> person.getEmail()
                .equalsIgnoreCase(email)).findFirst().orElse(null);
    }

    /**
     * Removes a Person from the list by their ID.
     *
     * @param id the unique identifier of the Person to remove
     */
    @Override
    public void remove (int id){
        persons.remove(persons.stream().filter(person -> person.getId()==id)
                .findFirst().orElse(null));
    }

    // ===== JSON persistence =====
    public void saveAll() {
        JsonUtil.writeToFile(persons, file);
    }

    public void loadAll() {
        try {
            if (!Files.exists(file)) return; // First run — file does not exist
            List<Person> list = JsonUtil.readFromFile(
                    file,
                    new TypeReference<List<Person>>() {
                    }
            );
            persons.clear();
            persons.addAll(list);

            // Ensure the sequencer continues from the highest existing ID after loading items
            int maxId = persons.stream().mapToInt(Person::getId).max().orElse(0);
            PersonIdSequencer.setCurrentId(maxId);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load Person from JSON", e);
        }
    }
}
