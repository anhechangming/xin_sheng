package com.six.xin_sheng.Service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.six.xin_sheng.entity.DTO.UpdatePasswordDTO;
import com.six.xin_sheng.entity.DTO.UpdateUserInfoDTO;
import com.six.xin_sheng.entity.UserExtend;
import com.six.xin_sheng.entity.UserInfo;
import com.six.xin_sheng.entity.VO.UserCenterVO;


public interface UserService extends IService<UserInfo> {
    // 登录：账号密码校验，返回JWT令牌
    String login(String username, String password);
    // 注册：创建用户核心信息+扩展信息（含身份/情绪标签）
    boolean register(UserInfo userInfo, UserExtend userExtend);
    // 根据用户ID查询个人中心完整信息（核心+扩展）
    UserCenterVO getUserCenterInfo(Long userId);

    // 修改隐私设置
    boolean updatePrivacy(Long userId, String privacySet);

    // 更新个人信息（支持部分字段修改）
    boolean updateUserInfo(Long userId, UpdateUserInfoDTO dto);
    // 修改密码（需验证旧密码）
    boolean updatePassword(Long userId, UpdatePasswordDTO dto);
}