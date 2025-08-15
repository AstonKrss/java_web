package com.aston.mapper;


import com.aston.pojo.log;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
@Mapper
public interface LogMapper {
    @Select("SELECT \n" +
            "    o.id,\n" +
            "    o.operate_emp_id as operateEmpId,\n" +
            "    o.operate_time as operateTime,\n" +
            "    o.class_name as className,\n" +
            "    o.method_name as methodName,\n" +
            "    o.method_params as methodParams,\n" +
            "    o.return_value as returnValue,\n" +
            "    o.cost_time as costTime,\n" +
            "    e.name as operateEmpName\n" +
            "FROM operate_log o \n" +
            "LEFT JOIN tlias.emp e ON o.operate_emp_id = e.id")
    List<log> list();  // 不需要参数，PageHelper 会自动分页
}