package se.lexicon.mb.TODOtest.daoTest;

import org.junit.jupiter.api.*;
import se.lexicon.mb.OOP.TODO.DAO.TodoItemDaoImpl;
import se.lexicon.mb.OOP.TODO.Person;
import se.lexicon.mb.OOP.TODO.TodoItem;

import java.nio.file.*;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class TodoItemDaoImplTest {
    private final Path file = Path.of("data/todo-items.json");

    @BeforeEach
    void cleanFile() throws Exception {
        Files.deleteIfExists(file);
        TodoItemDaoImpl.getInstance().findAll().clear();
    }

    @Test
    @DisplayName("persist should add item and assign id")
    void persist_adds_and_assigns_id() {
        TodoItemDaoImpl dao = TodoItemDaoImpl.getInstance();
        TodoItem t = new TodoItem("A","B", LocalDate.now().plusDays(1),
                new Person("M","B","m@b.se"));
        dao.persist(t);
        assertTrue(t.getId() > 0);
        assertEquals(1, dao.findAll().size());
    }

    @Test
    @DisplayName("findById returns previously persisted item")
    void findById_returns_item() {
        TodoItemDaoImpl dao = TodoItemDaoImpl.getInstance();
        TodoItem t = new TodoItem("A","B", LocalDate.now().plusDays(1),
                new Person("M","B","m@b.se"));
        dao.persist(t);
        assertEquals(t, dao.findById(t.getId()));
    }

    @Test
    @DisplayName("findByTitleContains is case-insensitive")
    void findByTitleContains_case_insensitive() {
        TodoItemDaoImpl dao = TodoItemDaoImpl.getInstance();
        dao.persist(new TodoItem("Do Homework","D", LocalDate.now().plusDays(1),
                new Person("M","B","m@b.se")));
        assertFalse(dao.findByTitleContains("home").isEmpty());
    }

    @Test
    @DisplayName("findAllByDoneStatus filters by done flag")
    void findAllByDoneStatus_filters() {
        TodoItemDaoImpl dao = TodoItemDaoImpl.getInstance();
        TodoItem a = new TodoItem("A","D", LocalDate.now().plusDays(1),
                new Person("M","B","m@b.se"));
        TodoItem b = new TodoItem("B","D", LocalDate.now().plusDays(2),
                new Person("M","B","m@b.se"));
        b.setDone(true);
        dao.persist(a);
        dao.persist(b);
        assertEquals(1, dao.findAllByDoneStatus(true).size());
        assertEquals(1, dao.findAllByDoneStatus(false).size());
    }

    @Test
    @DisplayName("findByDeadlineBefore/After filter by date")
    void findByDeadline_filters() {
        TodoItemDaoImpl dao = TodoItemDaoImpl.getInstance();
        LocalDate today = LocalDate.now();
        dao.persist(new TodoItem("A","D", today.plusDays(1), new Person("M","B","m@b.se")));
        dao.persist(new TodoItem("B","D", today.plusDays(3), new Person("M","B","m@b.se")));
        assertEquals(2, dao.findByDeadlineAfter(today).size());
        assertEquals(0, dao.findByDeadlineBefore(today).size());
    }

    @Test
    @DisplayName("remove deletes item by id")
    void remove_deletes() {
        TodoItemDaoImpl dao = TodoItemDaoImpl.getInstance();
        TodoItem t = new TodoItem("A","D", LocalDate.now().plusDays(1), new Person("M","B","m@b.se"));
        dao.persist(t);
        dao.remove(t.getId());
        assertNull(dao.findById(t.getId()));
    }

    @Test
    @DisplayName("saveAll writes JSON file and loadAll restores items")
    void save_and_load_roundtrip() {
        TodoItemDaoImpl dao = TodoItemDaoImpl.getInstance();
        TodoItem t = new TodoItem("A","D", LocalDate.now().plusDays(2), new Person("M","B","m@b.se"));
        dao.persist(t);
        dao.saveAll();
        assertTrue(Files.exists(file));

        // simulation of a new launch
        dao.findAll().clear();
        dao.loadAll();
        assertEquals(1, dao.findAll().size());
        assertEquals("A", dao.findAll().get(0).getTitle());
    }
}
