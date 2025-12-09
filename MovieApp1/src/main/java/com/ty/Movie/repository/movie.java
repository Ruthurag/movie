package com.ty.Movie.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ty.Movie.entity.Movie;

public interface movie extends JpaRepository<Movie, Long> {
}
