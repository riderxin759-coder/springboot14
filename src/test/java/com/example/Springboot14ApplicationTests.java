package com.example;

import com.example.entity.User;
import com.example.mapper.UserMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class Springboot14ApplicationTests {
@Resource
private UserMapper userMapper;
    @Test
    void contextLoads() {
        System.out.println(userMapper.selectById(1));
    }

    @Test
    void kun(){
        User user = new User();
        user.setId(2);
        user.setUsername("long");
        user.setPassword("99999999");
        System.out.println(userMapper.insert(user));
    }

}
