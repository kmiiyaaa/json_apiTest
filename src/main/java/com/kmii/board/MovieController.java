package com.kmii.board;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kmii.board.dto.MovieCommentResponseDto;
import com.kmii.board.movie.MovieComment;
import com.kmii.board.repository.MovieCommentRepository;
import com.kmii.board.repository.UserRepository;

@RestController
public class MovieController {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private MovieCommentRepository mCommentRepository;
	
	
	//순환참조 발생 : movieCommenst -> User -> ... StackOverFlowError 발생
	@GetMapping("/movie_comments") // 영화에 달린 댓글들의 리스트를 반환 요청
	public List<MovieComment> getMovieComments(){
		return mCommentRepository.findAll(); //모든 댓글들이 반환
	}
	
	//DTO를 활용한 순환참조 문제 해결
	@GetMapping("/movie_comments_ok")
	@Transactional(readOnly = true) // Lazy관계 안전하게 조회 -> db로딩 시점에서도 db접근 가능
	public List<MovieCommentResponseDto> getMovieCommentsOk() {
		return mCommentRepository.findAll().stream() 
				// 엔티티의 리스트를 자바 스트립으로 뱐환 -> map으로 변환 가능
				.map(MovieCommentResponseDto::new) // 각 MovieComment 엔티티를 MovieCommentResponseDto로 변환
				.collect(Collectors.toList());
	}

}
