package com.inspirecamp7.myspringbootproject4.controller;

import com.inspirecamp7.myspringbootproject4.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserRestController {

    private final UserRepository userRepository;

    //constroter injction으로 하면 좋은점: Mock 객체를 주입할 수 있다. 하지만 필드가 늘어나면 생성자 코드를 계속 수정해줘야한다.
//    //Constructor Injection
//    public UserRestController(UserRepository userRepository){
//        System.out.println("UsertRepositoy 구현클래스명 = " + userRepository.getClass().getName());
//        this.userRepository = userRepository;
//    }


}
