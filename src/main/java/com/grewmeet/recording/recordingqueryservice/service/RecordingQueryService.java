package com.grewmeet.recording.recordingqueryservice.service;

import com.grewmeet.recording.recordingqueryservice.domain.AttendanceRecordDocument;
import com.grewmeet.recording.recordingqueryservice.domain.DatingParticipationDocument;
import com.grewmeet.recording.recordingqueryservice.domain.StudyParticipationDocument;
import com.grewmeet.recording.recordingqueryservice.dto.*;
import com.grewmeet.recording.recordingqueryservice.repository.AttendanceRecordRepository;
import com.grewmeet.recording.recordingqueryservice.repository.DatingParticipationRepository;
import com.grewmeet.recording.recordingqueryservice.repository.StudyParticipationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class RecordingQueryService {

    private final AttendanceRecordRepository attendanceRecordRepository;
    private final DatingParticipationRepository datingParticipationRepository;
    private final StudyParticipationRepository studyParticipationRepository;

    /**
     * 출석 기록 조회
     */
    public List<AttendanceRecordResponse> getAttendanceRecords(String userId) {
        log.debug("출석 기록 조회: userId={}", userId);

        List<AttendanceRecordDocument> documents = attendanceRecordRepository.findByUserId(userId);

        return documents.stream()
                .map(doc -> new AttendanceRecordResponse(
                        doc.getId(),
                        doc.getUserId(),
                        doc.getAttendanceTime(),
                        doc.getCreatedAt()
                ))
                .collect(Collectors.toList());
    }

    /**
     * 데이팅 참여 내역 조회
     */
    public List<DatingParticipationResponse> getDatingParticipations(String userId) {
        log.debug("데이팅 참여 내역 조회: userId={}", userId);

        List<DatingParticipationDocument> documents = datingParticipationRepository.findByUserId(UUID.fromString(userId));

        return documents.stream()
                .map(doc -> new DatingParticipationResponse(
                        doc.getId(),
                        doc.getDatingGroupId(),
                        doc.getUserId(),
                        doc.getMeetingId(),
                        doc.getEventName(),
                        doc.getScheduledAt(),
                        doc.getMeetingCreatedAt(),
                        doc.getRecordedAt()
                ))
                .collect(Collectors.toList());
    }

    /**
     * 스터디 참여 내역 조회
     */
    public List<StudyParticipationResponse> getStudyParticipations(String userId) {
        log.debug("스터디 참여 내역 조회: userId={}", userId);

        List<StudyParticipationDocument> documents = studyParticipationRepository.findByUserId(UUID.fromString(userId));

        return documents.stream()
                .map(doc -> new StudyParticipationResponse(
                        doc.getId(),
                        doc.getStudyGroupId(),
                        doc.getUserId(),
                        doc.getMeetingId(),
                        doc.getStudyGroupName(),
                        doc.getMeetingName(),
                        doc.getCompletedAt(),
                        doc.getRecordedAt()
                ))
                .collect(Collectors.toList());
    }

    /**
     * 전체 기록 조회
     */
    public AllRecordingsResponse getAllRecordings(String userId) {
        log.debug("전체 기록 조회: userId={}", userId);

        List<AttendanceRecordResponse> attendanceRecords = getAttendanceRecords(userId);
        List<DatingParticipationResponse> datingParticipations = getDatingParticipations(userId);
        List<StudyParticipationResponse> studyParticipations = getStudyParticipations(userId);

        return new AllRecordingsResponse(attendanceRecords, datingParticipations, studyParticipations);
    }

    /**
     * 출석 횟수 조회
     */
    public AttendanceCountResponse getAttendanceCount(String userId) {
        log.debug("출석 횟수 조회: userId={}", userId);

        long count = attendanceRecordRepository.countByUserId(userId);
        return new AttendanceCountResponse(userId, count);
    }
}
