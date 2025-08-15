package com.aston.service.impl;

import com.aston.mapper.LogMapper;
import com.aston.pojo.PageResult;
import com.aston.pojo.log;
import com.aston.pojo.queryString;
import com.aston.service.LogService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Slf4j
@Service
@Transactional  // 添加事务注解
public class LogServiceImpl implements LogService {
    @Autowired
    private LogMapper logMapper;

    @Override
    public PageResult<log> page(queryString queryString) {
        // 设置分页参数（自动拦截下一个 SQL）
        PageHelper.startPage(queryString.getPage(), queryString.getPageSize());

        // 执行查询（无需参数）
        List<log> logList = logMapper.list();
        log.info("到service");

        // 转换成分页结果
        Page<log> p = (Page<log>) logList;
        return new PageResult<>(p.getTotal(), p.getResult());
    }
}
