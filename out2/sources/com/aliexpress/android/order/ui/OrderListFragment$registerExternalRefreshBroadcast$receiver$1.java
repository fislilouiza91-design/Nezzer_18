package com.aliexpress.android.order.ui;

import android.content.BroadcastReceiver;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/aliexpress/android/order/ui/OrderListFragment$registerExternalRefreshBroadcast$receiver$1", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lkotlin/l;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderListFragment$registerExternalRefreshBroadcast$receiver$1 extends BroadcastReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ OrderListFragment this$0;

    public OrderListFragment$registerExternalRefreshBroadcast$receiver$1(OrderListFragment orderListFragment) {
        this.this$0 = orderListFragment;
    }

    public static void a(OrderListFragment orderListFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1455803847")) {
            iSurgeon.surgeon$dispatch("-1455803847", new Object[]{orderListFragment, str});
            return;
        }
        kotlin.jvm.internal.i.f(orderListFragment, "this$0");
        if (orderListFragment.isAdded()) {
            orderListFragment.P2().Z0(str);
        }
    }

    public static void b(OrderListFragment orderListFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1930576110")) {
            iSurgeon.surgeon$dispatch("1930576110", new Object[]{orderListFragment});
            return;
        }
        kotlin.jvm.internal.i.f(orderListFragment, "this$0");
        if (orderListFragment.isAdded()) {
            orderListFragment.P2().B1();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007a, code lost:
    
        if (r6.equals("refreshOrderList") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
    
        if (r6.equals("LeaveFeedbackSuccess") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
    
        if (r5.this$0.isAdded() == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0097, code lost:
    
        r5.this$0.P2().B1();
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onReceive(@org.jetbrains.annotations.NotNull android.content.Context r6, @org.jetbrains.annotations.NotNull android.content.Intent r7) {
        /*
            r5 = this;
            r0 = 0
            r1 = 3
            com.alibaba.surgeon.bridge.ISurgeon r2 = com.aliexpress.android.order.ui.OrderListFragment$registerExternalRefreshBroadcast$receiver$1.$surgeonFlag
            java.lang.String r3 = "1247494923"
            boolean r4 = com.alibaba.surgeon.instrument.InstrumentAPI.support(r2, r3)
            if (r4 == 0) goto L1a
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r5
            r0 = 1
            r1[r0] = r6
            r6 = 2
            r1[r6] = r7
            r2.surgeon$dispatch(r3, r1)
            return
        L1a:
            java.lang.String r2 = "context"
            kotlin.jvm.internal.i.f(r6, r2)
            java.lang.String r6 = "intent"
            kotlin.jvm.internal.i.f(r7, r6)
            java.lang.String r6 = r7.getAction()
            if (r6 != 0) goto L2e
            goto La0
        L2e:
            int r7 = r6.hashCode()
            switch(r7) {
                case -1629727449: goto L7d;
                case -1526929295: goto L73;
                case -680423151: goto L55;
                case 1073039932: goto L36;
                default: goto L35;
            }
        L35:
            goto L85
        L36:
            java.lang.String r7 = "NewOrderDetailRefresh"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L40
            goto L85
        L40:
            com.aliexpress.android.order.ui.OrderListFragment r7 = r5.this$0
            android.view.View r7 = r7.getView()
            if (r7 == 0) goto La0
            com.aliexpress.android.order.ui.OrderListFragment r1 = r5.this$0
            com.aliexpress.android.order.ui.w r2 = new com.aliexpress.android.order.ui.w
            r2.<init>()
            r0 = 3000(0xbb8, double:1.482E-320)
            r7.postDelayed(r2, r0)
            return
        L55:
            java.lang.String r7 = "EditAddressRefresh"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L5e
            goto L85
        L5e:
            com.aliexpress.android.order.ui.OrderListFragment r6 = r5.this$0
            android.view.View r6 = r6.getView()
            if (r6 == 0) goto La0
            com.aliexpress.android.order.ui.OrderListFragment r7 = r5.this$0
            com.alibaba.aliexpress.android.search.core.pop.feedback.g r0 = new com.alibaba.aliexpress.android.search.core.pop.feedback.g
            r0.<init>(r7, r1)
            r1 = 2000(0x7d0, double:9.88E-321)
            r6.postDelayed(r0, r1)
            return
        L73:
            java.lang.String r7 = "refreshOrderList"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L8f
            goto L85
        L7d:
            java.lang.String r7 = "LeaveFeedbackSuccess"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L8f
        L85:
            com.aliexpress.android.order.ui.OrderListFragment r7 = r5.this$0
            com.aliexpress.android.order.viewmodel.OrderListPageViewModel r7 = r7.P2()
            r7.Z0(r6)
            return
        L8f:
            com.aliexpress.android.order.ui.OrderListFragment r6 = r5.this$0
            boolean r6 = r6.isAdded()
            if (r6 == 0) goto La0
            com.aliexpress.android.order.ui.OrderListFragment r6 = r5.this$0
            com.aliexpress.android.order.viewmodel.OrderListPageViewModel r6 = r6.P2()
            r6.B1()
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.android.order.ui.OrderListFragment$registerExternalRefreshBroadcast$receiver$1.onReceive(android.content.Context, android.content.Intent):void");
    }
}
