package se.lexicon.mb.OOP.TODO;

import java.util.Objects;

public class Person {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private AppUser credentials;

    public Person (int id, String firstName, String lastName, String email) {
        if(firstName==null || firstName.trim().isEmpty()){
            throw new IllegalArgumentException("First name cannot be null or empty");
        }
        if (lastName==null || lastName.trim().isEmpty()){
            throw new IllegalArgumentException("Last name cannot be null or empty");
        }
        if (email==null || email.trim().isEmpty()){
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }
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

    public void setCredentials(AppUser credentials) {
        this.credentials = credentials;
    }

    @Override
    public String toString(){
        StringBuilder summary = new StringBuilder();
        summary.append("id:").append(id)
                .append(", name:").append(firstName).append(" ").append(lastName)
                .append(", email:").append(email);
        return summary.toString();
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, firstName, lastName, email);
    }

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
