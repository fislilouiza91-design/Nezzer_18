package com.alibaba.sky.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Object a(Class cls, String str) throws JSONException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1531842750") ? iSurgeon.surgeon$dispatch("-1531842750", new Object[]{str, cls}) : JSON.parseObject(str, cls);
    }

    public static String b(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1775090121") ? (String) iSurgeon.surgeon$dispatch("1775090121", new Object[]{obj}) : JSON.toJSONString(obj);
    }
}
