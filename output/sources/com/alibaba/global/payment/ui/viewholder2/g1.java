package com.alibaba.global.payment.ui.viewholder2;

import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.aliexpress.w.library.page.open.OpenWalletActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class g1 implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13714b;

    public /* synthetic */ g1(Object obj, int i12) {
        this.f13713a = i12;
        this.f13714b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f13713a) {
            case 0:
                RecommendItemViewHolder.V((RecommendItemViewHolder) this.f13714b, (RadioItem) obj);
                break;
            case 1:
                com.aliexpress.android.moduleaidetail.ui.event.k.a((com.aliexpress.android.moduleaidetail.ui.event.k) this.f13714b, (Boolean) obj);
                break;
            default:
                OpenWalletActivity.p((OpenWalletActivity) this.f13714b, (com.alibaba.arch.i) obj);
                break;
        }
    }
}
