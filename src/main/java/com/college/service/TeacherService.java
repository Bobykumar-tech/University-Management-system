package com.college.service;

import com.college.entity.Teacher;
import com.college.repository.TeacherRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherService(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    public List<Teacher> getAllTeachers() { return teacherRepository.findAll(); }

    public Teacher getTeacherById(Long id) {
        return teacherRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id));
    }

    public void saveTeacher(Teacher teacher) { teacherRepository.save(teacher); }
    public void deleteTeacher(Long id) { teacherRepository.deleteById(id); }
    public long countTeachers() { return teacherRepository.count(); }
}
