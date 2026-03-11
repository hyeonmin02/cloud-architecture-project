package com.example.demo.dto.request;

import com.example.demo.entity.Mbti;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MemberRequest(
        @NotBlank(message = "이름을 작성해주세요.")
        String name,
        @NotNull(message = "나이를 작성해주세요.")
        @Min(value = 1,message = "나이는 1살 이상부터 가능합니다.")
        Integer age,
        @NotNull(message = "MBTI를 작성해주세요.")
        Mbti mbti) {
}
