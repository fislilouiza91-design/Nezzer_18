package com.alibaba.global.payment.ui.viewholder2;

import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class f implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13708b;

    public /* synthetic */ f(Object obj, int i12) {
        this.f13707a = i12;
        this.f13708b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f13707a) {
            case 0:
                PaymentAddCardViewHolder.V((PaymentAddCardViewHolder) this.f13708b, (String) obj);
                break;
            default:
                AIDetailBottomBarHelper.f((AIDetailBottomBarHelper) this.f13708b, (c60.g) obj);
                break;
        }
    }
}
