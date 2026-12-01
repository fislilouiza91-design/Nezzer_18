package com.aliexpress.adc.utils;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final String a(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1701294307")) {
            return (String) iSurgeon.surgeon$dispatch("1701294307", new Object[]{"devTools.network", jSONObject, "native"});
        }
        String jSONString = jSONObject.toJSONString();
        kotlin.jvm.internal.i.e(jSONString, "{\n        (data as JSONO…ect).toJSONString()\n    }");
        String strA = android.taobao.windvane.extra.uc.m.a("(function(){var customEvent = new CustomEvent('devTools.network", "', {'detail':", jSONString, "})", ";customEvent.origin='native';dispatchEvent(customEvent);})()");
        kotlin.jvm.internal.i.e(strA, "customEvent.toString()");
        return strA;
    }
}
