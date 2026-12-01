package com.aliexpress.android.moduleaisku.util.event.ahe;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/moduleaisku/util/event/ahe/AISkuAHEDetailOpenUrlEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuAHEDetailOpenUrlEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_DETAILOPENURL = -7097622261779691963L;

    @NotNull
    public static final String GO_TO_COUPON_PANEL = "toDiscountCouponPanel";
    public static final int GO_TO_COUPON_PANEL_ID = 821;

    @NotNull
    public static final String GO_TO_H5_PANEL = "toH5Panel";
    public static final int GO_TO_H5_PANEL_ID = 820;

    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1002007150")) {
            iSurgeon.surgeon$dispatch("-1002007150", new Object[]{this, event, args, runtimeContext});
            return;
        }
        if (args != null) {
            try {
                Object obj = args[2];
                if (obj != null && (string = obj.toString()) != null && Boolean.parseBoolean(string) && args[1] != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Object obj2 = args[0];
                    linkedHashMap.put("productId", obj2 != null ? obj2.toString() : null);
                    linkedHashMap.put(DialogData.ActionBtn.ACTION_URL, args[1].toString());
                    Object obj3 = args[3];
                    if (obj3 != null) {
                        linkedHashMap.put("title", obj3.toString());
                    }
                    Object obj4 = args[5];
                    if (obj4 != null) {
                        linkedHashMap.put("discountExt", obj4.toString());
                    }
                    if (!i.a(args[4], "detail")) {
                        EventCenter.b().d(EventBean.build(EventType.build("toDiscountCouponPanel", 821), linkedHashMap));
                    }
                    if (i.a(args[4], "detail")) {
                        EventCenter.b().d(EventBean.build(EventType.build("toH5Panel", 820), linkedHashMap));
                    }
                }
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return;
            }
        }
        Result.constructor-impl(l.a);
    }
}
