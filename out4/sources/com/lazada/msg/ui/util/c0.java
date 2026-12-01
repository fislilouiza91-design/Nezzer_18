package com.lazada.msg.ui.util;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.iap.ac.android.rpc.constant.BodyFields;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.util.I18NUtil;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, String str2, String str3, HashMap map, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1250477469")) {
            iSurgeon.surgeon$dispatch("1250477469", new Object[]{str, str2, Boolean.valueOf(z), str3, Boolean.TRUE, map});
            return;
        }
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("apiName", "mtop.global.im.app.buyer.action", "apiVersion", "1.0");
        Boolean bool = Boolean.TRUE;
        mapA.put("needEcode", bool);
        mapA.put("needSession", bool);
        mapA.put("needWua", bool);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("actionCode", str);
            jSONObject.put("targetAccountId", str2);
            jSONObject.put(CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL, I18NUtil.getCurrentLanguage().getCode());
            if (km1.a.b().h()) {
                jSONObject.put("loginAccountType", 2);
            } else {
                jSONObject.put("loginAccountType", 1);
            }
            if (km1.a.b().h()) {
                jSONObject.put("targetAccountType", 1);
            } else {
                jSONObject.put("targetAccountType", 2);
            }
        } catch (Exception unused) {
        }
        mapA.put(BodyFields.REQUEST_DATA, jSONObject.toJSONString());
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(mapA, new b0(str3, map, z));
    }
}
