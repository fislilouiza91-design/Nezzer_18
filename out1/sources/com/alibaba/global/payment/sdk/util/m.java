package com.alibaba.global.payment.sdk.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Object a(Class cls, String str) throws JSONException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-252829691") ? iSurgeon.surgeon$dispatch("-252829691", new Object[]{str, cls}) : JSON.parseObject(str, cls);
    }

    public static String b(Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "429538982") ? (String) iSurgeon.surgeon$dispatch("429538982", new Object[]{serializable}) : JSON.toJSONString(serializable);
    }
}
