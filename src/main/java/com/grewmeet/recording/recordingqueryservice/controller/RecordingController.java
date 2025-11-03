package com.grewmeet.recording.recordingqueryservice.controller;

import com.grewmeet.recording.recordingqueryservice.dto.*;
import com.grewmeet.recording.recordingqueryservice.service.RecordingQueryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 기록 조회 Query API
 * JWT 인증을 통해 X-Owner-Id 헤더로 사용자 식별
 */
@RestController
@RequestMapping("/api/recordings")
@Validated
@RequiredArgsConstructor
@Slf4j
public class RecordingController {

    private final RecordingQueryService recordingQueryService;

    /**
     * 출석 기록 조회
     */
    @GetMapping("/attendance")
    public ResponseEntity<List<AttendanceRecordResponse>> getAttendanceRecords(
            @RequestHeader("X-Owner-Id") String userId) {
        log.info("출석 기록 조회 요청: userId={}", userId);
        List<AttendanceRecordResponse> records = recordingQueryService.getAttendanceRecords(userId);
        return ResponseEntity.ok(records);
    }

    /**
     * 데이팅 참여 내역 조회
     */
    @GetMapping("/dating")
    public ResponseEntity<List<DatingParticipationResponse>> getDatingParticipations(
            @RequestHeader("X-Owner-Id") String userId) {
        log.info("데이팅 참여 내역 조회 요청: userId={}", userId);
        List<DatingParticipationResponse> participations = recordingQueryService.getDatingParticipations(userId);
        return ResponseEntity.ok(participations);
    }

    /**
     * 스터디 그룹 모임 참여 내역 조회
     */
    @GetMapping("/study")
    public ResponseEntity<List<StudyParticipationResponse>> getStudyParticipations(
            @RequestHeader("X-Owner-Id") String userId) {
        log.info("스터디 참여 내역 조회 요청: userId={}", userId);
        List<StudyParticipationResponse> participations = recordingQueryService.getStudyParticipations(userId);
        return ResponseEntity.ok(participations);
    }

    /**
     * 전체 기록 조회
     */
    @GetMapping
    public ResponseEntity<AllRecordingsResponse> getAllRecordings(
            @RequestHeader("X-Owner-Id") String userId) {
        log.info("전체 기록 조회 요청: userId={}", userId);
        AllRecordingsResponse allRecordings = recordingQueryService.getAllRecordings(userId);
        return ResponseEntity.ok(allRecordings);
    }

    /**
     * 출석 횟수 조회
     */
    @GetMapping("/attendance/count")
    public ResponseEntity<AttendanceCountResponse> getAttendanceCount(
            @RequestHeader("X-Owner-Id") String userId) {
        log.info("출석 횟수 조회 요청: userId={}", userId);
        AttendanceCountResponse count = recordingQueryService.getAttendanceCount(userId);
        return ResponseEntity.ok(count);
    }
}
