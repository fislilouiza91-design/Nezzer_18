package com.alibaba.sky.auth.user.pojo.results;

import com.alibaba.sky.auth.user.pojo.dataobjects.SMSCodeRequestData;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SMSLoginCodeRequestResult extends ASMSBaseResult {
    public static final int ACCOUNT_ABSCENT = 100;
    public static final int ACCOUNT_ACROSS_SAAS_ACCESS = 60000;
    public static final int NEED_CAPTCHA = 200;
    public SMSCodeRequestData returnObject;
}
