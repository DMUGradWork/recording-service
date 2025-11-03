package com.grewmeet.recording.recordingqueryservice.dto;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * 스터디 참여 내역 조회 응답
 */
public record StudyParticipationResponse(
    String id,
    UUID studyGroupId,
    UUID userId,
    UUID meetingId,
    String studyGroupName,
    String meetingName,
    LocalDateTime completedAt,
    LocalDateTime recordedAt
) {
}
