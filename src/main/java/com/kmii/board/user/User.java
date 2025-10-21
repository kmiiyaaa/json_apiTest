package com.kmii.board.user;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.kmii.board.movie.MovieComment;
import com.kmii.board.post.Post;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class User {

	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String username;
	private String password;
	
	
	// 작성자 한명이 여러개의 post작성 가능
	@OneToMany(mappedBy = "user", fetch = FetchType.LAZY ,cascade = CascadeType.ALL)  
	//mappedBy : post와 연관관계 설정시 post들의 주인이 누구인지를 설정
	//cascade = CascadeType.ALL -> User를 서칭하거나 삭제하면 post도 함께 서칭되거나 삭제
	//@JsonIgnore  //'/users' 요청시 그사람이 쓴글이 보이지않음 user정보만 보임, '/posts' 요청시 쓴글과 그사람정보(user)까지 나옴
	//@JsonManagedReference
	private List<Post> posts;
	
	
	//1:N관계 - 유저한명 : 영화댓글 여러개
	@OneToMany(mappedBy = "user", fetch = FetchType.LAZY ,cascade = CascadeType.ALL)
	//@JsonIgnore
	//@JsonManagedReference  // 단방향 : User-> MovieComment 방향으로만 반환하고,
	//@JsonBackReference
	private List<MovieComment> movieComments;
	
}
