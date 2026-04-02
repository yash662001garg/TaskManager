package com.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.taskmanager.model.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {
}
