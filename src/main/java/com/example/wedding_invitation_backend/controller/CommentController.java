package com.example.wedding_invitation_backend.controller;

import com.example.wedding_invitation_backend.entity.Comment;
import com.example.wedding_invitation_backend.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentRepository commentRepository;

    // 1. 방명록 목록 조회
    @GetMapping
    public List<Comment> getComments() {
        return commentRepository.findAllByOrderByCreatedAtDesc();
    }

    // 2. 방명록 작성
    @PostMapping
    public Comment createComment(@RequestBody Map<String, String> request) {
        return commentRepository.save(new Comment(
                request.get("name"),
                request.get("password"),
                request.get("content")
        ));
    }

    // 3. 방명록 삭제 (비밀번호 확인 포함)
    @DeleteMapping("/{id}")
    public boolean deleteComment(@PathVariable Long id, @RequestParam String password) {
        Comment comment = commentRepository.findById(id).orElse(null);
        if (comment != null && comment.getPassword().equals(password)) {
            commentRepository.delete(comment);
            return true;
        }
        return false;
    }
}