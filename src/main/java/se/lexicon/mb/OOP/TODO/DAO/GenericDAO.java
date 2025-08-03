package se.lexicon.mb.OOP.TODO.DAO;

import java.util.Collection;

public interface GenericDAO<T> {
    T persist(T t);
    Collection<T> findAll();
}
