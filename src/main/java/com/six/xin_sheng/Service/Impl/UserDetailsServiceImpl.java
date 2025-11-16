package com.six.xin_sheng.Service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.six.xin_sheng.entity.UserInfo;
import com.six.xin_sheng.mapper.UserInfoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;


@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UserInfoMapper userInfoMapper;

    @Override
    public UserDetails loadUserByUsername(String userId) throws UsernameNotFoundException {
        // 根据用户 ID 查询用户信息
        UserInfo userInfo = userInfoMapper.selectOne(new QueryWrapper<UserInfo>()
                .eq("id", Long.parseLong(userId))
                .eq("is_deleted", 0));
        if (userInfo == null) {
            throw new UsernameNotFoundException("用户不存在");
        }
        // 构建 UserDetails（指定 authorities 避免方法调用歧义）
        return User.withUsername(userInfo.getUsername())
                .password(userInfo.getPassword())
                .authorities(Collections.emptyList()) // 明确传入空权限列表以消除歧义
                .build();
    }
}