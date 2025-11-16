package com.six.xin_sheng.entity.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdatePasswordDTO {
    @NotBlank(message = "旧密码不能为空")
    private String oldPassword; // 原密码（明文）

    @NotBlank(message = "新密码不能为空")
    @Size(min = 6, max = 20, message = "新密码长度需在6-20位之间")
    private String newPassword; // 新密码（明文）

    @NotBlank(message = "确认密码不能为空")
    private String confirmPassword; // 确认新密码（明文，需与newPassword一致）

    public String getOldPassword() {
        return oldPassword;
    }

    public void setOldPassword(String oldPassword) {
        this.oldPassword = oldPassword;
    }

    public @Size(min = 6, max = 20, message = "新密码长度需在6-20位之间") String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(@Size(min = 6, max = 20, message = "新密码长度需在6-20位之间") String newPassword) {
        this.newPassword = newPassword;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
}