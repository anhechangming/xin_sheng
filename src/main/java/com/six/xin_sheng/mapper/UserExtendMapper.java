package com.six.xin_sheng.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.six.xin_sheng.entity.UserExtend;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserExtendMapper extends BaseMapper<UserExtend> {
    // 按userId查询扩展信息（核心关联查询）
//    UserExtend selectByUserId(Long userId);
    UserExtend selectByUserId(@Param("userId") Long userId);
}