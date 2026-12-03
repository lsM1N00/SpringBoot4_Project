package com.inspirecamp7.myspringbootproject4.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "students")
@NoArgsConstructor//기본생성자
@AllArgsConstructor//모든엔티티 함께 초기화
@Builder
@Getter
@Setter
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String studentNumber;

    @OneToOne(fetch = FetchType.LAZY,
            mappedBy = "student", cascade = CascadeType.ALL)
    private StudentDetail studentDetail;

}