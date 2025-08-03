package se.lexicon.mb.OOP.TODO.sequencer;

public class TodoItemTaskIdSequencer {
    private static int currentId;

    private TodoItemTaskIdSequencer(){}

    private static class SingletonHelper {
        private static final TodoItemTaskIdSequencer ID_SEQUENCER = new TodoItemTaskIdSequencer();

    }
    public static TodoItemTaskIdSequencer getInstance() {
        return SingletonHelper.ID_SEQUENCER;
    }

    public synchronized int nextId(){
        return ++currentId;
    }

    public static int getCurrentId() {
        return currentId;
    }

    static void setCurrentId(int currentId) {
        TodoItemTaskIdSequencer.currentId = currentId;
    }
}
