package com.aliexpress.android.placeorder.ui.ahe;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u00012\u00020\u0002:\u0002\u0013\u0014B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\u000f\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/ahe/AHEAeTradePageEventEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "Ljava/io/Serializable;", "Lcom/aliexpress/android/placeorder/ui/ahe/AHEAeTradePageEventEventHandler$b;", "listener", "<init>", "(Lcom/aliexpress/android/placeorder/ui/ahe/AHEAeTradePageEventEventHandler$b;)V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Lcom/aliexpress/android/placeorder/ui/ahe/AHEAeTradePageEventEventHandler$b;", "Companion", "a", "b", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEAeTradePageEventEventHandler extends AHEAbsEventHandler implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_AETRADEPAGEEVENT = 1702792163719969583L;

    @NotNull
    public static final String AHE_EVENT_DISMISS = "dismiss";

    @NotNull
    private final b listener;

    public interface b {
        void k(@NotNull String str);
    }

    public AHEAeTradePageEventEventHandler(@NotNull b bVar) {
        i.f(bVar, "listener");
        this.listener = bVar;
    }

    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-346298136")) {
            iSurgeon.surgeon$dispatch("-346298136", new Object[]{this, event, args, runtimeContext});
            return;
        }
        if (args != null) {
            try {
                obj = args[0];
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return;
            }
        } else {
            obj = null;
        }
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = AHE_EVENT_DISMISS;
        }
        this.listener.k(str);
        Result.constructor-impl(l.a);
    }
}
