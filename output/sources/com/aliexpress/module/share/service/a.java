package com.aliexpress.module.share.service;

import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.rebind.rep.RebindPhoneDataSource;
import java.util.HashMap;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35296b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f35295a = i12;
        this.f35296b = obj;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f35295a) {
            case 0:
                ShareServiceImpl.lambda$shareActivityReport$1((HashMap) this.f35296b, businessResult);
                break;
            default:
                RebindPhoneDataSource.g(businessResult, (l) this.f35296b);
                break;
        }
    }
}
