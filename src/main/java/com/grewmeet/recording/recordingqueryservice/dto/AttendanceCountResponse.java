package com.grewmeet.recording.recordingqueryservice.dto;

/**
 * 출석 횟수 조회 응답
 */
public record AttendanceCountResponse(
    String userId,
    long totalCount
) {
}
