package com.example.it211_ss4_ls3;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class MovieController {

    private List<Movie> getMovieData() {
        List<Movie> movies = new ArrayList<>();

        movies.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));
        movies.add(new Movie("M002", "Parasite", "Drama", 8.6));
        movies.add(new Movie("M003", "Interstellar", "Sci-Fi", 8.7));
        movies.add(new Movie("M004", "The Dark Knight", "Action", 9.0));

        return movies;
    }

    @GetMapping("/movies/{movieId}")
    public Movie getMovieById(@PathVariable String movieId) {
        List<Movie> movies = getMovieData();

        for (Movie movie : movies) {
            if (movie.getMovieId().equalsIgnoreCase(movieId)) {
                return movie;
            }
        }

        return null;
    }

    @GetMapping("/movies")
    public List<Movie> getMoviesByGenre(@RequestParam(required = false) String genre) {
        List<Movie> movies = getMovieData();

        if (genre == null || genre.isEmpty()) {
            return movies;
        }

        List<Movie> result = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getGenre().equalsIgnoreCase(genre)) {
                result.add(movie);
            }
        }

        return result;
    }
}