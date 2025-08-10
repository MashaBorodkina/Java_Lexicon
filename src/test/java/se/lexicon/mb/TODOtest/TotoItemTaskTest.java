package se.lexicon.mb.TODOtest;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.lexicon.mb.OOP.TODO.Person;
import se.lexicon.mb.OOP.TODO.TodoItem;
import se.lexicon.mb.OOP.TODO.TodoItemTask;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class TotoItemTaskTest {
    @Test
    @DisplayName("Constructor sets todoItem and assignee; assigned reflects assignee presence")
    void testConstructorAndGetters() {
        Person creator = new Person("Maria", "B", "m@b.se");
        TodoItem todoItem = new TodoItem("Title", "Description", LocalDate.now().plusDays(1), creator);
        Person assignee = new Person("Anna", "K", "a@k.se");

        TodoItemTask taskWithAssignee = new TodoItemTask(todoItem, assignee);
        assertEquals(todoItem, taskWithAssignee.getTodoItem());
        assertEquals(assignee, taskWithAssignee.getAssignee());
        assertTrue(taskWithAssignee.isAssigned());

        TodoItemTask taskWithoutAssignee = new TodoItemTask(todoItem, null);
        assertEquals(todoItem, taskWithoutAssignee.getTodoItem());
        assertNull(taskWithoutAssignee.getAssignee());
        assertFalse(taskWithoutAssignee.isAssigned());
    }

    @Test
    @DisplayName("setId can only be called once")
    void setIdOnlyOnce() {
        TodoItemTask task = new TodoItemTask(
                new TodoItem("T", "D", LocalDate.now().plusDays(1), new Person("M", "B", "m@b.se")),
                null
        );
        task.setId(1);
        assertEquals(1, task.getId());
        assertThrows(IllegalStateException.class, () -> task.setId(2));
    }

    @Test
    @DisplayName("setTodoItem should reject null and accept non-null value")
    void setTodoItemValidation() {
        TodoItemTask task = new TodoItemTask(
                new TodoItem("T", "D", LocalDate.now().plusDays(1), new Person("M", "B", "m@b.se")),
                null
        );
        assertThrows(NullPointerException.class, () -> task.setTodoItem(null));

        TodoItem newItem = new TodoItem("New", "Desc", LocalDate.now().plusDays(2), new Person("A", "B", "a@b.se"));
        task.setTodoItem(newItem);
        assertEquals(newItem, task.getTodoItem());
    }

    @Test
    @DisplayName("setAssignee updates assigned flag")
    void setAssigneeUpdatesAssigned() {
        TodoItemTask task = new TodoItemTask(
                new TodoItem("T", "D", LocalDate.now().plusDays(1), new Person("M", "B", "m@b.se")),
                null
        );
        assertFalse(task.isAssigned());

        Person assignee = new Person("A", "B", "a@b.se");
        task.setAssignee(assignee);
        assertEquals(assignee, task.getAssignee());
        assertTrue(task.isAssigned());

        task.setAssignee(null);
        assertNull(task.getAssignee());
        assertFalse(task.isAssigned());
    }

    @Test
    @DisplayName("setAssigned false clears assignee; setAssigned true without assignee throws exception")
    void setAssignedBehavior() {
        Person assignee = new Person("A", "B", "a@b.se");
        TodoItemTask task = new TodoItemTask(
                new TodoItem("T", "D", LocalDate.now().plusDays(1), new Person("M", "B", "m@b.se")),
                assignee
        );

        task.setAssigned(false);
        assertFalse(task.isAssigned());
        assertNull(task.getAssignee());

        assertThrows(IllegalStateException.class, () -> task.setAssigned(true));

        task.setAssignee(assignee);
        task.setAssigned(true);
        assertTrue(task.isAssigned());
    }

    @Test
    @DisplayName("equals and hashCode match when id, assigned, todoItem, and assignee are the same")
    void equalsAndHashCodeSame() {
        Person creator = new Person("M", "B", "m@b.se");
        TodoItem todoItem = new TodoItem("T", "D", LocalDate.now().plusDays(1), creator);
        Person assignee = new Person("A", "B", "a@b.se");

        TodoItemTask task1 = new TodoItemTask(todoItem, assignee);
        TodoItemTask task2 = new TodoItemTask(todoItem, assignee);

        task1.setId(5);
        task2.setId(5);
        task1.setAssigned(true);
        task2.setAssigned(true);

        assertEquals(task1, task2);
        assertEquals(task1.hashCode(), task2.hashCode());
    }

    @Test
    @DisplayName("equals returns false when assignee references differ")
    void equalsDifferentAssigneeReference() {
        Person creator = new Person("M", "B", "m@b.se");
        TodoItem todoItem = new TodoItem("T", "D", LocalDate.now().plusDays(1), creator);

        Person assignee1 = new Person("A", "B", "a@b.se");
        Person assignee2 = new Person("A", "B", "a@b.se");

        TodoItemTask task1 = new TodoItemTask(todoItem, assignee1);
        TodoItemTask task2 = new TodoItemTask(todoItem, assignee2);

        task1.setId(7);
        task2.setId(7);
        task1.setAssigned(true);
        task2.setAssigned(true);

        assertNotEquals(task1, task2);
    }

    @Test
    @DisplayName("equals returns false when todoItem or assigned flag differ")
    void equalsDifferentTodoItemOrAssigned() {
        Person creator = new Person("M", "B", "m@b.se");
        Person assignee = new Person("A", "B", "a@b.se");

        TodoItemTask task1 = new TodoItemTask(
                new TodoItem("A", "D", LocalDate.now().plusDays(1), creator),
                assignee
        );
        TodoItemTask task2 = new TodoItemTask(
                new TodoItem("B", "D", LocalDate.now().plusDays(1), creator),
                assignee
        );

        task1.setId(1);
        task2.setId(1);
        task1.setAssigned(true);
        task2.setAssigned(true);

        assertNotEquals(task1, task2);

        TodoItem sameItem = new TodoItem("C", "D", LocalDate.now().plusDays(1), creator);
        task1.setTodoItem(sameItem);
        task2.setTodoItem(sameItem);

        task2.setAssigned(false);
        assertNotEquals(task1, task2);
    }

    @Test
    @DisplayName("toString contains id, assigned, todoItem, and assignee")
    void toStringContainsFields() {
        Person creator = new Person("M", "B", "m@b.se");
        TodoItem todoItem = new TodoItem("Print", "Desc", LocalDate.now().plusDays(1), creator);
        Person assignee = new Person("A", "B", "a@b.se");

        TodoItemTask task = new TodoItemTask(todoItem, assignee);
        task.setId(12);

        String s = task.toString();
        assertTrue(s.contains("id:12"));
        assertTrue(s.contains("assigned:true"));
        assertTrue(s.contains("ToDoItem"));
        assertTrue(s.contains("assignee"));
    }

}
