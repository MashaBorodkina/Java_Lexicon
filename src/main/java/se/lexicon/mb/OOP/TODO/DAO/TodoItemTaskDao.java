package se.lexicon.mb.OOP.TODO.DAO;

import se.lexicon.mb.OOP.TODO.Person;
import se.lexicon.mb.OOP.TODO.TodoItemTask;

import java.util.Collection;

public interface TodoItemTaskDao extends GenericDAO<TodoItemTask> {
    TodoItemTask findById(int id);
    Collection<TodoItemTask> findByAssignedStatus(boolean status);
    Collection<TodoItemTask> findByPersonId(int personId);
    void remove (int id);
}
