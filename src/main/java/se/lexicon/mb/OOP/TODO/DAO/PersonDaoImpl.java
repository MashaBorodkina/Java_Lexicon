package se.lexicon.mb.OOP.TODO.DAO;

import se.lexicon.mb.OOP.TODO.Person;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of the PersonDao interface.
 * Stores tasks in memory (List) and provides methods to add, search, and remove them.
 * Uses the Singleton pattern to ensure only one DAO instance exists in the application.
 */
public class PersonDaoImpl implements PersonDao {
    // List to store all registered users
    private List<Person> persons = new ArrayList<>();

    //---------------Singleton--------------------
    /**
     * Static variable to hold the single instance of the class.
     */
    private static PersonDaoImpl instance;

    /**
     * Private constructor prevents creating objects from outside the class.
     */
    private PersonDaoImpl() {}

    /**
     * Returns the single instance of the class.
     * If it has not been created yet, it creates it.
     */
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
        if (!persons.contains(person)){
            persons.add(person);
            return person;
        } return null;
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
}
