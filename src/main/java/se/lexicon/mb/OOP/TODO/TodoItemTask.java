package se.lexicon.mb.OOP.TODO;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class TodoItemTask {
    private int id; // Unique identifier for each TodoItemTask
    private boolean assigned; // Indicates whether the task has been assigned (true if assignee != null)
    private TodoItem todoItem; // The TodoItem this task refers to (cannot be null)
    private Person assignee; // The person assigned to this task (maybe null)

    // Constructor: requires a TodoItem and optionally an assignee

    @JsonCreator
    public TodoItemTask(@JsonProperty("todoItem") TodoItem todoItem,
                        @JsonProperty("assignee") Person assignee) {
        this.setAssignee(assignee);
        this.setTodoItem(todoItem);
    }

    // Getters
    public int getId(){
        return id;
    }
    public TodoItem getTodoItem(){
        return todoItem;
    }

    public boolean isAssigned() {
        return assigned;
    }

    public Person getAssignee(){
        return assignee;
    }

    // Set id only once
    public void setId(int id) {
        if (this.id != 0) throw new IllegalStateException("ID already set");
        this.id = id;
    }

    // Set todoItem, must not be null
    public void setTodoItem(TodoItem todoItem) {
        this.todoItem = Objects.requireNonNull(todoItem, "TodoItem cannot be null");
    }

    // Manually set assigned status
    // If set to false → clears the assignee
    // If set to true without an assignee → throws exception
    public void setAssigned(boolean assigned) {
        if (!assigned) {
            this.assignee = null;
            this.assigned = false;
        } else {
            if (this.assignee == null)
                throw new IllegalStateException("Cannot set assigned=true without assignee");
            this.assigned = true;
        }
    }

    // Set assignee and update assigned flag automatically
    public void setAssignee(Person assignee) {
        this.assignee = assignee;
        this.assigned = (assignee != null);
    }

    // Return string representation of the task
    @Override
    public String toString(){
        StringBuilder summary = new StringBuilder();
        summary.append("id:").append(id)
                .append(", assigned:").append(assigned)
                .append(", ToDoItem ").append(todoItem)
                .append(", assignee ").append(assignee);

        return summary.toString();
    }

    // Generate hash code for this object
    @Override
    public int hashCode(){
        return Objects.hash(id, assigned, todoItem);
    }

    // Compare objects for equality
    @Override
    public boolean equals(Object o){
        if(o==this){
            return true;
        }
        if(!(o instanceof TodoItemTask)){
            return false;
        }
        TodoItemTask field = (TodoItemTask) o;
        return id==field.id
                && assigned== field.assigned
                && todoItem.equals(field.todoItem)
                && assignee == field.assignee;
  }
}
