package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class MemberRequest {
    @NotBlank(message = "이름을 작성해주세요.")
    private String name;

    @NotNull(message = "나이를 작성해주세요.")
    private Integer age;

    @NotBlank(message = "MBTI를 작성해주세요.")
    private String mbti;
}
