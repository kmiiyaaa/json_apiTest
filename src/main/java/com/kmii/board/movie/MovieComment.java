package com.kmii.board.movie;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.kmii.board.user.User;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class MovieComment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String content;
	
	//N:1 -> 댓글 여러개: user 1명
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="user_id")
	//@JsonIgnore  // user 필드는 json으로 변환될 때 제외
	//@JsonBackReference  // MovieComments는 User를 호출하지 않음
	//@JsonManagedReference
	private User user;
	
	//여러개 댓글 : 영화 하나
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="movie_id")
	//@JsonIgnore // movie 필드는 json으로 변환될 때 제외
	//@JsonBackReference  // MovieComments -> Movie로 호출하지 않음
	//@JsonManagedReference
	private Movie movie;
	
	

}
