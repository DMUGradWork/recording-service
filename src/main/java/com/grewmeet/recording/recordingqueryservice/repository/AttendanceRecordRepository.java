package com.grewmeet.recording.recordingqueryservice.repository;

import com.grewmeet.recording.recordingqueryservice.domain.AttendanceRecordDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttendanceRecordRepository extends MongoRepository<AttendanceRecordDocument, String> {

    /**
     * 사용자 ID로 출석 기록 조회
     */
    List<AttendanceRecordDocument> findByUserId(String userId);

    /**
     * 사용자 ID로 출석 기록 개수 조회
     */
    long countByUserId(String userId);
}
