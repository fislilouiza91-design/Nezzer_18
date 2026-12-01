package com.aliexpress.w.library.page.home.source;

import com.aliexpress.service.task.task.BusinessResult;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class b implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f40574c;

    public /* synthetic */ b(Object obj, Object obj2, int i12) {
        this.f40572a = i12;
        this.f40573b = obj;
        this.f40574c = obj2;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f40572a) {
            case 0:
                WalletHomeBonusDataSource.f((l) this.f40573b, (WalletHomeBonusDataSource) this.f40574c, businessResult);
                break;
            default:
                qi0.b.a((qi0.b) this.f40573b, (qi0.b.a) this.f40574c, businessResult);
                break;
        }
    }
}
