package com.example.demo.dto.response;

import com.example.demo.entity.Mbti;

public record MemberResponse(
        Long id,
        String name,
        int age,
        Mbti mbti) {}
