package com.example.demo.controller;

import com.example.demo.dto.MemberRequest;
import com.example.demo.dto.MemberResponse;
import com.example.demo.service.MemberService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/members")
public class MemberController {
    private final MemberService memberService;

    @PostMapping
    public ResponseEntity<MemberResponse> saveMember(@RequestBody MemberRequest memberRequest) {
        log.info("[API-LOG] POST /api/members");
        return ResponseEntity.ok(memberService.saveMember(memberRequest));
    }

    @GetMapping("{id}")
    public ResponseEntity<MemberResponse> getMember(@PathVariable Long id) {
        log.info("[API-LOG] GET /api/members/{}", id);
        return ResponseEntity.ok(memberService.getMember(id));
    }
}
