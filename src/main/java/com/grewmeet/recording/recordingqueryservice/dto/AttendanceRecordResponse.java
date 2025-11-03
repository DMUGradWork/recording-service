package com.grewmeet.recording.recordingqueryservice.dto;

import java.time.LocalDateTime;

/**
 * 출석 기록 조회 응답
 */
public record AttendanceRecordResponse(
    String id,
    String userId,
    LocalDateTime attendanceTime,
    LocalDateTime createdAt
) {
}
