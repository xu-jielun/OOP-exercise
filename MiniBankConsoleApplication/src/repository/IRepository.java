package repository;

import java.util.List;

public interface IRepository<T> {
    void add(T item);
    T findById(String id);
    List<T> findAll();
    boolean remove(String id);
}
