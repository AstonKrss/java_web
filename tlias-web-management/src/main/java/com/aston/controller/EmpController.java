package com.aston.controller;


import com.aston.pojo.Emp;
import com.aston.pojo.EmpQueryParam;
import com.aston.pojo.PageResult;
import com.aston.pojo.Result;
import com.aston.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {

    @Autowired
    private EmpService empService;
//    @GetMapping
//    public Result page(@RequestParam(defaultValue = "1")  Integer page,
//                       @RequestParam(defaultValue = "10") Integer pageSize,
//                       String name , Integer gender,
//                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin ,
//                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
//        PageResult<Emp> pageResult=empService.page(page,pageSize,name,gender,begin,end);
//        return Result.success(pageResult);
//
//    }
    @GetMapping
    public Result page(EmpQueryParam empQueryParam) {
        PageResult<Emp> pageResult=empService.page(empQueryParam);
        return Result.success(pageResult);

    }
    @PostMapping
    public Result save (@RequestBody Emp emp){
        empService.save(emp);
        return Result.success();
    }
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
        log.info("根据id删除员工"+ids);
        empService.delete(ids);
        return Result.success();

    }

    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("根据id查询员工信息"+id);
        Emp emp=empService.getInfo(id);
        return Result.success(emp);
    }

    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("修改员工",emp);
        empService.update(emp);
        return Result.success();
    }
}
