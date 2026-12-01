package com.aliexpress.android.order.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/aliexpress/android/order/ui/OrderDetailFragment$registerExternalRefreshBroadcast$receiver$1", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lkotlin/l;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderDetailFragment$registerExternalRefreshBroadcast$receiver$1 extends BroadcastReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ OrderDetailFragment this$0;

    public OrderDetailFragment$registerExternalRefreshBroadcast$receiver$1(OrderDetailFragment orderDetailFragment) {
        this.this$0 = orderDetailFragment;
    }

    public static void a(OrderDetailFragment orderDetailFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2109834638")) {
            iSurgeon.surgeon$dispatch("2109834638", new Object[]{orderDetailFragment});
            return;
        }
        kotlin.jvm.internal.i.f(orderDetailFragment, "this$0");
        if (orderDetailFragment.isAdded()) {
            orderDetailFragment.M2().p1();
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543257848")) {
            iSurgeon.surgeon$dispatch("543257848", new Object[]{this, context, intent});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(intent, "intent");
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        if (!(action.equals("EditAddressRefresh") ? true : action.equals("NewOrderDetailRefresh"))) {
            this.this$0.M2().W0(action);
            return;
        }
        View view = this.this$0.getView();
        if (view != null) {
            view.postDelayed(new l(this.this$0, i), 2000L);
        }
    }
}
