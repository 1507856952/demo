package com.chenjia.demo; // 声明当前实体类所在包路径

public class Student { // 定义 Student 实体类，用于映射 student 表

    private Long id; // 学生主键 ID 字段
    private String name; // 学生姓名字段
    private Integer age; // 学生年龄字段

    public Long getId() { // 提供 id 的读取方法
        return id; // 返回当前对象的 id 值
    }

    public void setId(Long id) { // 提供 id 的写入方法
        this.id = id; // 将传入的 id 赋值给当前对象
    }

    public String getName() { // 提供 name 的读取方法
        return name; // 返回当前对象的 name 值
    }

    public void setName(String name) { // 提供 name 的写入方法
        this.name = name; // 将传入的 name 赋值给当前对象
    }

    public Integer getAge() { // 提供 age 的读取方法
        return age; // 返回当前对象的 age 值
    }

    public void setAge(Integer age) { // 提供 age 的写入方法
        this.age = age; // 将传入的 age 赋值给当前对象
    }
}
