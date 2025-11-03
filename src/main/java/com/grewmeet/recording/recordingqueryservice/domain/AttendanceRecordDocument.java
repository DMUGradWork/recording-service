package com.grewmeet.recording.recordingqueryservice.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

/**
 * 출석 기록 MongoDB Document
 */
@Getter
@RequiredArgsConstructor
@Document(collection = "attendance_records")
public class AttendanceRecordDocument {

    @Id
    private final String id;                        // MongoDB ObjectId

    @Indexed
    private final String userId;                    // 사용자 ID
    private final LocalDateTime attendanceTime;     // 출석 시간
    private final LocalDateTime createdAt;          // 기록 생성 시간
}
