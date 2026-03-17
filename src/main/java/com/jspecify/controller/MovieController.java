package com.jspecify.controller;

import com.jspecify.service.MovieService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService service;



    public MovieController(MovieService service) {
        this.service = service;
    }


    @GetMapping("/{name}")
    public String getMovieDetails(@PathVariable String name) {
        return service.getMovieDetails(name);
    }


    @GetMapping
    public List<String> getAllMovies() {
        return service.getMovieNames();
    }

    @PostMapping("/book")
    public String bookMovie(
            @RequestParam String name,
            @RequestParam(required = false) String promoCode) {

        return service.bookMovie(name, promoCode);
    }
}
