package org.example.spring_web_flux.model;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Student implements Serializable {

    @Serial
    private static final long serialVersionUID= -6417790530961747996L;

    private Integer id;
    private String name;
    private Integer age;
    private String gender;
    private LocalDateTime created;
}
