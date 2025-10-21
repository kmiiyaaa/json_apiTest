package com.kmii.board.userTest;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.kmii.board.post.PostTest;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserTest05 {
	
	private String username;
	private String password;
	
	//@JsonIgnore  // 누가쓴글인지는 확인하고, 그사람이 쓴글리스트는 필요없을때 붙여준다.
	private List<PostTest> postTest;

}
