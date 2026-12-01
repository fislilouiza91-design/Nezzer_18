package com.aliexpress.android.order.viewmodel;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.types.OrderPageConfig;
import java.util.HashMap;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b0 a = new b0();

    @Nullable
    public final OrderPageConfig a(@NotNull JSONObject jSONObject, @NotNull String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1535173704")) {
            return (OrderPageConfig) iSurgeon.surgeon$dispatch("1535173704", new Object[]{this, jSONObject, str});
        }
        try {
            obj = Result.constructor-impl((OrderPageConfig) JSON.parseObject(jSONObject.toJSONString(), OrderPageConfig.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            b0 b0Var = a;
            b0Var.getClass();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1037801653")) {
                iSurgeon2.surgeon$dispatch("1037801653", new Object[]{b0Var, str, th2});
            } else {
                try {
                    com.aliexpress.service.utils.l.c("OrderPageConfigParser", str + ": JSON parse failed: " + th2.getMessage(), new Object[0]);
                    HashMap map = new HashMap();
                    map.put("print", th2.toString());
                    map.put("tag", str);
                    ke.i.u("OrderJSONParseError", map);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th3) {
                    Result.constructor-impl(kotlin.g.a(th3));
                }
            }
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (OrderPageConfig) obj;
    }
}
