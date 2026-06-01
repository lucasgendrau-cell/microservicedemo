package com.mimi.student;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createStudent(
            @RequestBody Student student) {

        service.addStudent(student);
    }
    @GetMapping
    public ResponseEntity<List<Student>>getAllStudents()
    {
        return ResponseEntity.ok(service.findAllStudents());
    }
    @GetMapping("/school/{school-id}")
    public ResponseEntity<List<Student>> getAllStudents(@PathVariable("school-id") Integer schoolId)
    {
        return ResponseEntity.ok(service.findAllStudentsBySchoolId(schoolId));
    }

}
