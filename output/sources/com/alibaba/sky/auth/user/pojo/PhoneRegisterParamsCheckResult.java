package com.alibaba.sky.auth.user.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PhoneRegisterParamsCheckResult implements Serializable {
    public static final int NEED_CAPTCHA = 200;
    public static final int PHONE_NUMBER_ALREADY_EXIST = 220;
    public static final int PHONE_NUMBER_SAAS_ERR = 60000;
    public int code;
    public String codeInfo;
    public ReturnData returnObject;
    public boolean success;

    public static class ReturnData implements Serializable {
        public String safeTicket;
    }
}
