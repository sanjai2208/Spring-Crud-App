package com.example.demo.student;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@RestController
@RequestMapping("/api/v1/student")
public class StudentsController {
    private final StudentsService studentsService;

    public StudentsController(StudentsService studentsService) {
        this.studentsService = studentsService;
    }

    @GetMapping
    public List<Student> getStudents(){
        return studentsService.getStudents();
    }
    @PostMapping
    public void registerNewStudent(@RequestBody Student student){
        studentsService.registerNewStudent(student);
    }

    @DeleteMapping("{studentId}")
    public void deleteStudent(@PathVariable("studentId") Long id){
        studentsService.deleteStudentById(id);
    }
    @PutMapping("{studentId}")
    public void updateStudent(
            @PathVariable("studentId") Long id,
            @RequestParam String name,
            @RequestParam String email
    ){
        studentsService.updateStudentById(id, name, email);
    }
}
