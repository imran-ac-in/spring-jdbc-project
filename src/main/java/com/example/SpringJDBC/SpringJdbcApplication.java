package com.example.SpringJDBC;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringJdbcApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(SpringJdbcApplication.class, args);

        student s = context.getBean(student.class);
        s.setRollno(21);
        s.setMarks(99);
        s.setName("khan");

        StudentService service =
                context.getBean(StudentService.class);

        service.addStudent(s);
    }
}