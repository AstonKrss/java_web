package com.aston.service;

import com.aston.pojo.Clazz;
import com.aston.pojo.PageResult;
import com.aston.pojo.queryString;

import java.util.List;

public interface ClazzService {

    PageResult<Clazz> page(queryString querystring);

    void delete(Integer id);

    void add(Clazz clazz);

    Clazz select(Integer id);

    void update(Clazz clazz);

    List<Clazz> findAll();
}
