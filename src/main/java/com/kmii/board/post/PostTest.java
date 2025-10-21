package com.kmii.board.post;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.kmii.board.userTest.UserTest05;

public class PostTest {
	
	private String title;
	private String content;
	
	@JsonIgnore // 연동은 되겠지만, 반환될 때 불러지지않음 -> 순환참조 오류 해결방법 -> but, 단방향만 가능
	//쓴 글은 받고, 누가 썼는지는 안받아도 될때 
	private UserTest05 userTest05;

}
