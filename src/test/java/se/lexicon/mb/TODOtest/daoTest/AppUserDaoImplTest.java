package se.lexicon.mb.TODOtest.daoTest;

import org.junit.jupiter.api.*;
import se.lexicon.mb.OOP.TODO.AppRole;
import se.lexicon.mb.OOP.TODO.AppUser;
import se.lexicon.mb.OOP.TODO.DAO.AppUserDaoImpl;

import java.nio.file.*;

import static org.junit.jupiter.api.Assertions.*;

public class AppUserDaoImplTest {
    private final Path file = Path.of("data/users.json");

    @BeforeEach
    void cleanFile() throws Exception {
        Files.deleteIfExists(file);
        AppUserDaoImpl.getInstance().findAll().clear();
    }

    @Test
    @DisplayName("persist adds user when not exists")
    void persist_adds_user() {
        AppUserDaoImpl dao = AppUserDaoImpl.getInstance();
        AppUser u = new AppUser("Maria","password123", AppRole.ROLE_APP_USER);
        dao.persist(u);
        assertTrue(u.checkPassword("password123")); // password wright
        assertFalse(u.checkPassword("wrong-pass")); // password wrong
    }

    @Test
    @DisplayName("persist returns null for duplicate username")
    void persist_duplicate_returns_null() {
        AppUserDaoImpl dao = AppUserDaoImpl.getInstance();
        dao.persist(new AppUser("Anna","x", AppRole.ROLE_APP_USER));
        AppUser result = dao.persist(new AppUser("Anna","y", AppRole.ROLE_APP_USER));
        assertNull(result);
        assertEquals(1, dao.findAll().size());
    }

    @Test
    @DisplayName("findByUsername is case-insensitive")
    void findByUsername_case_insensitive() {
        AppUserDaoImpl dao = AppUserDaoImpl.getInstance();
        dao.persist(new AppUser("Admin","x", AppRole.ROLE_APP_ADMIN));
        assertNotNull(dao.findByUsername("admin"));
    }

    @Test
    @DisplayName("remove deletes user by username")
    void remove_deletes_user() {
        AppUserDaoImpl dao = AppUserDaoImpl.getInstance();
        dao.persist(new AppUser("User","x", AppRole.ROLE_APP_USER));
        dao.remove("user");
        assertNull(dao.findByUsername("User"));
    }

    @Test
    @DisplayName("saveAll writes users.json and loadAll restores users")
    void save_and_load_roundtrip() {
        AppUserDaoImpl dao = AppUserDaoImpl.getInstance();
        dao.persist(new AppUser("Maria","password123", AppRole.ROLE_APP_USER));
        dao.saveAll();
        assertTrue(Files.exists(file));

        dao.findAll().clear();
        dao.loadAll();
        assertEquals(1, dao.findAll().size());
        assertEquals("Maria", dao.findAll().get(0).getUsername());

    }
    @Test
    @DisplayName("checkPassword verifies hashed password correctly")
    void checkPassword_verifies_hash() {
        AppUser user = new AppUser("TestUser","S3cret!", AppRole.ROLE_APP_USER);
        assertTrue(user.checkPassword("S3cret!"));
        assertFalse(user.checkPassword("not-it"));
    }
}
