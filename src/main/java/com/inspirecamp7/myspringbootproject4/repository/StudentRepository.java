package com.inspirecamp7.myspringbootproject4.repository;

import com.inspirecamp7.myspringbootproject4.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//StudentRepository 인터페이스라서 @Repository는 필요없다.
public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query("SELECT s FROM Student s LEFT JOIN FETCH s.studentDetail WHERE s.studentNumber = :studentNumber")
    Optional<Student> findByStudentNumber(@Param("studentNumber") String studentNumber);
    //Optional<Student> findByStudentNumber(String studentNumber);

    //LEFT JOIN FETCH : 상세정보가 없는 학생도 조회되어야 하므로 외부 조인을 사용한다(실제 생성되는 쿼리에는 Fetch가 안붙는다)
    @Query("SELECT s FROM Student s LEFT JOIN FETCH s.studentDetail WHERE s.id = :id")
    Optional<Student> findByIdWithStudentDetail(@Param("id") Long id);

    //전체 목록을 상세정보와 함께 조회한다 ( findAll() 의 N+1 문제를 해결 )
    @Query("SELECT s FROM Student s LEFT JOIN FETCH s.studentDetail")
    List<Student> findAllWithStudentDetail();

    boolean existsByStudentNumber(String studentNumber);
    //List<Student> findByName(String studentName);
}