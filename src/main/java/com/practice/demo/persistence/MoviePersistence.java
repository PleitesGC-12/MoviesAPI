package com.practice.demo.persistence;

import org.springframework.data.repository.CrudRepository;
// CRUD Movie Entity
public interface MoviePersistence extends CrudRepository<Movie, Long> {
    // It translates automatically the spring syntax to sql in execution time
    Movie findFirstByTitle(String title);
}
