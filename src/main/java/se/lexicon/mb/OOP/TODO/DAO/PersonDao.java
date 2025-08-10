package se.lexicon.mb.OOP.TODO.DAO;

import se.lexicon.mb.OOP.TODO.Person;

/**
 * Defines operations for managing Person objects.
 */
public interface PersonDao extends GenericDAO<Person> {
    Person findById(int id);
    Person findByEmail(String email);
    void remove(int id);
}
