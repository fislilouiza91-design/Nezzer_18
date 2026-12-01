package com.aliexpress.android.order.ui.toolbar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.config.OrderSearchExperiment;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class OrderListToolbarManager$dispatchSearchAction$action$1 extends Lambda implements kv1.a<Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final OrderListToolbarManager$dispatchSearchAction$action$1 INSTANCE = new OrderListToolbarManager$dispatchSearchAction$action$1();

    public OrderListToolbarManager$dispatchSearchAction$action$1() {
        super(0);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Boolean m856invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2075615329") ? (Boolean) iSurgeon.surgeon$dispatch("-2075615329", new Object[]{this}) : Boolean.valueOf(OrderSearchExperiment.a.a());
    }
}
