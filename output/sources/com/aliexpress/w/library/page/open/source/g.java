package com.aliexpress.w.library.page.open.source;

import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class g implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40778b;

    public /* synthetic */ g(Object obj, int i12) {
        this.f40777a = i12;
        this.f40778b = obj;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f40777a) {
            case 0:
                OpenWalletResultDataSource.g(businessResult, (kv1.l) this.f40778b);
                break;
            default:
                dt0.a.c((ct0.a) this.f40778b, businessResult);
                break;
        }
    }
}
