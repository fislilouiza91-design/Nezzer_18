package com.aliexpress.android.placeorder.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {InitSecurityBridge.BLANK_STRING, INoCaptchaComponent.token, "Lkotlin/l;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class PlaceOrderViewModel$fastPayFlowDelegate$3 extends Lambda implements l<String, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final PlaceOrderViewModel$fastPayFlowDelegate$3 INSTANCE = new PlaceOrderViewModel$fastPayFlowDelegate$3();

    public PlaceOrderViewModel$fastPayFlowDelegate$3() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1583538414")) {
            iSurgeon.surgeon$dispatch("-1583538414", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, INoCaptchaComponent.token);
            EventCenter.b().d(EventBean.build(EventType.build("PLACE_ORDER_FAST_PAY_RENDER_SUCCESS", 0), str));
        }
    }
}
