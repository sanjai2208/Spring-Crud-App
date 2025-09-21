package com.example.demo.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@Configuration
public class StudentConfig {
    @Bean
    CommandLineRunner commandLineRunner(
            StudentRepo repo
    ){
        return args -> {
            Student sanjai = new Student(
                    "sanjai",
                    "sanjai@gmail.com",
                    LocalDate.of(2000, Month.AUGUST, 22)
            );
            Student alex = new Student(
                    "alex",
                    "salex@gmail.com",
                    LocalDate.of(2004, Month.AUGUST, 22)

            );
            repo.saveAll(List.of(sanjai, alex));

        };

    }
}
