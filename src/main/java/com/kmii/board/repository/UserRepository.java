package com.kmii.board.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kmii.board.user.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
