package com.aliexpress.android.order.ahe;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.l0;
import com.aliexpress.android.order.viewmodel.h;
import com.aliexpress.android.order.viewmodel.m0;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.o;
import kotlin.g;
import kotlin.jvm.internal.i;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.c;
import v70.b;
import x70.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ5\u0010\u0010\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/android/order/ahe/OrderStatusInfoEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lx70/l;", "result", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleSelectionResult", "(Lx70/l;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderStatusInfoEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String ACTION_SELECT_ALL = "selectAll";
    public static final long AHE_EVENT_ID = 7187603047161508590L;

    @NotNull
    private static final String KEY_ACTION = "action";

    @NotNull
    private static final String TAG = "OrderStatusInfo";

    private final void handleSelectionResult(l result, AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1815306717")) {
            iSurgeon.surgeon$dispatch("1815306717", new Object[]{this, result, runtimeContext});
            return;
        }
        if (result instanceof l.b) {
            b.a(((l.b) result).a(), runtimeContext);
        } else if (result instanceof l.c) {
            b.a(((l.c) result).a(), runtimeContext);
        } else {
            if (result instanceof l.a) {
                return;
            }
            boolean z = result instanceof l.d;
        }
    }

    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        Object obj;
        l lVarY0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2136475408")) {
            iSurgeon.surgeon$dispatch("-2136475408", new Object[]{this, event, args, runtimeContext});
            return;
        }
        if (args != null) {
            try {
                if (args.length == 0) {
                    return;
                }
                Object obj2 = args[0];
                kotlin.l lVar = null;
                String str = obj2 instanceof String ? (String) obj2 : null;
                if (str == null) {
                    return;
                }
                Object objP = o.p(1, args);
                JSONObject jSONObject = objP instanceof JSONObject ? (JSONObject) objP : null;
                r0 r0VarA0 = runtimeContext != null ? runtimeContext.a0() : null;
                l0 l0Var = r0VarA0 instanceof l0 ? (l0) r0VarA0 : null;
                if (l0Var == null) {
                    return;
                }
                h hVarH = l0Var.h();
                m0 m0Var = hVarH instanceof m0 ? (m0) hVarH : null;
                if (m0Var == null) {
                    return;
                }
                if (!str.equals(ACTION_SELECT_ALL)) {
                    lVarY0 = i.a(jSONObject != null ? jSONObject.getString(KEY_ACTION) : null, ACTION_SELECT_ALL) ? m0Var.Y0() : m0Var.X0();
                }
                handleSelectionResult(lVarY0, runtimeContext);
                a<kotlin.l> aVarG = l0Var.g();
                if (aVarG != null) {
                    aVarG.invoke();
                    lVar = kotlin.l.a;
                }
                obj = Result.constructor-impl(lVar);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.aliexpress.service.utils.l.c(TAG, i.a.a(th2, new StringBuilder("handleEvent failed: ")), new Object[0]);
            }
        }
    }
}
