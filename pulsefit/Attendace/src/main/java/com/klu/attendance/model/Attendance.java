package com.klu.attendance.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "attendance")
public class Attendance {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private Long memberId;
	    private Long centerId;
	    private LocalDateTime checkInTime;
	    private LocalDateTime checkOutTime;

	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }
	    public Long getMemberId() { return memberId; }
	    public void setMemberId(Long memberId) { this.memberId = memberId; }
	    public Long getCenterId() { return centerId; }
	    public void setCenterId(Long centerId) { this.centerId = centerId; }
	    public LocalDateTime getCheckInTime() { return checkInTime; }
	    public void setCheckInTime(LocalDateTime checkInTime) { this.checkInTime = checkInTime; }
	    public LocalDateTime getCheckOutTime() { return checkOutTime; }
	    public void setCheckOutTime(LocalDateTime checkOutTime) { this.checkOutTime = checkOutTime; }
}
