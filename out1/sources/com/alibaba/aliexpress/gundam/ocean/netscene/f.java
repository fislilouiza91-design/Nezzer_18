package com.alibaba.aliexpress.gundam.ocean.netscene;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static sn0.d f7844a;

    public static void a(GdmOceanParam2Result<?> gdmOceanParam2Result, String str) throws GdmOceanServerHeaderException {
        GdmOceanParam2Result.Head head;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1149442283")) {
            iSurgeon.surgeon$dispatch("-1149442283", new Object[]{gdmOceanParam2Result, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = CodeInputView.EMPTY_TEXT;
        }
        String str3 = str;
        if (gdmOceanParam2Result == null || (head = gdmOceanParam2Result.head) == null || head.code == null) {
            throw new GdmOceanServerHeaderException("Result is null", str3);
        }
        System.currentTimeMillis();
        if (f7844a != null && (str2 = gdmOceanParam2Result.head.op) != null && str2.length() > 0) {
            f7844a.onEvent(gdmOceanParam2Result.head.op);
        }
        if ("200".equals(gdmOceanParam2Result.head.code)) {
            return;
        }
        GdmOceanParam2Result.Head head2 = gdmOceanParam2Result.head;
        throw new GdmOceanServerHeaderException(head2.code, head2.message, head2.serverErrorCode, head2.traceId, str3);
    }

    public static void b(JSONObject jSONObject, String str) throws GdmOceanServerHeaderException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1995720064")) {
            iSurgeon.surgeon$dispatch("-1995720064", new Object[]{jSONObject, str});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = CodeInputView.EMPTY_TEXT;
        }
        String str2 = str;
        String string = jSONObject.getString("code");
        if (string == null) {
            throw new GdmOceanServerHeaderException("Result is null", str2);
        }
        Long l10 = jSONObject.getLong("serverTime");
        if (l10 != null && l10.longValue() > 0) {
            System.currentTimeMillis();
        }
        if (!"200".equals(string)) {
            throw new GdmOceanServerHeaderException(string, jSONObject.getString("message"), jSONObject.getString("serverErrorCode"), null, str2);
        }
    }

    public static void c(sn0.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "616334675")) {
            iSurgeon.surgeon$dispatch("616334675", new Object[]{dVar});
        } else {
            f7844a = dVar;
        }
    }
}
