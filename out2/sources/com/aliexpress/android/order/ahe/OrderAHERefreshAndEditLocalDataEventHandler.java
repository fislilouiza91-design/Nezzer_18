package com.aliexpress.android.order.ahe;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.g;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import i.a;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/order/ahe/OrderAHERefreshAndEditLocalDataEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderAHERefreshAndEditLocalDataEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_ID = 6031659065760073988L;

    @NotNull
    private static final String TAG = "OrderAHERefreshEdit";

    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        Object obj;
        AHEngine aHEngineE;
        AHERootView aHERootViewT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "561199455")) {
            iSurgeon.surgeon$dispatch("561199455", new Object[]{this, event, args, runtimeContext});
            return;
        }
        if (args != null) {
            try {
                if (args.length == 0) {
                    return;
                }
                if ((runtimeContext != null ? runtimeContext.t() : null) != null && (args[0] instanceof JSONObject)) {
                    JSONObject jSONObjectT = runtimeContext.t();
                    i.e(jSONObjectT, "runtimeContext.data");
                    Object jSONObject = jSONObjectT.get("local");
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                        jSONObjectT.put("local", jSONObject);
                    }
                    if (jSONObject instanceof JSONObject) {
                        Object obj2 = args[0];
                        i.d(obj2, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                        Set<Map.Entry> setEntrySet = ((JSONObject) obj2).entrySet();
                        i.e(setEntrySet, "args[0] as JSONObject).entries");
                        for (Map.Entry entry : setEntrySet) {
                            i.e(entry, "(key, value)");
                            ((Map) jSONObject).put((String) entry.getKey(), entry.getValue());
                        }
                        JSONObject jSONObject2 = new JSONObject(runtimeContext.t().getInnerMap());
                        g gVarV = runtimeContext.v();
                        if (gVarV != null && (aHEngineE = gVarV.e()) != null && (aHERootViewT = runtimeContext.T()) != null) {
                            obj = Result.constructor-impl(aHEngineE.Z(aHERootViewT, jSONObject2));
                        }
                        return;
                    }
                    return;
                }
                return;
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                l.c(TAG, a.a(th2, new StringBuilder("handleEvent failed: ")), new Object[0]);
            }
        }
    }
}
