package com.practice.demo.persistence;

import org.springframework.data.repository.CrudRepository;
// CRUD Movie Entity
public interface MoviePersistence extends CrudRepository<Movie, Long> {

    Movie findFirstByTitle(String title);
}
