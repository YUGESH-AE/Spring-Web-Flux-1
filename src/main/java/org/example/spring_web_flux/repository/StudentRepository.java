package org.example.spring_web_flux.repository;

import org.example.spring_web_flux.entity.StudentEntity;
import org.example.spring_web_flux.model.Student;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface StudentRepository extends ReactiveCrudRepository<StudentEntity,Integer> {

    @Query("select sleep(1),s.id,s.name,s.age,s.gender,s.created from student s")
    Flux<Student> findAllStudents();
}
