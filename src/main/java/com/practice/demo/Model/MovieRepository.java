package com.practice.demo.Model;

import com.practice.demo.MovieDTO;
import java.util.List;

public interface MovieRepository {
    List<MovieDTO> getAll();
}
