package com.ty.Movie.service;

import java.util.List;

import com.ty.Movie.entity.Movie;

public interface movie {

    // Get all movies
    List<Movie> getAllMovies();

    // Save movie (Add & Update will use same method)
    Movie saveMovie(Movie movie);

    // Delete movie by id
    void deleteMovie(Long id);
    
    // Get a movie by id
    Movie getMovieById(Long id);
}
