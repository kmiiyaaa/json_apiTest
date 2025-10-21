package com.kmii.board.userTest;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserTest04 {
	
	@JsonProperty("user_name")  // 해당 필드의 json으로 변환 시 이름변경
	private String username;
	
	private String password;

}
