package se.lexicon.mb.OOP.TODO;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import at.favre.lib.crypto.bcrypt.BCrypt;

public class AppUser {
    private String username; // Username acts as a unique identifier (login) for AppUser
    //@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)// Prevent password from being included in JSON output, but allow reading it from JSON input
    private String password;
    private AppRole role; // Role of the user (ROLE_APP_USER or ROLE_APP_ADMIN)

    // Constructor with validation through setters
    @JsonCreator
    public AppUser (@JsonProperty("username") String username,
                    @JsonProperty("password") String password,
                    @JsonProperty("role") AppRole role) {
        this.setUsername(username);
        this.setPassword(password);
        this.setRole(role);
    }

    // Getters
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public AppRole getRole() {
        return role;
    }

    // Setter for password with validation
    public void setPassword(String password) {
        if(password==null || password.trim().isEmpty()){
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        //  Hash before storing
        this.password = BCrypt.withDefaults().hashToString(12, password.trim().toCharArray());
    }

    // Check if the provided plain text password matches the stored hash
    public boolean checkPassword(String rawPassword) {
        return BCrypt.verifyer().verify(rawPassword.toCharArray(), this.password).verified;
    }

    // Setter for username with validation
    public void setUsername(String username) {
        if(username==null || username.trim().isEmpty()){
            throw new IllegalArgumentException("Username cannot be null or empty");
        }
        this.username = username.trim();
    }

    // Setter for role with validation
    public void setRole(AppRole role) {
        if(role==null){
            throw new IllegalArgumentException("Role cannot be null");
        }
        this.role = role;
    }

    // Overridden hashCode without including password
    @Override
    public int hashCode() {
        return Objects.hash(username, role);
    }

    // Overridden equals without including password
    @Override
    public boolean equals(Object o) {
        if(this == o) { //to compare common
            return true;
        }
        if(!(o instanceof AppUser)){ //to check is object an AppUser
            return false;
        }
        AppUser field = (AppUser) o; // to turn object into AppUser
        return username.equals(field.username) && role==field.role; //to check by fields
    }

    // Overridden toString without including password
    @Override
    public String toString() {
        StringBuilder st = new StringBuilder();
        st.append("AppUser{username = ").append(username)
                .append(", role = ").append(role).append("}");
        return st.toString();
    }
}
