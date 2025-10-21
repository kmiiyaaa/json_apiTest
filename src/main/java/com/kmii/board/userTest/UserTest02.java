package com.kmii.board.userTest;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties({"password","email"}) //password, email 필드 2개가 동시에 json으로 반환될 때 포함되지않음 / 한번에 여러개 jsonignore 달 수 있음
public class UserTest02 {
	
	private String username;
	private String password;
	private String email;

}
