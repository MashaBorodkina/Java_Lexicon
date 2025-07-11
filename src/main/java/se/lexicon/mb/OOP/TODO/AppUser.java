package se.lexicon.mb.OOP.TODO;

import java.util.Objects;

public class AppUser {
    private String username;
    private String password;
    private AppRole role;

    public AppUser (String username, String password, AppRole role) {
        if(username==null || username.trim().isEmpty()){
            throw new IllegalArgumentException("Username cannot be null or empty");
        }
        if(password==null || password.trim().isEmpty()){
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        if(role==null){
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        this.username = username;
        this.password = password;
        this.role = role;
    }
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public AppRole getRole() {
        return role;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setRole(AppRole role) {
        this.role = role;
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, role);
    }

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

    @Override
    public String toString() {
        StringBuilder st = new StringBuilder();
        st.append("AppUser{username = ").append(username)
                .append(", role = ").append(role);
        return st.toString();
    }
}
