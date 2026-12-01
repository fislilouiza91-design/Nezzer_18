package com.alibaba.sky.auth.user.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PhoneCheckVerificationCodeResult implements Serializable {
    public int code;
    public String codeInfo;
    public ReturnData returnObject;
    public boolean success;

    public static class ReturnData implements Serializable {
        public String phoneVerifySuccessTicket;
        public String safeTicket;
    }
}
