package com.mimi.school;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FullSChoolResponse {
    private String name;
    private String email;
    List<Student> students;
}
