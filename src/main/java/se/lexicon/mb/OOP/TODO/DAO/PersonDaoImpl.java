package se.lexicon.mb.OOP.TODO.DAO;

import se.lexicon.mb.OOP.TODO.AppUser;
import se.lexicon.mb.OOP.TODO.Person;

import java.util.ArrayList;
import java.util.List;

public class PersonDaoImpl implements PersonDao {
    // List to store all registered users
    private List<Person> persons = new ArrayList<>();

    //Singleton
    private static PersonDaoImpl instance;

    private PersonDaoImpl() {}

    public static PersonDaoImpl getInstance() {
        if(instance==null){
            instance = new PersonDaoImpl();
        }
        return instance;
    }

    @Override
    public Person persist (Person person) {
        if (!persons.contains(person)){
            persons.add(person);
            return person;
        } return null;
    }
    @Override
    public List<Person> findAll(){
        return persons;
    }

    @Override
    public Person findById(int id){
        return persons.stream().filter(person -> person.getId()==id)
                .findFirst().orElse(null);
    }

    @Override
    public Person findByEmail(String email){
        return persons.stream().filter(person -> person.getEmail()
                .equalsIgnoreCase(email)).findFirst().orElse(null);
    }

    @Override
    public void remove (int id){
        persons.remove(persons.stream().filter(person -> person.getId()==id)
                .findFirst().orElse(null));
    }
}
