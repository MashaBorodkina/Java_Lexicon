package se.lexicon.mb.OOP.TODO.DAO;

import se.lexicon.mb.OOP.TODO.TodoItem;
import java.time.LocalDate;
import java.util.Collection;

/**
 * Defines operations for managing TodoItem objects.
 */
public interface TodoItemDao extends GenericDAO<TodoItem> {
    TodoItem findById(int id);
    Collection<TodoItem> findAllByDoneStatus(boolean done);
    Collection<TodoItem> findByTitleContains(String title);
    Collection<TodoItem> findByPersonId(int personId);
    Collection<TodoItem> findByDeadlineBefore(LocalDate date);
    Collection<TodoItem> findByDeadlineAfter(LocalDate date);
    void remove (int id);
}
