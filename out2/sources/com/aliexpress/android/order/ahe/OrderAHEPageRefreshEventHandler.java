package com.aliexpress.android.order.ahe;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.g;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import i.a;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/order/ahe/OrderAHEPageRefreshEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderAHEPageRefreshEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_ID = 596685058997605181L;

    @NotNull
    private static final String TAG = "OrderAHEPageRefresh";

    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        Object obj;
        Object obj2;
        String string;
        AHEngine aHEngineE;
        AHEngine aHEngineE2;
        Object obj3;
        String string2;
        String string3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1549095842")) {
            iSurgeon.surgeon$dispatch("1549095842", new Object[]{this, event, args, runtimeContext});
            return;
        }
        if (args == null) {
            return;
        }
        try {
            if (args.length >= 3 && (obj2 = args[0]) != null && (string = obj2.toString()) != null) {
                JSONObject jSONObjectT = runtimeContext != null ? runtimeContext.t() : null;
                if (jSONObjectT == null) {
                    return;
                }
                int i = 1;
                while (true) {
                    int i2 = i + 1;
                    if (i2 >= args.length || (obj3 = args[i]) == null || (string2 = obj3.toString()) == null) {
                        break;
                    }
                    List listM = w.M(string2, new String[]{"."}, 0, 6);
                    Object obj4 = args[i2];
                    if (obj4 == null || (string3 = obj4.toString()) == null) {
                        break;
                        break;
                    }
                    int size = listM.size();
                    Object obj5 = jSONObjectT;
                    for (int i3 = 0; i3 < size; i3++) {
                        if (obj5 instanceof JSONObject) {
                            if (((JSONObject) obj5).get(listM.get(i3)) instanceof String) {
                                ((Map) obj5).put(listM.get(i3), string3);
                                break;
                            }
                            obj5 = ((JSONObject) obj5).get(listM.get(i3));
                        }
                    }
                    i += 2;
                }
                if (string.equals("true")) {
                    g gVarV = runtimeContext.v();
                    if (gVarV != null && (aHEngineE2 = gVarV.e()) != null) {
                        aHEngineE2.c0();
                    }
                    g gVarV2 = runtimeContext.v();
                    if (gVarV2 != null && (aHEngineE = gVarV2.e()) != null) {
                        aHEngineE.Z(runtimeContext.T(), jSONObjectT);
                    }
                }
                obj = Result.constructor-impl(l.a);
                Throwable th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    com.aliexpress.service.utils.l.c(TAG, a.a(th, new StringBuilder("handleEvent failed: ")), new Object[0]);
                }
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
    }
}
