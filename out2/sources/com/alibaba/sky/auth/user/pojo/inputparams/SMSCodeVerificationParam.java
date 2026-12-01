package com.alibaba.sky.auth.user.pojo.inputparams;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SMSCodeVerificationParam implements Serializable {
    public String cellphone;
    public String countryNum;
    public String safeTicket;
    public String verificationCode;
}
