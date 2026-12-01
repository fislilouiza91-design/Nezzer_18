package com.alibaba.sky.auth.user.pojo;

import com.alibaba.sky.util.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SafeAuthLoginInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "SafeAuthLoginInfo";
    public String accessToken;
    public long accessTokenTimeout;
    public String accountId;
    public UserInfo accountInfo;
    public String aliId;
    public String authorizedDate;
    public long authorizedTimeLocal;
    public boolean isRegister;
    public String memberId;
    public String refreshToken;
    public String refreshTokenTimeout;
    public String resourceOwnerId;
    public String result;
    public String rubbishReopenLink;
    public String stolenReopenLink;

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1284498167")) {
            return (String) iSurgeon.surgeon$dispatch("-1284498167", new Object[]{this});
        }
        try {
            return d.b(this);
        } catch (Throwable th) {
            l.d(TAG, th, new Object[0]);
            HashMap map = new HashMap();
            a.d(th, map, "errorMsg", "SafeAuthLoginInfo_ParseJson_Error", map);
            return InitSecurityBridge.BLANK_STRING;
        }
    }
}
