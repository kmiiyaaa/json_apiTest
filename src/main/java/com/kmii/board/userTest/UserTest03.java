package com.kmii.board.userTest;



import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)  // json으로 변환될 때, null값은 반환x
public class UserTest03 {
	
	private String username;
	private String password;

}
