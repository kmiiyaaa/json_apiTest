package com.kmii.board.post;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.kmii.board.user.User;

import jakarta.persistence.Entity;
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
public class Post {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String title;
	private String content;
	
	@ManyToOne 
	@JoinColumn(name ="user_id")  // FK(외래키) 이름설정 
	// @JsonIgnore  // contorller의 '/users' 요청시 무한루프 생기지 x -> user와 post연관있을때 무조건 출려되지 않음 '/posts' 호출시 쓴글만 나오고 user정보는 보이지 않음
	@JsonBackReference
	private User user;

}
