package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Movie;
import com.example.demo.service.MovieService;

@RestController
public class MovieController {

	public MovieService movieServce;
	
	public MovieController (MovieService movieServce) {
		this.movieServce=movieServce;
	}
	
	@PostMapping("/create")
	public ResponseEntity<Movie> creaMovie(@RequestBody Movie movie){
		Movie saved =movieServce.createMovie(movie);
		
		return  ResponseEntity.ok(saved);
	}
	@GetMapping("/all")
	public ResponseEntity<List<Movie>> getAllMovie(){
		return ResponseEntity.ok(movieServce.getAll());
	}
	@GetMapping("/id/{id}")
	public ResponseEntity<Movie> getByMovieId(@PathVariable Long id){
		return ResponseEntity.ok(movieServce.getById(id));
	}
	@PutMapping("/update/{id}")
	public ResponseEntity<Movie> updateMovie(@RequestBody Movie movie,@PathVariable Long id){
		return ResponseEntity.ok(movieServce.updateMovie(movie, id));
	}
	@DeleteMapping("/delete/{id}")
	public void eMovie( @PathVariable Long id){
		movieServce.deleteMoview(id);
	}
}
