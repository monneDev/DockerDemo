package org.example.dockerdemo.config;

import org.example.dockerdemo.entity.Student;
import org.example.dockerdemo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class InitData implements CommandLineRunner {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public void run(String... args) throws Exception {
        studentRepository.save(new Student("Simon", "Pedersen", 29, 1.89));
        studentRepository.save(new Student("Victor", "Jensen", 29, 2.00));
        studentRepository.save(new Student("Cille", "Husmer", 25, 1.70));
    }
}
