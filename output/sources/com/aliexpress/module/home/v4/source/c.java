package com.aliexpress.module.home.v4.source;

import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.rebind.rep.RebindPhoneRepository$ds4SMSCode$1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class c implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31847b;

    public /* synthetic */ c(Object obj, int i12) {
        this.f31846a = i12;
        this.f31847b = obj;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f31846a) {
            case 0:
                d.a((d) this.f31847b, businessResult);
                break;
            default:
                RebindPhoneRepository$ds4SMSCode$1.g(businessResult, (kv1.l) this.f31847b);
                break;
        }
    }
}
