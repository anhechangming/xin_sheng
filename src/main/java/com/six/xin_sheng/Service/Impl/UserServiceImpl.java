package com.six.xin_sheng.Service.Impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.six.xin_sheng.Service.UserService;
import com.six.xin_sheng.entity.DTO.UpdatePasswordDTO;
import com.six.xin_sheng.entity.DTO.UpdateUserInfoDTO;
import com.six.xin_sheng.entity.UserExtend;
import com.six.xin_sheng.entity.UserInfo;
import com.six.xin_sheng.entity.VO.UserCenterVO;
import com.six.xin_sheng.mapper.UserExtendMapper;
import com.six.xin_sheng.mapper.UserInfoMapper;
import com.six.xin_sheng.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl extends ServiceImpl<UserInfoMapper, UserInfo> implements UserService {

    @Autowired
    private UserInfoMapper userInfoMapper;
    @Autowired
    private UserExtendMapper userExtendMapper;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    // 登录逻辑：校验账号密码，生成JWT
    @Override
    public String login(String username, String password) {
        // 1. 查询用户
        UserInfo user = userInfoMapper.selectByUsername(username);
        if (user == null) {
            throw new RuntimeException("账号不存在");
        }
        // 2. 校验密码（BCrypt匹配）
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("密码错误");
        }
        // 3. 生成JWT令牌（携带用户ID）
        return jwtUtil.generateToken(user.getId());
    }

    // 注册逻辑：事务保证核心+扩展表同时创建
    @Override
    @Transactional
    public boolean register(UserInfo userInfo, UserExtend userExtend) {
        // 1. 密码加密
        userInfo.setPassword(passwordEncoder.encode(userInfo.getPassword()));
        // 2. 保存核心信息
        boolean saveUser = save(userInfo);
        // 3. 绑定用户ID，保存扩展信息
        userExtend.setUserId(userInfo.getId());
        boolean saveExtend = userExtendMapper.insert(userExtend) > 0;
        return saveUser && saveExtend;
    }

    // 查询个人中心信息：核心信息+扩展信息整合
    @Override
    public UserCenterVO getUserCenterInfo(Long userId) {
        UserInfo userInfo = getById(userId);
        UserExtend userExtend = userExtendMapper.selectByUserId(userId);
        // 组装VO（隐藏敏感字段，如password）
        UserCenterVO vo = new UserCenterVO();
        vo.setNickname(userInfo.getNickname());
        vo.setAvatar(userInfo.getAvatar());
        vo.setIdentityTag(userInfo.getIdentityTag());
        vo.setSignature(userExtend.getSignature());
        vo.setPrivacySet(userExtend.getPrivacySet());
        vo.setLikeCount(userExtend.getLikeCount());
        vo.setEchoCount(userExtend.getEchoCount());
        vo.setPublishCount(userExtend.getPublishCount());
        vo.setListenTotalTime(userExtend.getListenTotalTime());
        return vo;
    }

    @Override
    public boolean updatePrivacy(Long userId, String privacySet) {
        UserExtend userExtend = userExtendMapper.selectByUserId(userId);
        if (userExtend == null) {
            throw new RuntimeException("用户扩展信息不存在");
        }
        userExtend.setPrivacySet(privacySet);
        return userExtendMapper.updateById(userExtend) > 0;
    }

    @Override
    @Transactional
    public boolean updateUserInfo(Long userId, UpdateUserInfoDTO dto) {
        // 1. 更新用户核心信息（user_info）
        UserInfo userInfo = new UserInfo();
        userInfo.setId(userId);
        // 仅修改非空字段（前端可选择性传递参数）
        if (dto.getNickname() != null) {
            userInfo.setNickname(dto.getNickname());
        }
        if (dto.getAvatar() != null) {
            userInfo.setAvatar(dto.getAvatar());
        }
        if (dto.getIdentityTag() != null) {
            userInfo.setIdentityTag(dto.getIdentityTag());
        }
        if (dto.getEmotionTag() != null) {
            userInfo.setEmotionTag(dto.getEmotionTag());
        }
        boolean updateInfo = userInfoMapper.updateById(userInfo) > 0;

        // 2. 更新用户扩展信息（user_extend）- 个性签名
        if (dto.getSignature() != null) {
            UserExtend userExtend = userExtendMapper.selectByUserId(userId);
            if (userExtend == null) {
                throw new RuntimeException("用户扩展信息不存在");
            }
            userExtend.setSignature(dto.getSignature());
            userExtendMapper.updateById(userExtend);
        }

        return updateInfo;
    }
    @Override
    public boolean updatePassword(Long userId, UpdatePasswordDTO dto) {
        // 1. 校验新密码与确认密码一致
        if (!dto.getNewPassword().equals(dto.getConfirmPassword())) {
            throw new RuntimeException("新密码与确认密码不一致");
        }

        // 2. 查询用户信息（验证用户存在）
        UserInfo userInfo = userInfoMapper.selectById(userId);
        if (userInfo == null || userInfo.getIsDeleted() == 1) {
            throw new RuntimeException("用户不存在或已注销");
        }

        // 3. 验证旧密码正确性（BCrypt匹配明文与加密后密码）
        if (!passwordEncoder.matches(dto.getOldPassword(), userInfo.getPassword())) {
            throw new RuntimeException("旧密码输入错误");
        }

        // 4. 加密新密码并更新
        userInfo.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        return userInfoMapper.updateById(userInfo) > 0;
    }
}