package se.lexicon.mb.TODOtest.daoTest;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.lexicon.mb.OOP.TODO.DAO.PersonDaoImpl;
import se.lexicon.mb.OOP.TODO.Person;
import se.lexicon.mb.OOP.TODO.sequencer.PersonIdSequencer;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class PersonDaoImplTest {
    private final Path file = Path.of("data/person.json");

    @BeforeEach
    void setup() throws Exception {
        // Clean persisted file and in-memory state before each test
        Files.deleteIfExists(file);
        PersonDaoImpl.getInstance().findAll().clear();
        PersonIdSequencer.setCurrentId(0);
    }

    // Adjust this factory to your actual Person constructor if needed.
    private Person p(String first, String last, String email) {
        return new Person(first, last, email);
    }

    @Test
    @DisplayName("persist() assigns ID and stores person")
    void persist_adds_person_and_sets_id() {
        PersonDaoImpl dao = PersonDaoImpl.getInstance();

        Person alice = p("Alice", "Doe", "alice@example.com");
        Person persisted = dao.persist(alice);

        assertNotNull(persisted, "persist should return the saved person");
        assertEquals(1, dao.findAll().size(), "exactly one person expected");
        assertTrue(persisted.getId() > 0, "ID should be assigned");
    }

    @Test
    @DisplayName("findByEmail() is case-insensitive")
    void findByEmail_case_insensitive() {
        PersonDaoImpl dao = PersonDaoImpl.getInstance();
        dao.persist(p("Bob", "Smith", "bob.smith@Example.com"));

        Person found = dao.findByEmail("BOB.SMITH@example.COM");

        assertNotNull(found, "person should be found ignoring case");
        assertEquals("bob.smith@Example.com", found.getEmail());
    }

    @Test
    @DisplayName("findById() returns the correct person")
    void findById_returns_correct_person() {
        PersonDaoImpl dao = PersonDaoImpl.getInstance();
        Person c1 = dao.persist(p("Carol", "Jones", "carol@example.com"));
        Person c2 = dao.persist(p("Dave", "Lee", "dave@example.com"));

        Person byId = dao.findById(c2.getId());

        assertNotNull(byId);
        assertEquals(c2.getEmail(), byId.getEmail());
    }

    @Test
    @DisplayName("remove() deletes by ID")
    void remove_deletes_by_id() {
        PersonDaoImpl dao = PersonDaoImpl.getInstance();
        Person eve = dao.persist(p("Eve", "Stone", "eve@example.com"));
        assertEquals(1, dao.findAll().size());

        dao.remove(eve.getId());

        assertEquals(0, dao.findAll().size(), "list should be empty after removal");
        assertNull(dao.findById(eve.getId()), "removed person should not be found");
    }

    @Test
    @DisplayName("saveAll() writes JSON and loadAll() restores persons and sequencer")
    void save_and_load_roundtrip_and_sequencer() {
        PersonDaoImpl dao = PersonDaoImpl.getInstance();

        Person p1 = dao.persist(p("Maria", "Lopez", "maria@example.com"));
        Person p2 = dao.persist(p("Nina", "Kim", "nina@example.com"));
        int maxIdBefore = Math.max(p1.getId(), p2.getId());

        dao.saveAll();
        assertTrue(Files.exists(file), "data/person.json must be created");

        dao.findAll().clear();
        PersonIdSequencer.setCurrentId(0); // simulate fresh app start
        dao.loadAll();

        assertEquals(2, dao.findAll().size(), "two persons should be loaded");
        assertNotNull(dao.findByEmail("maria@example.com"));
        assertNotNull(dao.findByEmail("nina@example.com"));

        Person after = dao.persist(p("Olga", "Park", "olga@example.com"));
        assertTrue(after.getId() > maxIdBefore,
                "sequencer should continue from the highest existing ID after loadAll()");
    }

    @Test
    @DisplayName("persist() returns null for duplicates if equals treats them as equal")
    void persist_duplicate_returns_null_if_equals_thinks_equal() {
        PersonDaoImpl dao = PersonDaoImpl.getInstance();

        // This assumes Person.equals(...) considers these two equal (e.g., same email as a business key).
        Person a = p("Zoe", "Miller", "zoe@example.com");
        Person b = p("Zoe", "Miller", "zoe@example.com");

        assertNotNull(dao.persist(a));
        Person second = dao.persist(b);

        // If your equals() does NOT treat them as duplicates, change this to assertNotNull(second).
        assertNull(second, "persist should return null for duplicates if equals() treats them equal");
    }
}
