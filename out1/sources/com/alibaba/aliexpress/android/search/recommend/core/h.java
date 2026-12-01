package com.alibaba.aliexpress.android.search.recommend.core;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements du.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@NotNull Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2022614000")) {
            iSurgeon.surgeon$dispatch("2022614000", new Object[]{this, objArr});
            return;
        }
        kotlin.jvm.internal.i.f(objArr, "p0");
        try {
            if (objArr.length == 0) {
                SortProductHelper.f7422a.q("result empty");
                return;
            }
            Object obj = objArr[0];
            if (!(obj instanceof Map)) {
                SortProductHelper.f7422a.q("result not map");
                return;
            }
            kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            JSONObject jSONObjectF = SortProductHelper.f((Map) obj);
            String string = jSONObjectF.getString("msg");
            if (string == null) {
                string = "calculate complete";
            }
            SortProductHelper.h(jSONObjectF.getJSONObject("track"), string, null);
            SortProductHelper.f7431j = false;
        } catch (Exception e10) {
            SortProductHelper.f7422a.q("getCollectCallBack_success_catch_" + e10.getMessage());
        }
    }

    public final void error(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1926768634")) {
            iSurgeon.surgeon$dispatch("-1926768634", new Object[]{this, str});
            return;
        }
        SortProductHelper.f7431j = false;
        SortProductHelper.f7422a.q("getCollectCallBack_error_" + str);
    }
}
