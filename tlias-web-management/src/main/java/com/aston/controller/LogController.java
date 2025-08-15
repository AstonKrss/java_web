package com.aston.controller;


import com.aston.pojo.PageResult;
import com.aston.pojo.Result;
import com.aston.pojo.queryString;
import com.aston.service.LogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class LogController {
    @Autowired
    private LogService logService;

    @GetMapping("/log/page")
    public Result page(queryString querystring){
        log.info("到达controller");
        PageResult pageResult = logService.page(querystring);
        return Result.success(pageResult);

    }
}
