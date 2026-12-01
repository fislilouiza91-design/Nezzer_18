package com.aliexpress.android.moduleaisku.util.event.ahe;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.o;
import kotlin.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0003\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/android/moduleaisku/util/event/ahe/AISkuAHEToPopSimpleTextPageEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", InitSecurityBridge.BLANK_STRING, "isSKU", "<init>", "(Z)V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Z", "()Z", "Companion", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuAHEToPopSimpleTextPageEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_TOPOPSIMPLETEXTPAGE = 7314591836234541457L;
    private final boolean isSKU;

    public AISkuAHEToPopSimpleTextPageEventHandler() {
        this(false, 1, null);
    }

    public void handleEvent(@NotNull c event, @NotNull Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1194312610")) {
            iSurgeon.surgeon$dispatch("1194312610", new Object[]{this, event, args, runtimeContext});
            return;
        }
        i.f(event, "event");
        i.f(args, "args");
        i.f(runtimeContext, "runtimeContext");
        try {
            Object objP = o.p(0, args);
            Object objP2 = o.p(1, args);
            EventCenter eventCenterB = EventCenter.b();
            EventType eventTypeBuild = this.isSKU ? EventType.build("simpleDialog", 1795) : EventType.build("simpleDialogPdp", 1796);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("title", String.valueOf(objP));
            linkedHashMap.put("content", String.valueOf(objP2));
            l lVar = l.a;
            eventCenterB.d(EventBean.build(eventTypeBuild, linkedHashMap));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final boolean isSKU() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "208078341") ? ((Boolean) iSurgeon.surgeon$dispatch("208078341", new Object[]{this})).booleanValue() : this.isSKU;
    }

    public AISkuAHEToPopSimpleTextPageEventHandler(boolean z) {
        this.isSKU = z;
    }

    public /* synthetic */ AISkuAHEToPopSimpleTextPageEventHandler(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }
}
