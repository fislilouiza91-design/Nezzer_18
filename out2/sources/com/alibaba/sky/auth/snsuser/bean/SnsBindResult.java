package com.alibaba.sky.auth.snsuser.bean;

import androidx.annotation.Keep;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Keep
public class SnsBindResult {
    public int code = 0;
    public String codeInfo = InitSecurityBridge.BLANK_STRING;
    public boolean success = false;
}
