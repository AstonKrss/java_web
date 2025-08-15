package com.aston.mapper;


import com.aston.pojo.Student;
import com.aston.pojo.queryString;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StudentsMapper {
    public List<Student> list(queryString querystring);

    void deleteById(Integer id);

    void save(Student student);

    void update(Student student);

    Student selectById(Integer id);

    void violation(Integer id, Integer score);
}
