package com.six.xin_sheng.entity.VO;

import lombok.Data;
// 返回给前端的视图对象，隐藏敏感字段
@Data
public class UserCenterVO {
    private String nickname; // 昵称
    private String avatar; // 头像
    private String identityTag; // 身份标签
    private String signature; // 个性签名
    private String privacySet; // 隐私设置
    private Integer likeCount; // 点赞数
    private Integer echoCount; // 回声数
    private Integer publishCount; // 发布内容数
    private Integer listenTotalTime; // 收听时长（秒）

    public UserCenterVO(String nickname, String avatar, String identityTag, String signature, String privacySet, Integer likeCount, Integer echoCount, Integer publishCount, Integer listenTotalTime) {
        this.nickname = nickname;
        this.avatar = avatar;
        this.identityTag = identityTag;
        this.signature = signature;
        this.privacySet = privacySet;
        this.likeCount = likeCount;
        this.echoCount = echoCount;
        this.publishCount = publishCount;
        this.listenTotalTime = listenTotalTime;
    }

    public UserCenterVO() {
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getIdentityTag() {
        return identityTag;
    }

    public void setIdentityTag(String identityTag) {
        this.identityTag = identityTag;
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