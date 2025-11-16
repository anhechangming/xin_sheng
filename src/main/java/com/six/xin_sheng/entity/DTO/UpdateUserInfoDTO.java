package com.six.xin_sheng.entity.DTO;

import jakarta.validation.constraints.Size;
import lombok.Data;
// 用户修改信息DTO
@Data
public class UpdateUserInfoDTO {
    @Size(max = 50, message = "昵称长度不能超过50字")
    private String nickname; // 昵称（可选，不填则不修改）
    private String avatar; // 头像URL（可选）
    @Size(max = 200, message = "个性签名长度不能超过200字")
    private String signature; // 个性签名（可选）
    private String identityTag; // 身份标签（可选，如学生/职场人）
    private String emotionTag; // 情绪标签（可选，如开心/焦虑）

    public UpdateUserInfoDTO() {
    }

    public UpdateUserInfoDTO(String nickname, String avatar, String signature, String identityTag, String emotionTag) {
        this.nickname = nickname;
        this.avatar = avatar;
        this.signature = signature;
        this.identityTag = identityTag;
        this.emotionTag = emotionTag;
    }

    public @Size(max = 50, message = "昵称长度不能超过50字") String getNickname() {
        return nickname;
    }

    public void setNickname(@Size(max = 50, message = "昵称长度不能超过50字") String nickname) {
        this.nickname = nickname;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public @Size(max = 200, message = "个性签名长度不能超过200字") String getSignature() {
        return signature;
    }

    public void setSignature(@Size(max = 200, message = "个性签名长度不能超过200字") String signature) {
        this.signature = signature;
    }

    public String getIdentityTag() {
        return identityTag;
    }

    public void setIdentityTag(String identityTag) {
        this.identityTag = identityTag;
    }

    public String getEmotionTag() {
        return emotionTag;
    }

    public void setEmotionTag(String emotionTag) {
        this.emotionTag = emotionTag;
    }
}