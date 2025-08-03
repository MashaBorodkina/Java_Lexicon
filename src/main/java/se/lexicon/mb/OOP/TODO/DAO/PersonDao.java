package se.lexicon.mb.OOP.TODO.DAO;

import se.lexicon.mb.OOP.TODO.Person;

public interface PersonDao extends GenericDAO<Person> {
    Person findById(int id);
    Person findByEmail(String email);
    void remove(int id);
}
