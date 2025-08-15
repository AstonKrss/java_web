package com.aston.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class log {
    private Integer id;
    private Integer operateEmpId;
    private LocalDateTime operateTime;
    private String ClassName;
    private String methodName;
    private Dept methodParams;
    private Result returnValue;
    private Integer costTime;
    private String operateEmpName;

}
