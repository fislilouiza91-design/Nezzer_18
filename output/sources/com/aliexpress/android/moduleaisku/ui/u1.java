package com.aliexpress.android.moduleaisku.ui;

import com.aliexpress.android.order.ahe.widget.AHEAEOrderNoticeWidgetNode;
import com.aliexpress.module.cart.anc.engine.ANCCartEngine;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment$initObserver$3;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class u1 implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22921b;

    public /* synthetic */ u1(Object obj, int i12) {
        this.f22920a = i12;
        this.f22921b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f22920a) {
            case 0:
                AISkuPanelFragment.P2((AISkuPanelFragment) this.f22921b, (com.alibaba.arch.h) obj);
                break;
            case 1:
                ANCCartEngine.g((ANCCartEngine) this.f22921b, (List) obj);
                break;
            case 2:
                OpenSetAddressFragment.p3((OpenSetAddressFragment$initObserver$3) this.f22921b, obj);
                break;
            default:
                AHEAEOrderNoticeWidgetNode.m56renderReach$lambda4$lambda3$lambda2((AHEAEOrderNoticeWidgetNode) this.f22921b, (Boolean) obj);
                break;
        }
    }
}
