package com.fintrack.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fintrack.entity.User;

public interface UserRepository extends JpaRepository<User, Long>
{
	User findByEmail(String email);
}
