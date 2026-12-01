package com.aliexpress.w.library.page.bonus.source;

import com.aliexpress.service.task.task.BusinessResult;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40453b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f40452a = i12;
        this.f40453b = obj;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f40452a) {
            case 0:
                b.g(businessResult, (l) this.f40453b);
                break;
            case 1:
                hk0.c.a((hk0.a) this.f40453b, businessResult);
                break;
            default:
                q70.c.a.n((q70.c.a) this.f40453b, businessResult);
                break;
        }
    }
}
