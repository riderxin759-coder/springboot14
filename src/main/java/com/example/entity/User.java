package com.example.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;


@Data
@TableName("kunkun")
public class User {
    int id;
    String username;
    String email;
    String password;
}
