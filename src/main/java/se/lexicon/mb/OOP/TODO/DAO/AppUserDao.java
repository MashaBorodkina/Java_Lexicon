package se.lexicon.mb.OOP.TODO.DAO;

import se.lexicon.mb.OOP.TODO.AppUser;

/**
 * Defines operations for managing UppUser objects.
 */
public interface AppUserDao extends GenericDAO<AppUser>{
    AppUser findByUsername(String username);
    void remove(String username);
}
