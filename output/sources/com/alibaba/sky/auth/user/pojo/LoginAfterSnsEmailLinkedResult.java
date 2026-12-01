package com.alibaba.sky.auth.user.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class LoginAfterSnsEmailLinkedResult implements Serializable {
    private static final long serialVersionUID = -9051840963400366813L;
    public int code;
    public String codeInfo;
    public LoginResult returnObject;
    public boolean success;

    public static class LoginResult {
        public String accessToken;
        public long accessTokenTimeout;
        public String accountId;
        public UserInfo accountInfo;
        public String aliId;
        public String memberId;
        public String refreshToken;
        public String refreshTokenTimeout;
        public String resourceOwnerId;
    }
}
