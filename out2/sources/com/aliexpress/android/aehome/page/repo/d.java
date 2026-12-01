package com.aliexpress.android.aehome.page.repo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final f a;
    public final long b;

    public d(@NotNull f fVar) {
        kotlin.jvm.internal.i.f(fVar, "request");
        this.a = fVar;
        this.b = System.currentTimeMillis();
    }

    public final void a(@NotNull Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1111122172")) {
            iSurgeon.surgeon$dispatch("1111122172", new Object[]{this, th});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        h.h(h.a, this.b, jCurrentTimeMillis, g.b(this.a, null), false, null, null, th.getClass().getSimpleName(), th.getMessage(), 3296);
    }

    public final void b(@Nullable BusinessResult businessResult) {
        String resultMsg;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "568971268")) {
            iSurgeon.surgeon$dispatch("568971268", new Object[]{this, businessResult});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        h hVar = h.a;
        Pair<Long, String> pairE = hVar.e(businessResult);
        Long l = (Long) pairE.component1();
        String str = (String) pairE.component2();
        Object data = businessResult != null ? businessResult.getData() : null;
        Map<String, String> mapB = g.b(this.a, g.a(data instanceof JSONObject ? (JSONObject) data : null));
        if (businessResult != null && businessResult.isSuccessful()) {
            h.h(hVar, this.b, jCurrentTimeMillis, mapB, true, l, str, null, null, 3968);
            return;
        }
        Object data2 = businessResult != null ? businessResult.getData() : null;
        Exception exc = data2 instanceof Exception ? (Exception) data2 : null;
        if (exc == null || (resultMsg = exc.getMessage()) == null) {
            resultMsg = businessResult != null ? businessResult.getResultMsg() : null;
            if (resultMsg == null) {
                resultMsg = "unknown mtop error";
            }
        }
        h.h(hVar, this.b, jCurrentTimeMillis, mapB, false, l, str, exc != null ? exc.getClass().getSimpleName() : null, resultMsg, 3200);
    }
}
