package com.example.demo.controller;

import com.example.demo.dto.response.FileDownloadUrlResponse;
import com.example.demo.dto.response.FileUploadResponse;
import com.example.demo.dto.request.MemberRequest;
import com.example.demo.dto.response.MemberResponse;
import com.example.demo.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/members")
public class MemberController {
    private final MemberService memberService;

    @PostMapping
    public ResponseEntity<MemberResponse> saveMember(@Valid @RequestBody MemberRequest memberRequest) {
        log.info("[API-LOG] POST /api/members");
        return ResponseEntity.ok(memberService.saveMember(memberRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberResponse> getMember(@PathVariable Long id) {
        log.info("[API-LOG] GET /api/members/{}", id);
        return ResponseEntity.ok(memberService.getMember(id));
    }

    @PostMapping("/{id}/profile-image")
    public ResponseEntity<FileUploadResponse> uploadProfileImage(
            @PathVariable Long id,
            @RequestParam("image") MultipartFile image) {
        log.info("[API-LOG] POST /api/members/{}/profile-image", id);
        // 그 회원의 키 값은 이미 DB에 저장되어있기 때문에 키값을 안 가져와도됨
        //        String key = s3Service.upload(id, file);
        return ResponseEntity.ok(memberService.uploadProfileImage(id, image));
    }

    @GetMapping("/{id}/profile-image")
    public ResponseEntity<FileDownloadUrlResponse> getDownloadUrl(@PathVariable Long id) {
        log.info("[API-LOG] GET /api/members/{}/profile-image", id);
        return ResponseEntity.ok(memberService.getProfileImageUrl(id));
    }
}
