package com.grewmeet.recording.recordingqueryservice.dto;

import java.util.List;

/**
 * 전체 기록 조회 응답
 */
public record AllRecordingsResponse(
    List<AttendanceRecordResponse> attendanceRecords,
    List<DatingParticipationResponse> datingParticipations,
    List<StudyParticipationResponse> studyParticipations
) {
}
