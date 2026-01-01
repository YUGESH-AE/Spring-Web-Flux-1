package org.example.spring_web_flux.service;

import org.example.spring_web_flux.entity.StudentEntity;
import org.example.spring_web_flux.model.Student;
import org.example.spring_web_flux.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
public class StudentService {

    private StudentRepository repository;
    private ObjectMapper objectMapper;

    public StudentService(ObjectMapper objectMapper, StudentRepository repository) {
        this.objectMapper = objectMapper;
        this.repository = repository;
    }

    public Mono<Student> saveStudent(Student student){

        StudentEntity entity=objectMapper.convertValue(student, StudentEntity.class);

       return repository.save(entity)
               .map(e->objectMapper.convertValue(e, Student.class));
    }

    public Flux<Student> saveAllStudents(List<Student> students){

        List<StudentEntity>entityList=objectMapper.convertValue(students, new TypeReference<List<StudentEntity>>() {});

        return repository.saveAll(entityList)
                .map(l->objectMapper.convertValue(l, new TypeReference<Student>() {
                }));
    }

    public Flux<Student>getAllStudents(){

        return repository.findAllStudents()
                .map(v->objectMapper.convertValue(v, new TypeReference<Student>() {}));
    }
}
