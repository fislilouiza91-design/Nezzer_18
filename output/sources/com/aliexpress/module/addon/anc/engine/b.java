package com.aliexpress.module.addon.anc.engine;

import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class b implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ANCAddOnBaseViewModel f28284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f28285b;

    public /* synthetic */ b(ANCAddOnBaseViewModel aNCAddOnBaseViewModel, String str) {
        this.f28284a = aNCAddOnBaseViewModel;
        this.f28285b = str;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        ANCAddOnBaseViewModel.T0(this.f28284a, this.f28285b, businessResult);
    }
}
