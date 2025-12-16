package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Movie;
import com.example.demo.exception.MovieNotFoundException;
import com.example.demo.repository.MovieRepository;

@Service
public class MovieService {

	private MovieRepository movieRepository;
	
	public MovieService (MovieRepository movieRepository) {
		this.movieRepository=movieRepository;
	}
	
	public Movie createMovie(Movie movie) {
		
		Movie m = movieRepository.save(movie);
		return m;
	}
	
	public List<Movie> getAll(){
		return movieRepository.findAll();
	}
	
	public Movie getById(Long id) {
		return movieRepository.findById(id).orElseThrow(()->new MovieNotFoundException("Movie id not valide"));
	}
	
	public Movie updateMovie(Movie movie, Long id) {
		Movie checked= movieRepository.findById(id).orElseThrow(()->new MovieNotFoundException("Movie id is invalide"));
		
		checked.setName(movie.getName());
		checked.setDirector(movie.getDirector());
		checked.setActors(movie.getActors());
		
		return movieRepository.save(checked);
	}
	
	public void deleteMoview(Long id) {
		Movie checked= movieRepository.findById(id).orElseThrow(()->new MovieNotFoundException("Movie id is invalide"));
		movieRepository.deleteById(id);
	}
}
