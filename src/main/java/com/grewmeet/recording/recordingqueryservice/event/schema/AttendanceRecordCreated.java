package com.grewmeet.recording.recordingqueryservice.event.schema;

import java.time.LocalDateTime;

public record AttendanceRecordCreated(
    Long id,                        // 출석 기록 ID
    String userId,                  // 사용자 ID
    LocalDateTime attendanceTime,   // 출석 시간
    LocalDateTime createdAt         // 기록 생성 시간
) {
}