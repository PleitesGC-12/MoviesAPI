package com.practice.demo.persistence;

import com.practice.demo.Model.Movie;
import org.springframework.data.repository.CrudRepository;

public interface MoviePersistence extends CrudRepository<Movie, Long> {

}
