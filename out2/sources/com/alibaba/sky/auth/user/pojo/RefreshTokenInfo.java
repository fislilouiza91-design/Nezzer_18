package com.alibaba.sky.auth.user.pojo;

import com.alibaba.sky.util.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import dm.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class RefreshTokenInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String accessToken;
    public long accessTokenTimeOut;
    public String aliId;
    public String authorizedDate;
    public long authorizedTimeLocal;
    public String memberSeq;
    public String refreshToken;

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1975730827")) {
            return (String) iSurgeon.surgeon$dispatch("-1975730827", new Object[]{this});
        }
        try {
            return d.b(this);
        } catch (Throwable th) {
            j.a("RefreshTokenInfo_ParseJson_Error", th);
            return InitSecurityBridge.BLANK_STRING;
        }
    }
}
