package com.chenjia.demo; // 声明 Mapper 接口所在包路径

import org.apache.ibatis.annotations.Mapper; // 导入 MyBatis 的 Mapper 注解
import org.apache.ibatis.annotations.Select; // 导入 MyBatis 的 Select 注解

import java.util.List; // 导入 List 集合类型

@Mapper // 标记该接口为 MyBatis Mapper，交给 Spring 容器管理
public interface StudentMapper { // 定义学生数据访问接口

    @Select("SELECT id, name, age FROM student") // 编写查询所有学生的 SQL 语句
    List<Student> findAllStudents(); // 声明查询所有学生的方法并返回学生列表
}
