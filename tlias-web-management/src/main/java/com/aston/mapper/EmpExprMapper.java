package com.aston.mapper;


import com.aston.pojo.EmpExpr;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmpExprMapper {


    void insertBtch(List<EmpExpr> exprList);

    void deleteByEmpIds(List<Integer> empIds);
}
