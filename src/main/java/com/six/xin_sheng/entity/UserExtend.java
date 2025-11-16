package com.six.xin_sheng.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("user_extend") // 关联数据库表名
public class UserExtend {
    @TableId(type = IdType.AUTO)
    private Long id; // 主键
    private Long userId; // 关联user_info.id
    private String signature; // 个性签名
    private String privacySet; // 隐私设置（JSON字符串）
    private Integer likeCount; // 收到的点赞数
    private Integer echoCount; // 收到的回声数
    private Integer publishCount; // 发布内容数
    private Integer listenTotalTime; // 累计收听时长（秒）

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public String getPrivacySet() {
        return privacySet;
    }

    public void setPrivacySet(String privacySet) {
        this.privacySet = privacySet;
    }

    public Integer getLikeCount() {
        return likeCount;
    }

    public void setLikeCount(Integer likeCount) {
        this.likeCount = likeCount;
    }

    public Integer getEchoCount() {
        return echoCount;
    }

    public void setEchoCount(Integer echoCount) {
        this.echoCount = echoCount;
    }

    public Integer getPublishCount() {
        return publishCount;
    }

    public void setPublishCount(Integer publishCount) {
        this.publishCount = publishCount;
    }

    public Integer getListenTotalTime() {
        return listenTotalTime;
    }

    public void setListenTotalTime(Integer listenTotalTime) {
        this.listenTotalTime = listenTotalTime;
    }
}