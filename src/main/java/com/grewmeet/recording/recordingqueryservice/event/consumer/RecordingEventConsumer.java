package com.grewmeet.recording.recordingqueryservice.event.consumer;

import com.grewmeet.recording.recordingqueryservice.domain.AttendanceRecordDocument;
import com.grewmeet.recording.recordingqueryservice.domain.DatingParticipationDocument;
import com.grewmeet.recording.recordingqueryservice.domain.StudyParticipationDocument;
import com.grewmeet.recording.recordingqueryservice.event.schema.AttendanceRecordCreated;
import com.grewmeet.recording.recordingqueryservice.event.schema.DatingParticipationRecorded;
import com.grewmeet.recording.recordingqueryservice.event.schema.StudyParticipationRecorded;
import com.grewmeet.recording.recordingqueryservice.repository.AttendanceRecordRepository;
import com.grewmeet.recording.recordingqueryservice.repository.DatingParticipationRepository;
import com.grewmeet.recording.recordingqueryservice.repository.StudyParticipationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Recording 이벤트 Kafka Consumer
 * Command Service로부터 이벤트를 수신하여 Query DB(MongoDB)에 저장
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class RecordingEventConsumer {

    private final AttendanceRecordRepository attendanceRecordRepository;
    private final DatingParticipationRepository datingParticipationRepository;
    private final StudyParticipationRepository studyParticipationRepository;

    /**
     * 출석 기록 생성 이벤트 처리
     */
    @KafkaListener(topics = "grewmeet.recording.attendance", groupId = "recording-query-service")
    public void handleAttendanceCreated(AttendanceRecordCreated event) {
        log.info("출석 기록 이벤트 수신: userId={}, id={}", event.userId(), event.id());

        try {
            AttendanceRecordDocument document = new AttendanceRecordDocument(
                    event.id().toString(),
                    event.userId(),
                    event.attendanceTime(),
                    event.createdAt()
            );

            attendanceRecordRepository.save(document);
            log.info("출석 기록 저장 완료: id={}, userId={}", document.getId(), document.getUserId());

        } catch (Exception e) {
            log.error("출석 기록 이벤트 처리 실패: userId={}", event.userId(), e);
        }
    }

    /**
     * 데이팅 참여 기록 이벤트 처리
     */
    @KafkaListener(topics = "grewmeet.recording.dating-participation", groupId = "recording-query-service")
    public void handleDatingParticipation(DatingParticipationRecorded event) {
        log.info("데이팅 참여 이벤트 수신: userId={}, id={}", event.userId(), event.id());

        try {
            DatingParticipationDocument document = new DatingParticipationDocument(
                    event.id().toString(),
                    event.datingGroupId(),
                    event.userId(),
                    event.meetingId(),
                    event.eventName(),
                    event.scheduledAt(),
                    event.meetingCreatedAt(),
                    event.recordedAt()
            );

            datingParticipationRepository.save(document);
            log.info("데이팅 참여 기록 저장 완료: id={}, userId={}", document.getId(), document.getUserId());

        } catch (Exception e) {
            log.error("데이팅 참여 이벤트 처리 실패: userId={}", event.userId(), e);
        }
    }

    /**
     * 스터디 참여 기록 이벤트 처리
     */
    @KafkaListener(topics = "grewmeet.recording.study-participation", groupId = "recording-query-service")
    public void handleStudyParticipation(StudyParticipationRecorded event) {
        log.info("스터디 참여 이벤트 수신: userId={}, id={}", event.userId(), event.id());

        try {
            StudyParticipationDocument document = new StudyParticipationDocument(
                    event.id().toString(),
                    event.studyGroupId(),
                    event.userId(),
                    event.meetingId(),
                    event.studyGroupName(),
                    event.meetingName(),
                    event.completedAt(),
                    event.recordedAt()
            );

            studyParticipationRepository.save(document);
            log.info("스터디 참여 기록 저장 완료: id={}, userId={}", document.getId(), document.getUserId());

        } catch (Exception e) {
            log.error("스터디 참여 이벤트 처리 실패: userId={}", event.userId(), e);
        }
    }
}
