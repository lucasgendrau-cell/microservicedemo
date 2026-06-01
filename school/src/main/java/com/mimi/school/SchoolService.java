package com.mimi.school;

import com.mimi.school.client.StudentClient;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
@AllArgsConstructor
@Service
public class SchoolService {
    private final SchoolRepository repository;
    private final StudentClient client;


    public void addSchool(@RequestBody School school) {
        repository.save(school);

    }
    public List<School> findAllSchools(){
        return repository.findAll();
    }

    public FullSChoolResponse findSchoolWithStudents(Integer schoolId) {
        var school = repository.findById(schoolId).orElse(
            School.builder()
                    .name("NOT_FOUND")
                    .email("NOT FOUND")
                    .build()
        );

        var students = client.findAllStudentsBySchoolId(schoolId);

        return FullSChoolResponse.builder()
                .name(school.getName())
                .email(school.getEmail())
                .students(students)
                .build();
    }
}
