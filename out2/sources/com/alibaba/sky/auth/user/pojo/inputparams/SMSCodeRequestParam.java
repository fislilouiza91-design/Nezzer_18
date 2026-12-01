package com.alibaba.sky.auth.user.pojo.inputparams;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SMSCodeRequestParam implements Serializable {
    public boolean accountHavePasskey;
    public boolean accountHavePassword;
    public String cellphone;
    public String countryCode;
    public boolean isBind;
    public String ncSessionId;
    public String ncSig;
    public String ncToken;
    public String safeTicket;
}
