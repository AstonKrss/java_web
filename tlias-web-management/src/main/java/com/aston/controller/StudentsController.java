package com.aston.controller;


import com.aston.pojo.PageResult;
import com.aston.pojo.Result;
import com.aston.pojo.Student;
import com.aston.pojo.queryString;
import com.aston.service.StudentsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentsController {

    @Autowired
    private StudentsService studentsService;
    @GetMapping
    public Result getStudents(queryString querystring ) {
        PageResult<Student> pageResult =studentsService.page(querystring);
        return Result.success(pageResult);
    }
    @DeleteMapping("/{id}")
    public Result deleteStudent(@PathVariable int id) {
        studentsService.delete(id);
        return Result.success();
    }
    @PostMapping
    public Result add(@RequestBody Student student){
        studentsService.add(student);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result select(@PathVariable Integer id){
        Student student =studentsService.select(id);
        return Result.success(student);
    }
    @PutMapping
    public Result update(@RequestBody Student student){
        studentsService.update(student);
        return Result.success();
    }
    @PutMapping("/violation/{id}/{score}")
    public Result violation (@PathVariable Integer id,@PathVariable Integer score){
        studentsService.violation(id,score);
        return Result.success();
    }
}
