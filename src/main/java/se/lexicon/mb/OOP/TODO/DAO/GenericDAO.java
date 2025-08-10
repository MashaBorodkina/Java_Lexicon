package se.lexicon.mb.OOP.TODO.DAO;

import java.util.Collection;

/**
 * A generic Data Access Object (DAO) interface
 * that defines basic CRUD operations for any entity type.
 *
 * @param <T> the type of the entity this DAO manages
 */
public interface GenericDAO<T> {
    T persist(T t);
    Collection<T> findAll();
}
