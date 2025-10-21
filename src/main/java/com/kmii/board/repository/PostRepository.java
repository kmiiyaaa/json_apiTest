package com.kmii.board.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kmii.board.post.Post;

public interface PostRepository extends JpaRepository<Post, Long> {

}
