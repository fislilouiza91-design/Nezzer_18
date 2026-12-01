package com.aliexpress.sky.user.util;

import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import com.alibaba.sky.auth.user.pojo.PasskeyVerifyAndLoginResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final void a(String str, String str2, Boolean bool, String str3, String str4, WVCallBackContext wVCallBackContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1542067281")) {
            iSurgeon.surgeon$dispatch("1542067281", new Object[]{str, str2, bool, str3, str4, wVCallBackContext});
            return;
        }
        WVResult wVResult = new WVResult();
        wVResult.addData("result", Boolean.FALSE);
        if (com.aliexpress.service.utils.x.f(str)) {
            wVResult.addData("msgCode", str != null ? Integer.valueOf(Integer.parseInt(str)) : null);
        }
        if (com.aliexpress.service.utils.x.f(str2)) {
            wVResult.addData("msgInfo", str2);
        }
        HashMap mapB = androidx.appcompat.widget.k.b("msgCode", str);
        mapB.put("isCreate", String.valueOf(bool));
        mapB.put("msgInfo", str2);
        mapB.put("credentialID", str3);
        c0.f(str4, mapB);
        if (wVCallBackContext != null) {
            wVCallBackContext.error(wVResult);
        }
    }

    public static final void b(PasskeyVerifyAndLoginResult passkeyVerifyAndLoginResult, WVCallBackContext wVCallBackContext, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "889168647")) {
            iSurgeon.surgeon$dispatch("889168647", new Object[]{passkeyVerifyAndLoginResult, wVCallBackContext, bool});
            return;
        }
        WVResult wVResult = new WVResult();
        wVResult.addData("result", Boolean.TRUE);
        String str = passkeyVerifyAndLoginResult.bizToken;
        if (str != null) {
            wVResult.addData("bizToken", str);
        }
        if (wVCallBackContext != null) {
            wVCallBackContext.success(wVResult);
        }
        HashMap map = new HashMap();
        map.put("isCreate", String.valueOf(bool));
        c0.f("passkeyCheckSystemCallbackSuccessAndMtopSuccess", map);
    }
}
