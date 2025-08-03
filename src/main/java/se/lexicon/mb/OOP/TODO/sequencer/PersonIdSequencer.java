package se.lexicon.mb.OOP.TODO.sequencer;


public class PersonIdSequencer {

        private static int currentId;

        private PersonIdSequencer() {}

        private static class SingletonHelper {
            private static final PersonIdSequencer ID_SEQUENCER  = new PersonIdSequencer();
        }
        public static PersonIdSequencer getInstance() {
            return SingletonHelper.ID_SEQUENCER;
        }

        public synchronized int nextId(){
            return ++currentId;
        }

    public static int getCurrentId() {
        return currentId;
    }

    static void setCurrentId(int currentId) {
        PersonIdSequencer.currentId = currentId;
    }
}

