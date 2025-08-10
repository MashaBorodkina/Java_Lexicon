package se.lexicon.mb.OOP.TODO;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class TodoItem {
    private int id; // Unique identifier create by TodoItemSequencer
    String title;
    String description;
    LocalDate deadline;
    boolean done; // Completion status
    Person creator; // Person who created the task

    // Constructor to create a new TodoItem
    @JsonCreator
    public TodoItem(@JsonProperty("title") String title,
                    @JsonProperty("description") String description,
                    @JsonProperty("deadline") LocalDate deadline,
                    @JsonProperty("creator") Person creator) {
        this.setTitle(title);
        this.setDescription(description);
        this.done = false;
        this.setDeadline(deadline);
        this.creator = Objects.requireNonNull(creator, "Creator cannot be null");
    }

    // Set unique ID (can only be set once)
    public void setId(int id) {
        if (this.id != 0) throw new IllegalStateException("ID already set");
        this.id = id;
    }

    // Validate and set title
    public void setTitle(String title) {
        if(title == null || title.trim().isEmpty())
            throw new IllegalArgumentException("Title cannot be null or empty");
        this.title = title.trim();
    }

    // Set description (empty if null)
    public void setDescription(String description){
        this.description = (description == null) ? "" : description.trim();
    }

    // Validate and set deadline
    public void setDeadline(LocalDate deadline) {
        Objects.requireNonNull(deadline, "Deadline cannot be null");
        if (deadline.isBefore(LocalDate.now())) {
            System.out.println("Attention! You have missed the deadline!");
        }
        this.deadline = deadline;
    }

    // Mark task as done or not done
    public void setDone(boolean done) {
        this.done = done;
    }

    // Getters
    public int getId () {
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getDescription(){
        return description;
    }
    public LocalDate getDeadline(){
        return deadline;
    }

    public boolean isDone() {
        return done;
    }

    public Person getCreator(){
        return creator;
    }

    // String representation of the object
   @Override
    public String toString() {
        return "TodoItem{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", deadline=" + deadline +
                ", done=" + done +
                ", creator=" + creator.getFirstName() + " " + creator.getLastName() +
                '}';
    }

    // Check if the task is overdue
    @JsonIgnore
    public boolean isOverdue() {
        return LocalDate.now().isAfter(deadline);
    }

    // Hash code based on selected fields
    @Override
    public int hashCode(){
        return Objects.hash(id, title, description, deadline, done);
    }

    // Equality check
   @Override
    public boolean equals(Object o) {
        if(o==this){
            return true;
        } if(!(o instanceof TodoItem)){
            return false;
       }
        TodoItem field = (TodoItem) o;
        return id==field.id
                && title.equals(field.title)
                && description.equals(field.description)
                && deadline.equals(field.deadline)
                && done==field.done;
   }
}
