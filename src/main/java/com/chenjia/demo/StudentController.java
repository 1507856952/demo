package com.chenjia.demo; // 声明控制器所在包路径

import org.springframework.web.bind.annotation.GetMapping; // 导入 GET 请求映射注解
import org.springframework.web.bind.annotation.RestController; // 导入 RestController 注解

import java.util.List; // 导入 List 集合类型

@RestController // 标记该类为 REST 控制器，用于返回 JSON 数据
public class StudentController { // 定义学生相关接口控制器

    private final StudentMapper studentMapper; // 注入学生 Mapper 用于访问数据库

    public StudentController(StudentMapper studentMapper) { // 通过构造器注入 StudentMapper
        this.studentMapper = studentMapper; // 将注入的 Mapper 赋值给成员变量
    }

    @GetMapping("/students") // 定义 GET 请求路径为 /students
    public List<Student> getStudents() { // 提供查询学生列表的接口方法
        return studentMapper.findAllStudents(); // 调用 Mapper 查询并返回全部学生数据
    }
}
