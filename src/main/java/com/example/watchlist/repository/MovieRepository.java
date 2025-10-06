package com.example.watchlist.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.watchlist.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Integer> {

}
