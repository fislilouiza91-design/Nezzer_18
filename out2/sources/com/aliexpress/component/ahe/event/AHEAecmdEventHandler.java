package com.aliexpress.component.ahe.event;

import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHEAecmdEventHandler.DX_EVENT_AECMD)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/component/ahe/event/AHEAecmdEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "prepareBindEventWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Lp4/c;", "event", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEAecmdEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_AECMD = 16883529949407L;

    public static final class b implements hg0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AHERuntimeContext a;
        public final /* synthetic */ String b;

        public b(String str, AHERuntimeContext aHERuntimeContext) {
            this.a = aHERuntimeContext;
            this.b = str;
        }

        public final void onSuccess(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1945942196")) {
                iSurgeon.surgeon$dispatch("-1945942196", new Object[]{this, jSONObject});
                return;
            }
            StringBuilder sb = new StringBuilder("DXAecmdEventHandler onSuccess = ");
            sb.append((Object) this.b);
            sb.append(", newData = ");
            sb.append(jSONObject);
            sb.append(", need refresh = ");
            AHERuntimeContext aHERuntimeContext = this.a;
            sb.append(true ^ kotlin.jvm.internal.i.a(jSONObject, aHERuntimeContext.t()));
            l.a("AEDXEventHandler", sb.toString(), new Object[0]);
            if (kotlin.jvm.internal.i.a(jSONObject, aHERuntimeContext.t()) || aHERuntimeContext.v() == null || aHERuntimeContext.v().e() == null) {
                return;
            }
            aHERuntimeContext.q0(jSONObject);
            aHERuntimeContext.v().e().Z(aHERuntimeContext.T(), aHERuntimeContext.t());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: handleEvent$lambda-2$lambda-1, reason: not valid java name */
    public static final void m958handleEvent$lambda2$lambda1(String str, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1581150743")) {
            iSurgeon.surgeon$dispatch("1581150743", new Object[]{str, aHERuntimeContext});
        } else {
            kotlin.jvm.internal.i.f(aHERuntimeContext, "$runtimeContext");
            hg0.d.b.a(str, aHERuntimeContext.t(), new b(str, aHERuntimeContext));
        }
    }

    public void handleEvent(@Nullable p4.c event, @Nullable Object[] args, @NotNull AHERuntimeContext runtimeContext) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-92602908")) {
            iSurgeon.surgeon$dispatch("-92602908", new Object[]{this, event, args, runtimeContext});
            return;
        }
        kotlin.jvm.internal.i.f(runtimeContext, "runtimeContext");
        if (runtimeContext.t() == null || runtimeContext.t().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) == null || !(runtimeContext.t().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) instanceof JSONObject) || args == null || args.length == 0) {
            return;
        }
        try {
            Object obj = args[0];
            String str = obj instanceof String ? (String) obj : null;
            l.a("AEDXEventHandler", "DXAecmdEventHandler cmdUrl = " + ((Object) str) + ", data = " + runtimeContext + ".data", new Object[0]);
            Result.constructor-impl(Boolean.valueOf(runtimeContext.T().postDelayed(new c(i, str, runtimeContext), 200L)));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public void prepareBindEventWithArgs(@Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "505132958")) {
            iSurgeon.surgeon$dispatch("505132958", new Object[]{this, args, runtimeContext});
        } else {
            super.prepareBindEventWithArgs(args, runtimeContext);
        }
    }
}
