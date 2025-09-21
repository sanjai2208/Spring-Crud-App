package com.example.demo.student;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class StudentsService {
    private StudentRepo studentRepo;

    public StudentsService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    @GetMapping
    public List<Student> getStudents(){
        return studentRepo.findAll();
    }

    public void registerNewStudent(Student student) {
        Optional<Student> studentOptional = studentRepo.findStudentByEmail(student.getEmail());
        if(studentOptional.isPresent()){
            throw new IllegalStateException("email taken already");
        }
        studentRepo.save(student);

        studentRepo.save(student);
    }

    public void deleteStudentById(Long id) {
        boolean exist = studentRepo.existsById(id);
        if(!exist){
            throw new IllegalStateException("student with id " + id + " does not exists");
        }
        studentRepo.deleteById(id);
    }

    @Transactional
    public void updateStudentById(Long id, String name, String email) {
        Student student = studentRepo.findById(id).orElseThrow(() -> new IllegalStateException("Student id is not exists"));

        if(name != null && name.length() > 0 &&
                !Objects.equals(student.getName(), name)){
            student.setName(name);
        }if(email != null && email.length() > 0 &&
                !Objects.equals(student.getEmail(), email)){
            student.setEmail(email);
        }


    }
}
