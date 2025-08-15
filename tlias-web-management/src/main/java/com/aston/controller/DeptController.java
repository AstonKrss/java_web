package com.aston.controller;


import com.aston.anno.Log;
import com.aston.pojo.Dept;
import com.aston.pojo.Result;
import com.aston.service.DeptService;
import com.aston.service.impl.DeptServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {

    //private static final Logger log = LoggerFactory.getLogger(DeptController.class);

    @Autowired
    private DeptService deptService;
    @Autowired
    private DeptServiceImpl deptServiceImpl;

    //@RequestMapping(value = "/depts",method = RequestMethod.GET)
    @Log
    @GetMapping
    public Result list(){
        //System.out.println("查询全部部门数据");
        log.info("查询全部部门数据");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }
//方式二    RequestPararm必须传递参数
//    @DeleteMapping("/depts")
//    public Result delete(@RequestParam(value = "id",required = false) Integer deptId){
//        System.out.println("deptId"+deptId);
//        return Result.success();
//    }
    @Log
    @DeleteMapping
    public Result delete(Integer id){
        deptService.deleteById(id);
        //System.out.println(id);
        log.info("删除部门{}",id);
        return Result.success();
    }
    @Log
    @PostMapping
    public Result add(@RequestBody Dept dept){
        deptService.add(dept);
        //System.out.println(dept);
        log.info("增加部门{}",dept);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        //System.out.println("根据id查询"+id);
        log.info("根据id查询{}",id);
        Dept dept =deptService.getById(id);
        return Result.success(dept);
    }

    @PutMapping
    public Result update(@RequestBody Dept dept){
        //System.out.println("修改部门"+dept);
        log.info("修改部门{}",dept);
        deptService.update(dept);
        return Result.success();
    }
}
