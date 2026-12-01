package com.aliexpress.sky.user.ui;

import bm.s0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.util.c0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;

    public n(String str) {
        this.a = str;
    }

    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-220960368")) {
            return iSurgeon.surgeon$dispatch("-220960368", new Object[]{this, bVar});
        }
        s0 s0Var = new s0();
        JSONObject object = JSON.parseObject(this.a);
        String string = object.getJSONObject(RemoteMessageConst.MessageBody.PARAM) == null ? "" : object.getJSONObject(RemoteMessageConst.MessageBody.PARAM).getString("requests");
        HashMap map = new HashMap();
        if (x.f(string)) {
            map.put("requests", string);
        } else {
            map.put("requests", "");
        }
        try {
            s0Var.b(string);
            if (s0Var.request() == null) {
                return null;
            }
            c0.o("NSUserAdsPermissionRequest", "SkyUserAdsPermissionSuccess", map);
            return null;
        } catch (Exception unused) {
            aj1.j.f("NSUserAdsPermissionRequest", "SkyUserAdsPermissionFailure", map);
            return null;
        }
    }
}
