package com.aston.service.impl;

import com.aston.mapper.ClazzMapper;
import com.aston.pojo.Clazz;
import com.aston.pojo.PageResult;
import com.aston.pojo.queryString;
import com.aston.service.ClazzService; // 修正：引用大写的接口
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService { // 修正：类名首字母大写

    @Autowired
    private ClazzMapper clazzMapper;

    @Override
    public PageResult<Clazz> page(queryString querystring) {
        PageHelper.startPage(querystring.getPage(), querystring.getPageSize());
        List<Clazz> classList = clazzMapper.list(querystring);

        //处理状态
        LocalDate now = LocalDate.now();
        classList.forEach(clazz -> {
            if(now.isBefore(clazz.getBeginDate())){
                clazz.setStatus("未开班");
            }
            else if(now.isAfter(clazz.getEndDate())){
                clazz.setStatus("已结课");
            }
            else{
                clazz.setStatus("在读中");
            }
        });

        Page<Clazz> p = (Page<Clazz>) classList;
        return new PageResult<>(p.getTotal(), p.getResult());
    }
    @Override
    public void delete(Integer id){
        clazzMapper.deteleById(id);
        return ;
    }

    @Override
    public void add(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.save(clazz);
    }
    @Override
    public Clazz select(Integer id) {
        Clazz clazz=clazzMapper.selectById(id);
        return clazz;
    }
    @Override
    public void update(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.update(clazz);
    }
    @Override
    public List<Clazz> findAll(){
        return clazzMapper.findAll();
    }
}