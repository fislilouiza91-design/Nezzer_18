package com.alibaba.aliexpress.android.search.core.pop.feedback;

import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.android.order.ui.OrderListFragment;
import com.aliexpress.module.widget.widget.AEInteraction2x2NormalWidget;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7132b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f7131a = i10;
        this.f7132b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7131a) {
            case 0:
                FeedbackContainer.m((FeedbackContainer) this.f7132b);
                break;
            case 1:
                com.aliexpress.adc.adapter.prerender.j.b((bs.c) this.f7132b);
                break;
            case 2:
                AISkuPanelFragment.Q2((AISkuPanelFragment) this.f7132b);
                break;
            case 3:
                OrderListFragment.registerExternalRefreshBroadcast.receiver.1.b((OrderListFragment) this.f7132b);
                break;
            case 4:
                com.aliexpress.module.global.payment.result.e.L1((com.aliexpress.module.global.payment.result.e) this.f7132b);
                break;
            case 5:
                ((ea0.b.a) this.f7132b).a();
                break;
            case 6:
                AEInteraction2x2NormalWidget.a((AEInteraction2x2NormalWidget) this.f7132b);
                break;
            default:
                for (Map.Entry entry : ((Map) this.f7132b).entrySet()) {
                    wf.b.f16799b.b((String) entry.getKey(), (String) entry.getValue());
                    wf.b.f16800c.b((String) entry.getKey(), (String) entry.getValue());
                    sf.a.a("push_flow_PushConfig", "saveOrangeConfig: " + ((String) entry.getKey()) + "=" + ((String) entry.getValue()));
                }
                break;
        }
    }
}
