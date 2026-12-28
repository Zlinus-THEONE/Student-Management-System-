package Repositories;

import java.util.List;

public interface Repository<ID, T> {
    boolean add(T item);
    boolean remove(ID id);
    boolean find(ID id);
    T getById(ID id);
    List<T> getAll();
}