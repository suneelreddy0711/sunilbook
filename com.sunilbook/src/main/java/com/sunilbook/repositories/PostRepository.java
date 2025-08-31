package com.sunilbook.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sunilbook.entities.Post;

public interface PostRepository extends JpaRepository<Post, Long>  {
	
	
	
}
