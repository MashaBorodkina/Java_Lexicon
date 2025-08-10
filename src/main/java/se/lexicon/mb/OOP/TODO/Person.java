package se.lexicon.mb.OOP.TODO;

import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Person {
    // Fields
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private AppUser credentials;

    // Constructor without ID (ID is assigned in DAO)
    @JsonCreator
    public Person (@JsonProperty("firstName") String firstName,
                   @JsonProperty("lastName") String lastName,
                   @JsonProperty("email") String email) {
        this.setFirstName(firstName);
        this.setLastName(lastName);
        this.setEmail(email);
    }

    // Getters
    public int getId(){
        return id;
    }
    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public String getEmail(){
        return email;
    }

    public AppUser getCredentials() {
        return credentials;
    }

    // Setter for credentials
    public void setCredentials(AppUser credentials) {
        this.credentials = credentials;
    }

    // Set ID (can only be set once, via DAO)
    public void setId(Integer id) {
        if (this.id != 0) throw new IllegalStateException("ID already set");
        this.id = id;
    }

    // Email validation pattern
    // Email regex explanation:
    // ^ start of string
    // [A-Za-z0-9+_.-]+ local part before "@"
    // @ symbol
    // [A-Za-z0-9.-]+ domain part
    // \\. dot
    // [A-Za-z]{2,} top-level domain with min 2 letters
    // $ end of string
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    // Validate and set email
    public void setEmail(String email) {
        if (email==null || email.trim().isEmpty())
            throw new IllegalArgumentException("Email cannot be null or empty");
        String trimmed = email.trim();
        Matcher matcher = EMAIL_PATTERN.matcher(trimmed);
        boolean isMatching = matcher.matches();
        if(!isMatching) throw new IllegalArgumentException("Invalid email");

        this.email = trimmed;
    }

    // Validate and set first name
    public void setFirstName(String firstName) {
        if(firstName==null || firstName.trim().isEmpty())
            throw new IllegalArgumentException("First name cannot be null or empty");

        this.firstName = firstName.trim();
    }

    // Validate and set last name
    public void setLastName(String lastName) {
        if (lastName==null || lastName.trim().isEmpty())
            throw new IllegalArgumentException("Last name cannot be null or empty");

        this.lastName = lastName.trim();
    }

    // String representation of the object
    @Override
    public String toString(){
        StringBuilder summary = new StringBuilder();
        summary.append("id:").append(id)
                .append(", name:").append(firstName).append(" ").append(lastName)
                .append(", email:").append(email);
        return summary.toString();
    }

    // Hash code for collections
    @Override
    public int hashCode() {
        return Objects.hash(id, firstName, lastName, email);
    }

    // Equality check
    @Override
    public boolean equals(Object o){
        if(this==o){
            return true;
        }
        if (!(o instanceof Person)){
            return false;
        }
        Person field = (Person) o;
        return id==field.id && firstName.equals(field.firstName)
                && lastName.equals(field.lastName)
                && email.equals(field.email);
    }

}
