package com.aliexpress.android.aehome.widget.aheevent;

import android.view.View;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.event.AHEExposureEventHandler;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import o40.r;
import org.jetbrains.annotations.Nullable;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/aehome/ahe/aheevent/HomeExposureEventHandler;", "Lcom/aliexpress/component/ahe/event/AHEExposureEventHandler;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "traceExposureTime", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Lp4/c;", "event", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HomeExposureEventHandler extends AHEExposureEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private final void traceExposureTime(Object[] args, AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "670598197")) {
            iSurgeon.surgeon$dispatch("670598197", new Object[]{this, args, runtimeContext});
            return;
        }
        if (args == null || runtimeContext == null) {
            return;
        }
        try {
            if (runtimeContext.t() != null && runtimeContext.t().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) != null && (runtimeContext.t().get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) instanceof JSONObject)) {
                View viewK = runtimeContext.K();
                Object tag = viewK != null ? viewK.getTag(2131362113) : null;
                String str = tag instanceof String ? (String) tag : null;
                if (str == null) {
                    str = InitSecurityBridge.BLANK_STRING;
                }
                if (Boolean.TRUE.equals(runtimeContext.t().getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS).get("isFromCache"))) {
                    r.a.x(str, "cacheRender");
                } else {
                    r.a.x(str, ManifestProperty.FetchType.NETWORK);
                }
                Result.constructor-impl(l.a);
            }
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // com.aliexpress.component.ahe.event.AHEExposureEventHandler
    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1357589323")) {
            iSurgeon.surgeon$dispatch("-1357589323", new Object[]{this, event, args, runtimeContext});
        } else {
            traceExposureTime(args, runtimeContext);
            super.handleEvent(event, args, runtimeContext);
        }
    }
}
