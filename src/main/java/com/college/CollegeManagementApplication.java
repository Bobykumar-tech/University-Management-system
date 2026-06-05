package com.college;

import com.college.entity.User;
import com.college.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class CollegeManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(CollegeManagementApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(UserRepository userRepository, BCryptPasswordEncoder encoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRole(User.Role.ADMIN);
                admin.setFullName("System Admin");
                userRepository.save(admin);
                System.out.println("✅ Admin created => username: admin | password: admin123");
            }
            if (userRepository.findByUsername("teacher1").isEmpty()) {
                User teacher = new User();
                teacher.setUsername("teacher1");
                teacher.setPassword(encoder.encode("teacher123"));
                teacher.setRole(User.Role.TEACHER);
                teacher.setFullName("Demo Teacher");
                userRepository.save(teacher);
                System.out.println("✅ Teacher created => username: teacher1 | password: teacher123");
            }
            if (userRepository.findByUsername("student1").isEmpty()) {
                User student = new User();
                student.setUsername("student1");
                student.setPassword(encoder.encode("student123"));
                student.setRole(User.Role.STUDENT);
                student.setFullName("Demo Student");
                userRepository.save(student);
                System.out.println("✅ Student created => username: student1 | password: student123");
            }
        };
    }
}
