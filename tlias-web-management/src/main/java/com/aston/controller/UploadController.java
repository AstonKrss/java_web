package com.aston.controller;


import com.aston.pojo.Result;
import com.aston.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {

//    @PostMapping("/upload")
//    public Result upload(String name, Integer age, MultipartFile file) throws IOException {
//        log.info("接受参数:{},{},{}", name, age, file);
//        String originalFilename=file.getOriginalFilename();
//
//        //新的文件名字
//        String extension=originalFilename.substring(originalFilename.lastIndexOf("."));
//        String newDileName= UUID.randomUUID().toString()+extension;
//        //保存文件
//        file.transferTo(new File("D:/image/"+newDileName));
//        return Result.success();
//    }
    @Autowired
    private AliyunOSSOperator aliyunossOperator;
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("文件上次："+file.getOriginalFilename());
        String url =aliyunossOperator.upload(file.getBytes(),file.getOriginalFilename());
        return Result.success(url);
    }


}
