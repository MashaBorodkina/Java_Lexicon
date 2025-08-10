package se.lexicon.mb.OOP.TODO.sequencer;
/**
 * Generates unique sequential IDs for TodoItem objects.
 * Uses a Singleton pattern to ensure only one sequencer instance exists.
 */
public class TodoItemIdSequencer {
    /**
     * Holds the current ID value.
     */
    private static int currentId;

    /**
     * Private constructor prevents instantiation from outside the class.
     */
    private TodoItemIdSequencer(){}

    /**
     * Helper class for lazy-loaded thread-safe Singleton.
     */
    private static class SingletonHelper{
        private static final TodoItemIdSequencer ID_SEQUENCER = new TodoItemIdSequencer();
    }

    /**
     * Returns the single instance of the ID sequencer.
     *
     * @return the TodoItemIdSequencer instance
     */
    public static TodoItemIdSequencer getInstance(){
        return SingletonHelper.ID_SEQUENCER;
    }

    /**
     * Generates and returns the next unique ID.
     * This method is synchronized to be thread-safe.
     *
     * @return the next unique ID
     */
    public synchronized int nextId(){
        return ++currentId;
    }

    /**
     * Returns the current ID without incrementing it.
     *
     * @return the current ID
     */
    public static int getCurrentId() {
        return currentId;
    }

    /**
     * Sets the current ID value.
     * Can be used for resetting or manual ID control.
     *
     * @param currentId the new current ID
     */
    public static void setCurrentId(int currentId) {
        TodoItemIdSequencer.currentId = currentId;
    }
}
