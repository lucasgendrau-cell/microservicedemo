package com.mimi.school;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/v1/schools")
@RequiredArgsConstructor
public class SchoolController {

    private final SchoolService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createSchool(
            @RequestBody School School) {

        service.addSchool(School);
    }
    @GetMapping
    public ResponseEntity<List<School>>getAllSchools(){
        return ResponseEntity.ok(service.findAllSchools());
    }

    @GetMapping("/with-students/{school-id}")
    public ResponseEntity<FullSChoolResponse> findSchoolAndStudents(
            @PathVariable("school-id")Integer schoolId
    ){
        return ResponseEntity.ok(service.findSchoolWithStudents(schoolId));
    }

}
