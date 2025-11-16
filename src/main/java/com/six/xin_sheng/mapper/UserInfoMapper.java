package com.six.xin_sheng.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import com.six.xin_sheng.entity.UserInfo;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Mapper
public interface UserInfoMapper extends BaseMapper<UserInfo> {
    // 继承BaseMapper，已包含CRUD基础方法（selectById、insert、updateById等）
    // 如需自定义查询（如按username查用户），可添加方法：
    UserInfo selectByUsername(String username);
}