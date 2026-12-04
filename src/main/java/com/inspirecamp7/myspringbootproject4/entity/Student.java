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

    // N:1 Student와 Department 관계에서 N쪽에 해당하는 Student가 FK를 가진다. (Owner)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

}