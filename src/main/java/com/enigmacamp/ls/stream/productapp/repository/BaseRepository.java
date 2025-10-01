package com.enigmacamp.ls.stream.productapp.repository;

import java.util.List;

public interface BaseRepository<T> {
    void create(T t);
    List<T> list();
    T findByID(String id);
    void  update(T t);
    void delete(String id);
}
