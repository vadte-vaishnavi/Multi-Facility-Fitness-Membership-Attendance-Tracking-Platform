package com.klu.attendance.repo;

import com.klu.attendance.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

	 List<Attendance> findByMemberIdOrderByCheckInTimeDesc(Long memberId);

	    Optional<Attendance> findByMemberIdAndCheckOutTimeIsNull(Long memberId);

	    List<Attendance> findByCenterIdAndCheckInTimeBetween(Long centerId, LocalDateTime from, LocalDateTime to);

	    long countByCenterIdAndCheckInTimeBetween(Long centerId, LocalDateTime from, LocalDateTime to);
}
