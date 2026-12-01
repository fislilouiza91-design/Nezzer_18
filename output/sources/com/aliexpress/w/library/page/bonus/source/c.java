package com.aliexpress.w.library.page.bonus.source;

import com.aliexpress.service.task.task.BusinessResult;
import kv1.l;
import q70.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class c implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40456b;

    public /* synthetic */ c(Object obj, int i12) {
        this.f40455a = i12;
        this.f40456b = obj;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f40455a) {
            case 0:
                BonusListDataSource.g(businessResult, (l) this.f40456b);
                break;
            default:
                h.a.n((h.a) this.f40456b, businessResult);
                break;
        }
    }
}
