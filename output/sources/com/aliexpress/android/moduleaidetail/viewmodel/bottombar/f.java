package com.aliexpress.android.moduleaidetail.viewmodel.bottombar;

import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.open.source.ChangeAutoPayCardDataSource;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f22194b;

    public /* synthetic */ f(int i12, l lVar) {
        this.f22193a = i12;
        this.f22194b = lVar;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f22193a) {
            case 0:
                BuyNowExecutor.b((BuyNowExecutor$tryFollowStoreForOneDollarTrial$1) this.f22194b, businessResult);
                break;
            default:
                ChangeAutoPayCardDataSource.g(businessResult, this.f22194b);
                break;
        }
    }
}
