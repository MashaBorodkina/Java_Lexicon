package se.lexicon.mb.OOP.TODO.sequencer;

public class TodoItemIdSequencer {
    private static int currentId;

    private TodoItemIdSequencer(){}

    private static class SingletonHelper{
        private static final TodoItemIdSequencer ID_SEQUENCER = new TodoItemIdSequencer();
    }

    public static TodoItemIdSequencer getInstance(){
        return SingletonHelper.ID_SEQUENCER;
    }

    public synchronized int nextId(){
        return ++currentId;
    }

    public static int getCurrentId() {
        return currentId;
    }

    static void setCurrentId(int currentId) {
        TodoItemIdSequencer.currentId = currentId;
    }
}
