package com.aliexpress.android.home.base.debug;

import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.mobile.changephone.ChangePhoneSMSDataSource;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20775b;

    public /* synthetic */ d(Object obj, int i12) {
        this.f20774a = i12;
        this.f20775b = obj;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f20774a) {
            case 0:
                f.b((f.a) this.f20775b, businessResult);
                break;
            case 1:
                ChangePhoneSMSDataSource.h(businessResult, (l) this.f20775b);
                break;
            default:
                qp0.a.a((qp0.a) this.f20775b, businessResult);
                break;
        }
    }
}
