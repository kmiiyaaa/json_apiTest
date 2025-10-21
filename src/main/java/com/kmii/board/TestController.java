package com.kmii.board;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kmii.board.post.Post;
import com.kmii.board.repository.PostRepository;
import com.kmii.board.repository.UserRepository;
import com.kmii.board.user.User;
import com.kmii.board.userTest.UserTest;
import com.kmii.board.userTest.UserTest01;
import com.kmii.board.userTest.UserTest02;
import com.kmii.board.userTest.UserTest03;
import com.kmii.board.userTest.UserTest04;

@RestController
public class TestController {
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	PostRepository postRepository;

	@GetMapping("/usertest")
	public UserTest usertest() {
		UserTest userTest = new UserTest();
		userTest.setUsername("tiger");
		userTest.setPassword("12345");
		return userTest;
	}
	
	
	@GetMapping("/usertest1")  // JsonIgnore 적용 -> json으로 변환될때 적용한건 반환이 되지 않는다.(json에 포함x) -> 비밀번호같은거나 쓰지않는 필드에 사용한다.
	public UserTest01 usertest1() {
		UserTest01 userTest1 = new UserTest01();
		userTest1.setUsername("tiger");
		userTest1.setPassword("12345");
		return userTest1;
	}
	
	@GetMapping("/usertest2")  // JsonIgnoreProperties 적용 
	public UserTest02 usertest2() {
		UserTest02 userTest2 = new UserTest02();
		userTest2.setUsername("tiger");
		userTest2.setPassword("12345");
		return userTest2;
	}
	
	@GetMapping("/usertest3")  // JsonInclude 적용 
	public UserTest03 usertest3() {
		UserTest03 userTest3 = new UserTest03();
		userTest3.setUsername("tiger");
	//	userTest3.setPassword("12345");  -> password는 null값 -> JsonInclude 적용 해서 null값은 반환x
		return userTest3;
	}
	
	
	@GetMapping("/usertest4")  // JsonProperty 적용 
	public UserTest04 usertest4() {
		UserTest04 userTest4 = new UserTest04();
		userTest4.setUsername("tiger");
		userTest4.setPassword("12345");
		return userTest4;
	}
	
	
	// =========== entity 적용 ==============================
	
	
	@GetMapping("/users")  // 모든 유저를 반환하는 요청 처리
	public List<User> getUsers() {
		return userRepository.findAll(); // 모든 유저 불러오기 
	}
	
	//순환참조 에러 발생 : User -> Post -> User -> Post ... 무한루프 호출
	// User -> Post 리스트 직렬화 
		// Post 안의 user 직렬화
			// 무한 반복
	
	
	//순호나 참조 에러 발생 : Post -> User -> Post -> User... 무한루프 호출
	@GetMapping("/posts")  // 모든 게시글을 반환하는 요청 처리
	public List<Post> getPosts() {
		return postRepository.findAll(); //모든 게시글 가져오기
	}
	
}
