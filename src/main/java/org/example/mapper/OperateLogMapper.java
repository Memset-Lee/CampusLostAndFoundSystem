package org.example.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.pojo.OperateLog;

@Mapper
public interface OperateLogMapper {
    void insertLog(OperateLog operateLog);
}
