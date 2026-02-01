package com.example.wedding_invitation_backend.repository;

import com.example.wedding_invitation_backend.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    // 최신순으로 정렬해서 가져오기
    List<Comment> findAllByOrderByCreatedAtDesc();
}