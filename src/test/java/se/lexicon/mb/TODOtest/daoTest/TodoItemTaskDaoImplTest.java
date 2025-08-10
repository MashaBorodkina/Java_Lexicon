package se.lexicon.mb.TODOtest.daoTest;

import org.junit.jupiter.api.*;
import se.lexicon.mb.OOP.TODO.DAO.TodoItemTaskDaoImpl;
import se.lexicon.mb.OOP.TODO.Person;
import se.lexicon.mb.OOP.TODO.TodoItem;
import se.lexicon.mb.OOP.TODO.TodoItemTask;

import java.nio.file.*;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class TodoItemTaskDaoImplTest {
    private final Path file = Path.of("data/todo-items-task.json");

    @BeforeEach
    void cleanFile() throws Exception {
        Files.deleteIfExists(file);
        TodoItemTaskDaoImpl.getInstance().findAll().clear();
    }

    @Test
    @DisplayName("persist should add task and assign id")
    void persist_adds_and_assigns_id() {
        TodoItemTaskDaoImpl dao = TodoItemTaskDaoImpl.getInstance();
        Person c = new Person("M","B","m@b.se");
        TodoItem item = new TodoItem("A","D", LocalDate.now().plusDays(2), c);
        TodoItemTask task = new TodoItemTask(item, null);

        dao.persist(task);
        assertTrue(task.getId() > 0);
        assertEquals(1, dao.findAll().size());
    }

    @Test
    @DisplayName("findByAssignedStatus filters by assigned flag")
    void findByAssignedStatus_filters() {
        TodoItemTaskDaoImpl dao = TodoItemTaskDaoImpl.getInstance();
        Person c = new Person("M","B","m@b.se");
        TodoItem i1 = new TodoItem("A","D", LocalDate.now().plusDays(1), c);
        TodoItem i2 = new TodoItem("B","D", LocalDate.now().plusDays(2), c);

        TodoItemTask t1 = new TodoItemTask(i1, null);
        TodoItemTask t2 = new TodoItemTask(i2, new Person("A","K","a@k.se"));

        dao.persist(t1);
        dao.persist(t2);

        assertEquals(1, dao.findByAssignedStatus(true).size());
        assertEquals(1, dao.findByAssignedStatus(false).size());
    }

    @Test
    @DisplayName("findByPersonId returns tasks only for that assignee")
    void findByPersonId_filters() {
        TodoItemTaskDaoImpl dao = TodoItemTaskDaoImpl.getInstance();
        Person assignee = new Person("A","K","a@k.se");
        Person creator = new Person("M","B","m@b.se");

        TodoItemTask t1 = new TodoItemTask(new TodoItem("A","D", LocalDate.now().plusDays(1), creator), assignee);
        TodoItemTask t2 = new TodoItemTask(new TodoItem("B","D", LocalDate.now().plusDays(2), creator), null);

        dao.persist(t1);
        dao.persist(t2);

        assertEquals(1, dao.findByPersonId(assignee.getId()).size());
    }

    @Test
    @DisplayName("remove deletes task by id")
    void remove_deletes_task() {
        TodoItemTaskDaoImpl dao = TodoItemTaskDaoImpl.getInstance();
        Person c = new Person("M","B","m@b.se");
        TodoItemTask t = new TodoItemTask(new TodoItem("A","D", LocalDate.now().plusDays(1), c), null);
        dao.persist(t);
        dao.remove(t.getId());
        assertNull(dao.findById(t.getId()));
    }

    @Test
    @DisplayName("saveAll writes tasks file and loadAll restores tasks")
    void save_and_load_roundtrip() {
        TodoItemTaskDaoImpl dao = TodoItemTaskDaoImpl.getInstance();
        Person c = new Person("M","B","m@b.se");
        TodoItemTask t = new TodoItemTask(new TodoItem("A","D", LocalDate.now().plusDays(2), c), null);

        dao.persist(t);
        dao.saveAll();
        assertTrue(Files.exists(file));

        dao.findAll().clear();
        dao.loadAll();
        assertEquals(1, dao.findAll().size());
        assertEquals("A", dao.findAll().get(0).getTodoItem().getTitle());
    }
}
