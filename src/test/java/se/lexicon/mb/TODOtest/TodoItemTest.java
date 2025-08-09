package se.lexicon.mb.TODOtest;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.lexicon.mb.OOP.TODO.Person;
import se.lexicon.mb.OOP.TODO.TodoItem;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class TodoItemTest {

    @Test
    void testConstructorAndGetters() {
        Person creator = new Person("M", "B", "mb@m.se");
        TodoItem item = new TodoItem("A", "B",
                LocalDate.of(2025, 9, 1),
                creator);
        assertEquals("A", item.getTitle());
        assertEquals("B", item.getDescription());
        assertEquals (LocalDate.of(2025, 9, 1), item.getDeadline());
        assertFalse(item.isDone());
        assertSame(creator, item.getCreator()); //
    }

    @Test
    @DisplayName("setId can only be called once")
    void setIdOnlyOnce() {
        TodoItem item = new TodoItem("A", "B",
                LocalDate.now().plusDays(1),
                new Person("M", "B", "mb@m.se"));

        item.setId(1);
        assertEquals(1, item.getId());

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> item.setId(2));
        assertTrue(ex.getMessage().contains("ID already set"));
    }

    @Test
    @DisplayName("setDeadline: rejects null and accepts past dates")
    void setDeadlineValidation() {
        TodoItem item = new TodoItem("X", "B",
                LocalDate.now().plusDays(1),
                new Person("M", "B", "mb@m.se"));

        assertThrows(NullPointerException.class, () -> item.setDeadline(null));

        LocalDate past = LocalDate.now().minusDays(1);
        item.setDeadline(past);
        assertEquals(past, item.getDeadline());
        assertTrue(item.isOverdue());
    }

    @Test
    @DisplayName("isOverdue returns correct result for past and future deadlines")
    void isOverdueWorks() {
        TodoItem future = new TodoItem("X", "B",
                LocalDate.now().plusDays(3),
                new Person("M", "B", "mb@m.se"));
        assertFalse(future.isOverdue());

        TodoItem past = new TodoItem("Y", "B",
                LocalDate.now().minusDays(3),
                new Person("M", "B", "mb@m.se"));
        assertTrue(past.isOverdue());
    }

    @Test
    @DisplayName("setDone changes completion status")
    void setDoneToggles() {
        TodoItem item = new TodoItem("X", "B",
                LocalDate.now().plusDays(1),
                new Person("M", "B", "mb@m.se"));
        assertFalse(item.isDone());

        item.setDone(true);
        assertTrue(item.isDone());

        item.setDone(false);
        assertFalse(item.isDone());
    }

    @Test
    @DisplayName("equals and hashCode use id, title, description, deadline, done (creator ignored)")
    void equalsAndHashCode() {
        Person p1 = new Person("M", "B", "mb@m.se");
        Person p2 = new Person("Other", "Person", "o@p.se");

        LocalDate ddl = LocalDate.of(2025, 9, 1);

        TodoItem a = new TodoItem("A", "B", ddl, p1);
        a.setId(10);
        TodoItem b = new TodoItem("A", "B", ddl, p2);
        b.setId(10);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());

        b.setDone(true);
        assertNotEquals(a, b);
    }

    @Test
    @DisplayName("toString contains key fields and creator name")
    void toStringContainsFields() {
        Person creator = new Person("M", "B", "mb@m.se");
        TodoItem item = new TodoItem("A", "B",
                LocalDate.of(2025, 9, 1), creator);
        item.setId(5);

        String s = item.toString();
        assertAll(
                () -> assertTrue(s.contains("id=5")),
                () -> assertTrue(s.contains("title='A'")),
                () -> assertTrue(s.contains("description='B'")),
                () -> assertTrue(s.contains("deadline=2025-09-01")),
                () -> assertTrue(s.contains("creator=M B"))
        );
    }
}
