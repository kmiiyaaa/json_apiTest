package com.kmii.board.movie;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Movie {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String title;
	
	//1:N관계 -> 영화 1개의 여러개의 댓글
	@OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
	//@JsonIgnore
	//@JsonManagedReference // Movie -> MovieComment로만 반환
	//@JsonBackReference
	private List<MovieComment> movieComments;

}
