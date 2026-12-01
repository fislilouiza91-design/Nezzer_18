package com.alibaba.sky.auth.user.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PhoneVerifyCodeParams implements Serializable {
    public Boolean accountHavePassword;
    public String countryCode;
    public String mobileNum;
    public String ncSessionId;
    public String ncSig;
    public String ncToken;
    public String password;
    public String phoneCountryNum;
    public String safeTicket;
}
