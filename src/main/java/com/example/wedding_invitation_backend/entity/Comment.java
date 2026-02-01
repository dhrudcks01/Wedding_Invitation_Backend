package com.example.wedding_invitation_backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;    // 작성자 이름
    private String password; // 삭제용 비밀번호
    private String content;  // 축하 메시지

    private LocalDateTime createdAt = LocalDateTime.now(); // 작성 시간

    // 생성자 편의 메서드
    public Comment(String name, String password, String content) {
        this.name = name;
        this.password = password;
        this.content = content;
    }
}