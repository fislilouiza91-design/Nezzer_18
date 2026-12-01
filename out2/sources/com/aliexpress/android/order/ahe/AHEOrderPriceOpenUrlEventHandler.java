package com.aliexpress.android.order.ahe;

import android.content.Context;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import i.a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.o;
import kotlin.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.c;
import z70.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/order/ahe/AHEOrderPriceOpenUrlEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEOrderPriceOpenUrlEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_ORDERPRICEOPENURL = 5440716357738113765L;

    @NotNull
    private static final String TAG = "OrderPriceOpenUrl";

    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        Object objP;
        Object obj;
        String string;
        AHERootView aHERootViewT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-269061578")) {
            iSurgeon.surgeon$dispatch("-269061578", new Object[]{this, event, args, runtimeContext});
            return;
        }
        Context context = null;
        if (args != null) {
            try {
                objP = o.p(0, args);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            objP = null;
        }
        String str = objP instanceof String ? (String) objP : null;
        if (str == null) {
            return;
        }
        Object objP2 = o.p(1, args);
        if (objP2 != null) {
            string = objP2 instanceof String ? (String) objP2 : null;
            if (string == null) {
                string = objP2.toString();
            }
        } else {
            string = null;
        }
        if (runtimeContext != null && (aHERootViewT = runtimeContext.T()) != null) {
            context = aHERootViewT.getContext();
        }
        if (context == null) {
            return;
        }
        obj = Result.constructor-impl(Boolean.valueOf(b.a.a(context, str, string)));
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            l.c(TAG, a.a(th2, new StringBuilder("handleEvent failed: ")), new Object[0]);
        }
    }
}
