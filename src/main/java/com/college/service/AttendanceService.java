package com.college.service;

import com.college.entity.Attendance;
import com.college.repository.AttendanceRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public AttendanceService(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    public List<Attendance> getAllAttendance() { return attendanceRepository.findAll(); }
    public List<Attendance> getAttendanceByStudentId(Long id) { return attendanceRepository.findByStudentId(id); }
    public void saveAttendance(Attendance attendance) { attendanceRepository.save(attendance); }
    public void deleteAttendance(Long id) { attendanceRepository.deleteById(id); }
}
