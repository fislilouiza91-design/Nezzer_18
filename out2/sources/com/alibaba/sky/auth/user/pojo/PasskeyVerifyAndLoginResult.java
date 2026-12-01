package com.alibaba.sky.auth.user.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PasskeyVerifyAndLoginResult extends SafeAuthLoginInfo implements Serializable {
    private static final long serialVersionUID = -832290447241858072L;
    public String bizToken;
    public String msgCode;
    public String msgInfo;
}
