package se.lexicon.mb.TODOtest;

import org.junit.jupiter.api.Test;
import se.lexicon.mb.OOP.TODO.AppRole;
import se.lexicon.mb.OOP.TODO.AppUser;

import static org.junit.jupiter.api.Assertions.*;

public class AppUserTest {
    @Test
    void testConstructorAndGetters() {
        AppUser user = new AppUser("Maria", "password123", AppRole.ROLE_APP_USER);
        assertEquals("Maria", user.getUsername());
        assertEquals("password123", user.getPassword());
        assertEquals (AppRole.ROLE_APP_USER, user.getRole());
    }
    @Test
    void shouldThrowExceptionWhenUsernameIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new AppUser("", "password123", AppRole.ROLE_APP_USER);
        });
    }
    @Test
    void shouldThrowExceptionWhenPasswordIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new AppUser("Maria Borodkina", "", AppRole.ROLE_APP_USER);
        });
    }
    @Test
    void shouldThrowExceptionWhenRoleIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new AppUser("Maria Borodkina", "password123", null);
        });
    }
    @Test
    void testEquals_sameData_returnTrue(){
        AppUser user1 = new AppUser("Maria Borodkina", "password123", AppRole.ROLE_APP_USER);
        AppUser user2 = new AppUser("Maria Borodkina", "password", AppRole.ROLE_APP_USER);
        assertEquals(user1, user2);
        }
    @Test
    void testEquals_differentName_returnFalse(){
        AppUser user1 = new AppUser("Anna", "password123", AppRole.ROLE_APP_USER);
        AppUser user2 = new AppUser("Maria", "password", AppRole.ROLE_APP_USER);
        assertNotEquals(user1, user2);
    }
    @Test
    void testEquals_withNull_returnFalse(){
        AppUser user1 = new AppUser("Anna", "password123", AppRole.ROLE_APP_USER);
        assertNotEquals(user1, null);
    }
    @Test
    void testEquals_withDifferentType_returnFalse(){
        AppUser user1 = new AppUser("Anna", "password123", AppRole.ROLE_APP_USER);
        String notUser = "it is different string";
        assertNotEquals(user1, notUser);
    }
    @Test
    void testEquals_withSelf_returnTrue(){
        AppUser user = new AppUser("Anna", "password123", AppRole.ROLE_APP_USER);
        assertEquals(user, user);
    }

    @Test
    void setPassword_shouldThrowExceptionWhenEmpty() {
        AppUser user = new AppUser("Maria", "password123", AppRole.ROLE_APP_USER);
        assertThrows(IllegalArgumentException.class, () -> user.setPassword("  "));
    }

    @Test
    void setUsername_shouldThrowExceptionWhenNull() {
        AppUser user = new AppUser("Maria", "password123", AppRole.ROLE_APP_USER);
        assertThrows(IllegalArgumentException.class, () -> user.setUsername(null));
    }

    @Test
    void setRole_shouldThrowExceptionWhenNull() {
        AppUser user = new AppUser("Maria", "password123", AppRole.ROLE_APP_USER);
        assertThrows(IllegalArgumentException.class, () -> user.setRole(null));
    }

    @Test
    void setRole_shouldUpdateRole() {
        AppUser user = new AppUser("Maria", "password123", AppRole.ROLE_APP_USER);
        user.setRole(AppRole.ROLE_APP_ADMIN);
        assertEquals(AppRole.ROLE_APP_ADMIN, user.getRole());
    }

    @Test
    void testHashCode_sameUser_returnTrue(){
        AppUser user1 = new AppUser("Anna", "password123", AppRole.ROLE_APP_USER);
        AppUser user2 = new AppUser("Anna", "password456", AppRole.ROLE_APP_USER);
        assertEquals(user1, user2);
        assertEquals(user1.hashCode(), user2.hashCode());
    }

    @Test
    void testHashCode_differentUsers_returnTrue(){
        AppUser user1 = new AppUser("Maria", "password123", AppRole.ROLE_APP_USER);
        AppUser user2 = new AppUser("Anna", "password456", AppRole.ROLE_APP_USER);
        assertNotEquals(user1.hashCode(), user2.hashCode());
    }

    @Test
    void testToString_returnTrue(){
        AppUser user1 = new AppUser("Maria", "password123", AppRole.ROLE_APP_USER);
        String expected = "AppUser{username = Maria, role = ROLE_APP_USER}";
        assertEquals(expected, user1.toString());
    }
}