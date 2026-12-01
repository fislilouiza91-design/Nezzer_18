package com.aliexpress.android.order.ahe;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.types.OrderBottomActionButtonModel;
import com.aliexpress.android.order.ui.l0;
import com.aliexpress.android.order.viewmodel.h;
import com.aliexpress.android.order.viewmodel.k0;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import ke.i;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.o;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.Nullable;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/order/ahe/AHEOrderActionEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEOrderActionEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_ORDERBTNACTION = 5723583689486779052L;

    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        Object obj;
        h hVarH;
        OrderBottomActionButtonModel orderBottomActionButtonModel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "430785916")) {
            iSurgeon.surgeon$dispatch("430785916", new Object[]{this, event, args, runtimeContext});
            return;
        }
        if (runtimeContext == null) {
            return;
        }
        try {
            r0 r0VarA0 = runtimeContext.a0();
            l0 l0Var = r0VarA0 instanceof l0 ? (l0) r0VarA0 : null;
            if (l0Var != null && (hVarH = l0Var.h()) != null) {
                if (hVarH instanceof com.aliexpress.android.order.viewmodel.l0) {
                    ((com.aliexpress.android.order.viewmodel.l0) hVarH).U0();
                } else if (hVarH instanceof k0) {
                    Object objN = args != null ? o.n(args) : null;
                    JSONObject jSONObject = objN instanceof JSONObject ? (JSONObject) objN : null;
                    if (jSONObject != null && (orderBottomActionButtonModel = (OrderBottomActionButtonModel) JSON.toJavaObject(jSONObject, OrderBottomActionButtonModel.class)) != null) {
                        ((k0) hVarH).W0(orderBottomActionButtonModel);
                    }
                    return;
                }
                obj = Result.constructor-impl(l.a);
                Throwable th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    HashMap mapC = a.c("ActionEventHandler", i.a.a(th, new StringBuilder("handleEvent failed: ")), new Object[0]);
                    mapC.put("print", th.toString());
                    mapC.put("tag", "ActionEventHandler_handleEvent");
                    i.u("OrderJSONParseError", mapC);
                }
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
    }
}
