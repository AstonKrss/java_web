package com.aston.service;

import com.aston.pojo.Emp;
import com.aston.pojo.EmpQueryParam;
import com.aston.pojo.LoginInfo;
import com.aston.pojo.PageResult;

import java.util.List;

public interface EmpService {
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    void save(Emp emp);

    void delete(List<Integer> ids);

    Emp getInfo(Integer id);

    void update(Emp emp);

    LoginInfo login(Emp emp);
}

