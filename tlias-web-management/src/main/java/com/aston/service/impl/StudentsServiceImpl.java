package com.aston.service.impl;

import com.aston.mapper.StudentsMapper;
import com.aston.pojo.PageResult;
import com.aston.pojo.Student;
import com.aston.pojo.queryString;
import com.aston.service.StudentsService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentsServiceImpl implements StudentsService {
    @Autowired
    private StudentsMapper studentsmapper;

    @Override
    public PageResult<Student> page(queryString querystring){
        PageHelper.startPage(querystring.getPage(),querystring.getPageSize());
        List<Student> studentsList=studentsmapper.list(querystring);
        Page<Student> p =(Page<Student>) studentsList;
        return new PageResult<>(p.getTotal(),p.getResult());
    }
    @Override
    public void delete(Integer id) {
        studentsmapper.deleteById(id);
    }
    @Override
    public void add(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        studentsmapper.save(student);
    }
    @Override
    public void update(Student student) {
        studentsmapper.update(student);
    }
    @Override
    public Student select(Integer id){
        Student student=studentsmapper.selectById(id);
        return student;
    }
    @Override
    public void violation(Integer id ,Integer score){
        studentsmapper.violation(id,score);
    }
}
