package com.inspirecamp7.myspringbootproject4.controller.dto;

import com.inspirecamp7.myspringbootproject4.entity.Student;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class StudentDTO {
    //요청(Request)데이터를 저장하는 Static Inner 클래스
    @Data
    @NoArgsConstructor//필수
    @AllArgsConstructor//필수
    @Builder
    public static class Request {
        @NotBlank(message = "Student name is required")
        @Size(max = 100, message = "Student name cannot exceed 100 characters")
        private String name;

        @NotBlank(message = "Student number is required") //@NotBlank는 공백을 제거하고 입략을 확인, @NotEmpty는 공백도 입력으로 본다.
        @Size(max = 20, message = "Student number cannot exceed 20 characters")
        private String studentNumber;
    }

    //응답 데이터를 저장하는 Static Inner 클래스
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long id;
        private String name;
        private String studentNumber;


        // 등록된 Entity => Response DTO 변환
        public static Response fromEntity(Student student) {
            return Response.builder()//StudentDIO.ResponseBuilder가 생긴다. @Builder때문에
                    .id(student.getId())
                    .name(student.getName())
                    .studentNumber(student.getStudentNumber())
                    .build();
        }
    }//Response

}