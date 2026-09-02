package com.cfs.movieproject.controller;


import com.cfs.movieproject.entity.Movie;
import com.cfs.movieproject.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movie")
public class StudentController {

    @Autowired
    private MovieService movieService;

    @GetMapping
    public List<Movie> getAllMovies()
    {
        System.out.println("all movies...");
        return movieService.getAllMovies();
    }

    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable Long id)
    {
        return movieService.getMovieById(id);
    }

    @GetMapping("/search")
    public List<Movie> searchMovieByName(@RequestParam String name)
    {
        System.out.println("/search");
        return movieService.searchByName(name);
    }
    @GetMapping("/search/year")
    public List<Movie> searchByYear(@RequestParam Integer year)
    {
        return movieService.searchByYear(year);
    }
    @GetMapping("/search/rating")
    public List<Movie> searchByRating(@RequestParam Double rating){
        return movieService.searchByRating(rating);
    }
    @PostMapping
    public Movie addMovie(@RequestBody Movie movie)
    {
        System.out.println("saving movie...");

        return movieService.addMovie(movie);
    }



}