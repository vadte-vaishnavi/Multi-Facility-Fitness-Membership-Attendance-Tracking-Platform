package com.klu.attendance;

import com.klu.attendance.model.Attendance;
import com.klu.attendance.service.AttendanceService;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

	private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    @PostMapping("/checkin")
    @ResponseStatus(HttpStatus.CREATED)
    public Attendance checkIn(@RequestParam Long memberId, @RequestParam Long centerId) {
        return service.checkIn(memberId, centerId);
    }

    @PostMapping("/checkout")
    public Attendance checkOut(@RequestParam Long memberId) {
        return service.checkOut(memberId);
    }

    @GetMapping("/member/{memberId}")
    public List<Attendance> getByMember(@PathVariable Long memberId) {
        return service.getByMember(memberId);
    }

    @GetMapping("/center/{centerId}")
    public List<Attendance> getByCenter(@PathVariable Long centerId,
                                        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return service.getByCenterAndDate(centerId, date != null ? date : LocalDate.now());
    }

    @GetMapping("/center/{centerId}/count")
    public Map<String, Object> countByCenter(@PathVariable Long centerId,
                                             @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        LocalDate day = date != null ? date : LocalDate.now();
        return Map.of("centerId", centerId, "date", day.toString(), "visits", service.countByCenterAndDate(centerId, day));
    }
}
