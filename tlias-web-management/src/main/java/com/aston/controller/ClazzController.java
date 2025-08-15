package com.aston.controller;

import com.aston.pojo.Clazz;
import com.aston.pojo.PageResult;
import com.aston.pojo.Result;
import com.aston.pojo.queryString;
import com.aston.service.ClazzService; // 修正：引入Service接口
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clazzs")
public class ClazzController {

    @Autowired
    private ClazzService clazzService; // 修正：注入Service接口


    @GetMapping
    public Result page(queryString querystring) {
        PageResult<Clazz> pageResult = clazzService.page(querystring);
        return Result.success(pageResult);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        clazzService.delete(id);
        return Result.success();
    }

    @PostMapping
    public Result add(@RequestBody Clazz clazz){
        clazzService.add(clazz);
        return Result.success();

    }

    @GetMapping("/{id}")
    public Result select(@PathVariable Integer id){
        Clazz clazz =clazzService.select(id);
        return Result.success(clazz);
    }

    @PutMapping
    public Result update(@RequestBody Clazz clazz){
        clazzService.update(clazz);
        return Result.success();
    }
    @GetMapping("/list")
    public Result findAll(){
        List<Clazz> allList=clazzService.findAll();
        return Result.success(allList);
    }
}