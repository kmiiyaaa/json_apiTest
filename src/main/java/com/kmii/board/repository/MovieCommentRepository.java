package com.kmii.board.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kmii.board.movie.MovieComment;

public interface MovieCommentRepository extends JpaRepository<MovieComment, Long> {

}
