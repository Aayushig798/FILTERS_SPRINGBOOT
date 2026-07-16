package com.example.demo.Service;

import com.example.demo.Dto.StudentDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public StudentDto postStudent(StudentDto student){
        System.out.println(student.getName());
        System.out.println(student.getEmail());
        return student;
    }
}
