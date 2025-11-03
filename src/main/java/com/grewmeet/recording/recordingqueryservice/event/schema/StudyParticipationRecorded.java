package com.grewmeet.recording.recordingqueryservice.event.schema;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Command Service로부터 받을 스터디 참여 기록 이벤트
 */
public record StudyParticipationRecorded(
    Long id,                    // 참여 기록 ID
    UUID studyGroupId,          // 스터디 그룹 ID
    UUID userId,                // 사용자 ID
    UUID meetingId,             // 미팅 ID
    String studyGroupName,      // 스터디 그룹명
    String meetingName,         // 미팅명
    LocalDateTime completedAt,  // 완료 시간
    LocalDateTime recordedAt    // 기록 생성 시간
) {
}