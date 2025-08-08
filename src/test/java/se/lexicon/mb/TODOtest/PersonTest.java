package se.lexicon.mb.TODOtest;

import org.junit.jupiter.api.Test;
import se.lexicon.mb.OOP.TODO.AppRole;
import se.lexicon.mb.OOP.TODO.AppUser;
import se.lexicon.mb.OOP.TODO.Person;

import static org.junit.jupiter.api.Assertions.*;

public class PersonTest {
    @Test
    void testConstruct(){
        Person person = new Person("Maria", "Borodkina", "example@ex.se");
        assertEquals("Maria", person.getFirstName());
        assertEquals("Borodkina", person.getLastName());
        assertEquals("example@ex.se", person.getEmail());
        }
    @Test
    void shouldThrowExceptionWhenFirstNameIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Person("", "Borodkina", "example@ex.se");
        });
    }

    @Test
    void shouldThrowExceptionWhenLastNameIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Person ( "Maria", "", "example@ex.se");
        });
    }
    @Test
    void shouldThrowExceptionWhenEmailIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Person( "Maria", "Borodkina", "");
        });
    }
    @Test
    void testEquals_sameData_returnTrue(){
        Person user1 = new Person( "Maria", "Borodkina", "example@ex.se");
        Person user2 = new Person( "Maria", "Borodkina", "example@ex.se");
        assertEquals(user1, user2);
    }

    @Test
    void testEquals_differentName_returnFalse(){
        Person user1 = new Person("Anna", "Kram", "example1@ex.se");
        Person user2 = new Person("Maria", "Borodkina", "example2@ex.se");
        assertNotEquals(user1, user2);
    }

    @Test
    void testEquals_withNull_returnFalse(){
        Person user1 = new Person("Anna", "Kram", "example1@ex.se");
        assertNotEquals(user1, null);
    }

    @Test
    void testEquals_withDifferentType_returnFalse(){
        Person user1 = new Person("Anna", "Kram", "example1@ex.se");
        String notUser = "it is different string";
        assertNotEquals(user1, notUser);
    }

    @Test
    void testEquals_withSelf_returnTrue(){
        Person user = new Person("Anna", "Kram", "example1@ex.se");
        assertEquals(user, user);
    }

    @Test
    void testHashCode_sameUser_returnTrue(){
        Person user1 = new Person("Anna", "Kram", "example1@ex.se");
        Person user2 = new Person("Anna", "Kram", "example1@ex.se");
        assertEquals(user1, user2);
        assertEquals(user1.hashCode(), user2.hashCode());
    }

    @Test
    void testHashCode_differentUsers_returnTrue(){
        Person user1 = new Person("Maria", "Borodkina", "example2@ex.se");
        Person user2 = new Person("Anna", "Kram", "example1@ex.se");
        assertNotEquals(user1.hashCode(), user2.hashCode());
    }

    @Test
    void testToString_returnTrue(){
        Person user1 = new Person("Maria", "Borodkina", "example2@ex.se");
        String expected = "id:0, name:Maria Borodkina, email:example2@ex.se";
        assertEquals(expected, user1.toString());
    }

    @Test
    void email_valid_and_trimmed() {
        Person p = new Person("A","B","  user.name+tag@domain.co  ");
        assertEquals("user.name+tag@domain.co", p.getEmail());
    }

    @Test
    void email_invalid_formats_throw() {
        assertThrows(IllegalArgumentException.class, () -> new Person("A","B","no-at"));
        assertThrows(IllegalArgumentException.class, () -> new Person("A","B","x@.com"));
        assertThrows(IllegalArgumentException.class, () -> new Person("A","B","x@domain"));
    }

    @Test
    void credentials_set_and_clear() {
        Person p = new Person("M","B","m@b.se");
        AppUser u = new AppUser("login","pass", AppRole.ROLE_APP_USER);
        p.setCredentials(u);
        assertEquals(u, p.getCredentials());
        p.setCredentials(null);
        assertNull(p.getCredentials());
    }
}
