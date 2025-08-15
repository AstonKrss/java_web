package com.aston.service;

import com.aston.pojo.PageResult;
import com.aston.pojo.Result;
import com.aston.pojo.log;
import com.aston.pojo.queryString;

public interface LogService {
    PageResult<log> page(queryString queryString);
}
