package com.grewmeet.recording.recordingqueryservice.dto;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * 데이팅 참여 내역 조회 응답
 */
public record DatingParticipationResponse(
    String id,
    UUID datingGroupId,
    UUID userId,
    UUID meetingId,
    String eventName,
    LocalDateTime scheduledAt,
    LocalDateTime meetingCreatedAt,
    LocalDateTime recordedAt
) {
}
