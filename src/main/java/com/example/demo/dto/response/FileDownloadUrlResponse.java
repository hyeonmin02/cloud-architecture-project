package com.example.demo.dto.response;

public record FileDownloadUrlResponse(
    Long memberId,
    String downloadUrl) {}
