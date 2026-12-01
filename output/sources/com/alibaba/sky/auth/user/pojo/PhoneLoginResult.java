package com.alibaba.sky.auth.user.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PhoneLoginResult implements Serializable {
    public static final int ACCOUNT_ACROSS_SAAS_ACCESS = 60000;
    public static final int ACCOUNT_TAG_GARBAGE = 111;
    public static final int ACCOUNT_TAG_STOLEN = 110;
    public static final int ACCOUNT_TAG_UNTRUEST_WORTHY = 113;
    public static final int REQUIRE_NO_CAPTCHA = 108;
    public static final int SUCCESS = 0;
    public int code;
    public String codeInfo;
    public SafeAuthLoginInfo returnObject;
    public boolean success;
}
