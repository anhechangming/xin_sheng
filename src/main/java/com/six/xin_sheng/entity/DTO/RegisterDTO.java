package com.six.xin_sheng.entity.DTO;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;
// 注册数据传输对象
@Data
public class RegisterDTO {
    @NotBlank(message = "账号不能为空")
    private String username; // 手机号/邮箱
    @NotBlank(message = "密码不能为空")
    private String password; // 明文密码（后端加密）
    @NotBlank(message = "身份标签不能为空")
    private String identityTag; // 学生/职场人等
    private String emotionTag; // 初始情绪标签
    private String signature; // 个性签名（可选）

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }
}