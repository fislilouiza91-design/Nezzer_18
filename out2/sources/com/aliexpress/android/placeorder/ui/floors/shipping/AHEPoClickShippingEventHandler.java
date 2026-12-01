package com.aliexpress.android.placeorder.ui.floors.shipping;

import android.content.Context;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.viewmodel.i;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/shipping/AHEPoClickShippingEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEPoClickShippingEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_KEY = -2107423951488061162L;

    public void handleEvent(@Nullable p4.c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1060472909")) {
            iSurgeon.surgeon$dispatch("1060472909", new Object[]{this, event, args, runtimeContext});
            return;
        }
        String str = null;
        r0 r0VarA0 = runtimeContext != null ? runtimeContext.a0() : null;
        g80.a aVar = r0VarA0 instanceof g80.a ? (g80.a) r0VarA0 : null;
        i iVarA = aVar != null ? aVar.a() : null;
        c cVar = iVarA instanceof c ? (c) iVarA : null;
        if (cVar != null) {
            if (args != null && args.length > 0) {
                Object obj = args[0];
                if (obj instanceof String) {
                    str = (String) obj;
                }
            }
            if (kotlin.jvm.internal.i.a(str, "openShippingPage")) {
                Context contextQ = runtimeContext.q();
                kotlin.jvm.internal.i.e(contextQ, "runtimeContext.context");
                cVar.a1(contextQ);
            }
        }
    }
}
