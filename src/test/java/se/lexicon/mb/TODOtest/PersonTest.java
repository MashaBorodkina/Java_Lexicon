package se.lexicon.mb.TODOtest;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.lexicon.mb.OOP.TODO.AppRole;
import se.lexicon.mb.OOP.TODO.AppUser;
import se.lexicon.mb.OOP.TODO.Person;

import static org.junit.jupiter.api.Assertions.*;

public class PersonTest {
    @Test
    @DisplayName("Constructor sets firstName, lastName, and email correctly")
    void testConstruct(){
        Person person = new Person("Maria", "Borodkina", "example@ex.se");
        assertEquals("Maria", person.getFirstName());
        assertEquals("Borodkina", person.getLastName());
        assertEquals("example@ex.se", person.getEmail());
        }
    @Test
    @DisplayName("Constructor throws when firstName is empty")
    void shouldThrowExceptionWhenFirstNameIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Person("", "Borodkina", "example@ex.se");
        });
    }

    @Test
    @DisplayName("Constructor throws when lastName is empty")
    void shouldThrowExceptionWhenLastNameIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Person ( "Maria", "", "example@ex.se");
        });
    }
    @Test
    @DisplayName("Constructor throws when email is empty")
    void shouldThrowExceptionWhenEmailIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Person( "Maria", "Borodkina", "");
        });
    }
    @Test
    @DisplayName("equals returns true for same firstName, lastName, and email")
    void testEquals_sameData_returnTrue(){
        Person user1 = new Person( "Maria", "Borodkina", "example@ex.se");
        Person user2 = new Person( "Maria", "Borodkina", "example@ex.se");
        assertEquals(user1, user2);
    }

    @Test
    @DisplayName("equals returns false for different names")
    void testEquals_differentName_returnFalse(){
        Person user1 = new Person("Anna", "Kram", "example1@ex.se");
        Person user2 = new Person("Maria", "Borodkina", "example2@ex.se");
        assertNotEquals(user1, user2);
    }

    @Test
    @DisplayName("equals returns false when compared with null")
    void testEquals_withNull_returnFalse(){
        Person user1 = new Person("Anna", "Kram", "example1@ex.se");
        assertNotEquals(user1, null);
    }

    @Test
    @DisplayName("equals returns false when compared with different type")
    void testEquals_withDifferentType_returnFalse(){
        Person user1 = new Person("Anna", "Kram", "example1@ex.se");
        String notUser = "it is different string";
        assertNotEquals(user1, notUser);
    }

    @Test
    @DisplayName("equals returns true when comparing same object reference")
    void testEquals_withSelf_returnTrue(){
        Person user = new Person("Anna", "Kram", "example1@ex.se");
        assertEquals(user, user);
    }

    @Test
    @DisplayName("hashCode matches for equal Person objects")
    void testHashCode_sameUser_returnTrue(){
        Person user1 = new Person("Anna", "Kram", "example1@ex.se");
        Person user2 = new Person("Anna", "Kram", "example1@ex.se");
        assertEquals(user1, user2);
        assertEquals(user1.hashCode(), user2.hashCode());
    }

    @Test
    @DisplayName("hashCode differs for different Person objects")
    void testHashCode_differentUsers_returnTrue(){
        Person user1 = new Person("Maria", "Borodkina", "example2@ex.se");
        Person user2 = new Person("Anna", "Kram", "example1@ex.se");
        assertNotEquals(user1.hashCode(), user2.hashCode());
    }

    @Test
    @DisplayName("toString returns correct format")
    void testToString_returnTrue(){
        Person user1 = new Person("Maria", "Borodkina", "example2@ex.se");
        String expected = "id:0, name:Maria Borodkina, email:example2@ex.se";
        assertEquals(expected, user1.toString());
    }

    @Test
    @DisplayName("Email should be trimmed and stored in valid format")
    void email_valid_and_trimmed() {
        Person p = new Person("A","B","  user.name+tag@domain.co  ");
        assertEquals("user.name+tag@domain.co", p.getEmail());
    }

    @Test
    @DisplayName("Constructor throws for invalid email formats")
    void email_invalid_formats_throw() {
        assertThrows(IllegalArgumentException.class, () -> new Person("A","B","no-at"));
        assertThrows(IllegalArgumentException.class, () -> new Person("A","B","x@.com"));
        assertThrows(IllegalArgumentException.class, () -> new Person("A","B","x@domain"));
    }

    @Test
    @DisplayName("setCredentials should assign and clear credentials correctly")
    void credentials_set_and_clear() {
        Person p = new Person("M","B","m@b.se");
        AppUser u = new AppUser("login","pass", AppRole.ROLE_APP_USER);
        p.setCredentials(u);
        assertEquals(u, p.getCredentials());
        p.setCredentials(null);
        assertNull(p.getCredentials());
    }
}
