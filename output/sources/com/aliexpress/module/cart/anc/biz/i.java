package com.aliexpress.module.cart.anc.biz;

import com.aliexpress.module.cart.anc.biz.components.uni_group_promotion.UniGroupPromotionVH$VH$bindInStickyHeader$1;
import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class i implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28820c;

    public /* synthetic */ i(Object obj, Object obj2, int i12) {
        this.f28818a = i12;
        this.f28819b = obj;
        this.f28820c = obj2;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f28818a) {
            case 0:
                ANCCartChoiceViewModel.R1((ANCCartChoiceViewModel) this.f28819b, (String) this.f28820c, businessResult);
                break;
            default:
                jl0.a.e1((UniGroupPromotionVH$VH$bindInStickyHeader$1) this.f28819b, (jl0.a) this.f28820c, businessResult);
                break;
        }
    }
}
