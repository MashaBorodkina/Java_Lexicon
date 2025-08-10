package se.lexicon.mb.TODOtest;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.lexicon.mb.OOP.TODO.AppRole;
import se.lexicon.mb.OOP.TODO.AppUser;

import static org.junit.jupiter.api.Assertions.*;

public class AppUserTest {
    @Test
    @DisplayName("Constructor should set username, password, and role correctly")
    void testConstructorAndGetters() {
        AppUser user = new AppUser("Maria", "password123", AppRole.ROLE_APP_USER);
        assertEquals("Maria", user.getUsername());
        assertEquals (AppRole.ROLE_APP_USER, user.getRole());
        assertNotEquals("password123", user.getPassword(), "password must be hashed");
        assertTrue(user.checkPassword("password123"), "hash must verify against raw password");

    }
    @Test
    @DisplayName("Constructor should throw when username is empty")
    void shouldThrowExceptionWhenUsernameIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new AppUser("", "password123", AppRole.ROLE_APP_USER);
        });
    }
    @Test
    @DisplayName("Constructor should throw when password is empty")
    void shouldThrowExceptionWhenPasswordIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new AppUser("Maria Borodkina", "", AppRole.ROLE_APP_USER);
        });
    }
    @Test
    @DisplayName("Constructor should throw when role is null")
    void shouldThrowExceptionWhenRoleIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new AppUser("Maria Borodkina", "password123", null);
        });
    }
    @Test
    @DisplayName("equals should return true for same username (ignoring password)")
    void testEquals_sameData_returnTrue(){
        AppUser user1 = new AppUser("Maria Borodkina", "password123", AppRole.ROLE_APP_USER);
        AppUser user2 = new AppUser("Maria Borodkina", "password", AppRole.ROLE_APP_USER);
        assertEquals(user1, user2);
        }
    @Test
    @DisplayName("equals should return false for different usernames")
    void testEquals_differentName_returnFalse(){
        AppUser user1 = new AppUser("Anna", "password123", AppRole.ROLE_APP_USER);
        AppUser user2 = new AppUser("Maria", "password", AppRole.ROLE_APP_USER);
        assertNotEquals(user1, user2);
    }
    @Test
    @DisplayName("equals should return false when compared with null")
    void testEquals_withNull_returnFalse(){
        AppUser user1 = new AppUser("Anna", "password123", AppRole.ROLE_APP_USER);
        assertNotEquals(user1, null);
    }
    @Test
    @DisplayName("equals should return false when compared with a different type")
    void testEquals_withDifferentType_returnFalse(){
        AppUser user1 = new AppUser("Anna", "password123", AppRole.ROLE_APP_USER);
        String notUser = "it is different string";
        assertNotEquals(user1, notUser);
    }
    @Test
    @DisplayName("equals should return true when comparing the same object")
    void testEquals_withSelf_returnTrue(){
        AppUser user = new AppUser("Anna", "password123", AppRole.ROLE_APP_USER);
        assertEquals(user, user);
    }

    @Test
    @DisplayName("setPassword should throw when value is empty or blank")
    void setPassword_shouldThrowExceptionWhenEmpty() {
        AppUser user = new AppUser("Maria", "password123", AppRole.ROLE_APP_USER);
        assertThrows(IllegalArgumentException.class, () -> user.setPassword("  "));
    }

    @Test
    @DisplayName("setUsername should throw when value is null")
    void setUsername_shouldThrowExceptionWhenNull() {
        AppUser user = new AppUser("Maria", "password123", AppRole.ROLE_APP_USER);
        assertThrows(IllegalArgumentException.class, () -> user.setUsername(null));
    }

    @Test
    @DisplayName("setRole should throw when value is null")
    void setRole_shouldThrowExceptionWhenNull() {
        AppUser user = new AppUser("Maria", "password123", AppRole.ROLE_APP_USER);
        assertThrows(IllegalArgumentException.class, () -> user.setRole(null));
    }

    @Test
    @DisplayName("setRole should update role correctly")
    void setRole_shouldUpdateRole() {
        AppUser user = new AppUser("Maria", "password123", AppRole.ROLE_APP_USER);
        user.setRole(AppRole.ROLE_APP_ADMIN);
        assertEquals(AppRole.ROLE_APP_ADMIN, user.getRole());
    }

    @Test
    @DisplayName("hashCode should match for users with same username")
    void testHashCode_sameUser_returnTrue(){
        AppUser user1 = new AppUser("Anna", "password123", AppRole.ROLE_APP_USER);
        AppUser user2 = new AppUser("Anna", "password456", AppRole.ROLE_APP_USER);
        assertEquals(user1, user2);
        assertEquals(user1.hashCode(), user2.hashCode());
    }

    @Test
    @DisplayName("hashCode should differ for users with different usernames")
    void testHashCode_differentUsers_returnTrue(){
        AppUser user1 = new AppUser("Maria", "password123", AppRole.ROLE_APP_USER);
        AppUser user2 = new AppUser("Anna", "password456", AppRole.ROLE_APP_USER);
        assertNotEquals(user1.hashCode(), user2.hashCode());
    }

    @Test
    @DisplayName("toString should return expected format")
    void testToString_returnTrue(){
        AppUser user1 = new AppUser("Maria", "password123", AppRole.ROLE_APP_USER);
        String expected = "AppUser{username = Maria, role = ROLE_APP_USER}";
        assertEquals(expected, user1.toString());
    }
}