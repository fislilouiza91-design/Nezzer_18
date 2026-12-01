package com.alibaba.sky.auth.snsuser.bean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SnsLoginInfo {
    public AuthInfo authInfo;
    public int code;
    public DataForBind data;
    public boolean newRegister;
    public boolean newSnsRegister;
    public boolean success;
    public UserInfo userInfo;

    public static class AuthInfo {
        public String accessToken;
        public long accessTokenTimeOut;
        public long authorizedTimeLocal;
        public String refreshToken;
        public long refreshTokenTimeOut;
    }

    public static class DataForBind {
        public SnsUserInfoForBind snsUserInfo;
        public UserInfoForBind userInfo;
    }

    public static class SnsUserInfoForBind {
        public String accessToken;
        public String firstName;
        public String fullName;
        public String lastName;
        public String oauthEmail;
        public String oauthOpenId;
        public String oauthType;
        public String tokenSecret;
    }

    public static class UserInfo {
        public String adminSeq;
        public String aliId;
        public long companyId;
        public String email;
        public String firstName;
        public String gender;
        public boolean guestAccount;
        public String isAdmin;
        public String lastName;
        public String loginId;
        public long memberSeq;
        public String portraitUrl;
    }

    public static class UserInfoForBind {
        public long adminSeq;
        public long aliId;
        public String businessRole;
        public long companyId;
        public String email;
        public String firstName;
        public String gender;
        public String isAdmin;
        public String lastName;
        public String loginId;
        public long memberSeq;
        public String portraitUrl;
    }
}
