package com.college.repository;
import com.college.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByBranch(String branch);
    List<Student> findBySemester(int semester);
    List<Student> findByNameContainingIgnoreCase(String name);
}
