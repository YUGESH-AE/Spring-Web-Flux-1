package org.example.spring_web_flux.controller;

import org.example.spring_web_flux.model.Student;
import org.example.spring_web_flux.service.StudentService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }


    @PostMapping(value = "/save")
    public Mono<Student> saveStudent(@RequestBody Student student){

        return service.saveStudent(student);
    }

    @PostMapping(value = "/save-all")
    public Flux<Student> saveAllStudents(@RequestBody List<Student>students){

        return service.saveAllStudents(students);
    }

    @GetMapping(value = "/get-all",produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Student>getAllStudents(){
        return service.getAllStudents().delayElements(Duration.ofSeconds(3)).log();
    }

}
