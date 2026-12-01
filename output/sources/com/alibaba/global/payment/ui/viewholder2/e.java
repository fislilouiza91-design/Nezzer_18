package com.alibaba.global.payment.ui.viewholder2;

import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;
import com.aliexpress.module.cart.anc.biz.ANCCartChoiceBarImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class e implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13704b;

    public /* synthetic */ e(Object obj, int i12) {
        this.f13703a = i12;
        this.f13704b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f13703a) {
            case 0:
                PaymentAddCardViewHolder.Y((PaymentAddCardViewHolder) this.f13704b, (String) obj);
                break;
            case 1:
                AIDetailBottomBarHelper.m((AIDetailBottomBarHelper) this.f13704b, (com.alibaba.arch.i) obj);
                break;
            default:
                ANCCartChoiceBarImpl.g((ANCCartChoiceBarImpl) this.f13704b, (String) obj);
                break;
        }
    }
}
