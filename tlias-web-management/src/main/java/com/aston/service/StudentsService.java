package com.aston.service;

import com.aston.pojo.PageResult;
import com.aston.pojo.Student;
import com.aston.pojo.queryString;

public interface StudentsService {
    PageResult<Student> page(queryString querystring);

    void delete(Integer id);

    void add(Student student);

    Student select(Integer id);

    void update(Student student);

    void violation(Integer id, Integer score);
}
