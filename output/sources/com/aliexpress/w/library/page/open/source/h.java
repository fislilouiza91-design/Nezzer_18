package com.aliexpress.w.library.page.open.source;

import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class h implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40780b;

    public /* synthetic */ h(Object obj, int i12) {
        this.f40779a = i12;
        this.f40780b = obj;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f40779a) {
            case 0:
                OpenWalletStartDataSource.g(businessResult, (kv1.l) this.f40780b);
                break;
            default:
                dt0.a.b((ct0.d) this.f40780b, businessResult);
                break;
        }
    }
}
