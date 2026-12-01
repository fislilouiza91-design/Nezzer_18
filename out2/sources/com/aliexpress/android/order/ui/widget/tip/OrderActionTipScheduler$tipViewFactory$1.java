package com.aliexpress.android.order.ui.widget.tip;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/aliexpress/android/order/ui/widget/tip/OrderActionTipView;", "it", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class OrderActionTipScheduler$tipViewFactory$1 extends Lambda implements l<Context, OrderActionTipView> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final OrderActionTipScheduler$tipViewFactory$1 INSTANCE = new OrderActionTipScheduler$tipViewFactory$1();

    public OrderActionTipScheduler$tipViewFactory$1() {
        super(1);
    }

    @NotNull
    public final OrderActionTipView invoke(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1979216517")) {
            return (OrderActionTipView) iSurgeon.surgeon$dispatch("1979216517", new Object[]{this, context});
        }
        i.f(context, "it");
        return new OrderActionTipView(context);
    }
}
