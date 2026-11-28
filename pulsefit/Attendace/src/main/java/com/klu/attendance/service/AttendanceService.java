package com.klu.attendance.service;

import com.klu.attendance.model.Attendance;
import com.klu.attendance.repo.AttendanceRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AttendanceService {

	private final AttendanceRepository repo;

    public AttendanceService(AttendanceRepository repo) {
        this.repo = repo;
    }

    public Attendance checkIn(Long memberId, Long centerId) {
        if (repo.findByMemberIdAndCheckOutTimeIsNull(memberId).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Member is already checked in");
        }
        Attendance record = new Attendance();
        record.setMemberId(memberId);
        record.setCenterId(centerId);
        record.setCheckInTime(LocalDateTime.now());
        return repo.save(record);
    }

    public Attendance checkOut(Long memberId) {
        Attendance record = repo.findByMemberIdAndCheckOutTimeIsNull(memberId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No open check-in for member: " + memberId));
        record.setCheckOutTime(LocalDateTime.now());
        return repo.save(record);
    }

    public List<Attendance> getByMember(Long memberId) {
        return repo.findByMemberIdOrderByCheckInTimeDesc(memberId);
    }

    public List<Attendance> getByCenterAndDate(Long centerId, LocalDate date) {
        return repo.findByCenterIdAndCheckInTimeBetween(centerId, date.atStartOfDay(), date.plusDays(1).atStartOfDay());
    }

    public long countByCenterAndDate(Long centerId, LocalDate date) {
        return repo.countByCenterIdAndCheckInTimeBetween(centerId, date.atStartOfDay(), date.plusDays(1).atStartOfDay());
    }
}
