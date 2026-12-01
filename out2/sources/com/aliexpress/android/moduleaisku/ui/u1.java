package com.aliexpress.android.moduleaisku.ui;

import com.aliexpress.android.order.ahe.widget.AHEAEOrderNoticeWidgetNode;
import com.aliexpress.module.cart.anc.engine.ANCCartEngine;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class u1 implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AISkuPanelFragment.P2((AISkuPanelFragment) this.b, (com.alibaba.arch.h) obj);
                break;
            case 1:
                ANCCartEngine.g((ANCCartEngine) this.b, (List) obj);
                break;
            case 2:
                OpenSetAddressFragment.p3((OpenSetAddressFragment.initObserver.3) this.b, obj);
                break;
            default:
                AHEAEOrderNoticeWidgetNode.m833renderReach$lambda4$lambda3$lambda2((AHEAEOrderNoticeWidgetNode) this.b, (Boolean) obj);
                break;
        }
    }
}
