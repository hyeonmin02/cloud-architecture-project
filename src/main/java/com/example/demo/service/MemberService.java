package com.example.demo.service;

import com.example.demo.dto.request.MemberRequest;
import com.example.demo.dto.response.FileDownloadUrlResponse;
import com.example.demo.dto.response.FileUploadResponse;
import com.example.demo.dto.response.MemberResponse;
import com.example.demo.entity.Member;
import com.example.demo.exception.EmptyImageException;
import com.example.demo.exception.ImageNotFoundException;
import com.example.demo.exception.ImageUploadException;
import com.example.demo.exception.MemberNotFoundException;
import com.example.demo.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest;

import java.io.IOException;
import java.time.Duration;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;
    private final S3Presigner s3Presigner;
    private final S3Client s3Client;
    @Value("${spring.cloud.aws.s3.bucket}")
    private String bucket;

    @Transactional
    public MemberResponse saveMember(MemberRequest request) {
        Member member = new Member(
                request.name(),
                request.age(),
                request.mbti()
        );
                Member savedMember = memberRepository.save(member);

        return new MemberResponse(
                savedMember.getId(),
                savedMember.getName(),
                savedMember.getAge(),
                savedMember.getMbti());
    }

    public MemberResponse getMember(Long id) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException("존재하지 않는 멤버정보입니다."));

        return new MemberResponse(
                member.getId(),
                member.getName(),
                member.getAge(),
                member.getMbti());

    }

    @Transactional
    public FileUploadResponse uploadProfileImage(Long id, MultipartFile image) {

        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException("존재하지 않는 멤버정보입니다."));

        if (image == null || image.isEmpty()) {
            throw new EmptyImageException("이미지파일이 비어있습니다.");
        }

        try {
            String originalFilename = image.getOriginalFilename();
            String extension = "";

            if (originalFilename != null && originalFilename.contains(".")) {
                extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String key = "uploads/" + id + "/" + UUID.randomUUID() + extension;

            PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                    .bucket(bucket)
                    .key(key)
                    .contentType(image.getContentType())
                    .build();

            s3Client.putObject(putObjectRequest, RequestBody.fromBytes(image.getBytes()));

            member.updateProfileImageKey(key);

            return new FileUploadResponse(member.getId(), key);

        } catch (IOException e) {
            throw new ImageUploadException("이미지파일 업로드를 실패했습니다.");
        }
    }

    public FileDownloadUrlResponse getProfileImageUrl(Long id) {

        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new MemberNotFoundException("존재하지 않는 멤버정보입니다."));

        // DB에 저장된 profileimagekey 조회
        String key = member.getProfileImageKey();

        // key값 없으면 예외
        if (key == null || key.isBlank()) {
            throw new ImageNotFoundException("프로필 이미지가 없습니다.");
        }

        GetObjectRequest getObjectRequest = GetObjectRequest.builder()
                .bucket(bucket)
                .key(key)
                .build();

        // 그 key로 7일짜리 presigned URL 생성
        GetObjectPresignRequest presignRequest = GetObjectPresignRequest.builder()
                .signatureDuration(Duration.ofDays(7))
                .getObjectRequest(getObjectRequest)
                .build();

        // String값 변환
        String url = s3Presigner.presignGetObject(presignRequest)
                .url()
                .toString();

        // 응답 반환
        return new FileDownloadUrlResponse(member.getId(), url);

    }
}
