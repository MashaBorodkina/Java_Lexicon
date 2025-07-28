package se.lexicon.mb.OOP.TODO;

import java.util.Objects;

public class TodoItemTask {
    private int id;
    private boolean assigned;
    private String todoItem;
    private Person assignee;

    public TodoItemTask(int id, String todoItem, Person assignee) {
        if(todoItem==null|| todoItem.trim().isEmpty()){
            throw new IllegalArgumentException("To do item cannot be null or empty");
        }
        this.id = id;
        this.assigned = assigned;
        this.todoItem = todoItem;
        this.assignee = assignee;
        if(assignee!=null){
            this.assigned=true;
        }else{
            this.assigned=false;
        }
    }
    public int getId(){
        return id;
    }
    public String getTodoItem(){
        return todoItem;
    }

    public boolean isAssigned() {
        return assigned;
    }

    public Person getAssignee(){
        return assignee;
    }

    @Override
    public String toString(){
        StringBuilder summary = new StringBuilder();
        summary.append("id:").append(id)
                .append(", assigned:").append(assigned)
                .append(", ToDoItem ").append(todoItem);
        return summary.toString();
    }

    @Override
    public int hashCode(){
        return Objects.hash(id, assigned, todoItem);
    }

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
                && todoItem.equals(field.todoItem);
  }
}
