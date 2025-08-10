package se.lexicon.mb.OOP.TODO.DAO;

import se.lexicon.mb.OOP.TODO.TodoItemTask;
import java.util.Collection;

/**
 * Defines operations for managing TodoItemTask objects.
 */
public interface TodoItemTaskDao extends GenericDAO<TodoItemTask> {
    TodoItemTask findById(int id);
    Collection<TodoItemTask> findByAssignedStatus(boolean status);
    Collection<TodoItemTask> findByPersonId(int personId);
    void remove (int id);
}
