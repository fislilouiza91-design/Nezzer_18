package com.aliexpress.w.library.page.open.source;

import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class f implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40776b;

    public /* synthetic */ f(Object obj, int i12) {
        this.f40775a = i12;
        this.f40776b = obj;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f40775a) {
            case 0:
                OpenWalletCPFDataSource.g(businessResult, (kv1.l) this.f40776b);
                break;
            default:
                dt0.a.a((ct0.b) this.f40776b, businessResult);
                break;
        }
    }
}
