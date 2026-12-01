package com.alibaba.sky.auth.snsuser.bean;

import com.alibaba.snsauth.user.bean.SnsAuthInfo;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class LoginErrorInfo implements Serializable {
    public int err_code;
    public String err_msg;
    public SnsAuthInfo snsAuthInfo;
}
