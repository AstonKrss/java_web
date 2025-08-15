package com.aston.mapper;

import com.aston.pojo.Clazz;
import com.aston.pojo.queryString;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ClazzMapper {
    public List<Clazz> list(queryString querystring);

    void deteleById(Integer id);

    void save(Clazz clazz);

    Clazz selectById(Integer id);

    void update(Clazz clazz);

    List<Clazz> findAll();
}
