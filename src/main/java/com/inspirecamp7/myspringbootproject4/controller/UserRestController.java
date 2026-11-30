package com.inspirecamp7.myspringbootproject4.controller;

import com.inspirecamp7.myspringbootproject4.entity.UserEntity;
import com.inspirecamp7.myspringbootproject4.repository.UserRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserRestController {
    private final UserRepository userRepository;

    //Constructor Injection
//    public UserRestController(UserRepository userRepository) {
//        System.out.println("UserRepository 구현클래스명 = " + userRepository.getClass().getName());
//        this.userRepository = userRepository;
//    }
    // User 등록
    @PostMapping
    public UserEntity create(@RequestBody UserEntity user){
//        UserEntity savedUser = userRepository.save(user);
//        return savedUser;
        return userRepository.save(user);
    }

    // User 목록조회
    @GetMapping
    public List<UserEntity> getUsers(){
//        List<UserEntity> userEntityList = userRepository.findAll();
//        return userEntityList;
        return userRepository.findAll();
    }

    //Id(PK)로 User 조회
    @GetMapping("/{id}")
    public UserEntity getUserById(@PathVariable Long id) {
        Optional<UserEntity> optionalUser = userRepository.findById((id));
    }

}