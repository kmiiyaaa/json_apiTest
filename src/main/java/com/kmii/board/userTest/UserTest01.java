package com.kmii.board.userTest;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserTest01 {
	
	private String username;
	
	@JsonIgnore  
	// 해당 객체의 값이 json으로 반환되어 반환될 때 password는 json에 포함되지 않음 -> password반환되지 않음
	private String password;

}
