package com.aliexpress.android.order.usecase;

import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.open.source.OpenWalletVerifyDataSource;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements b61.b {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ kotlin.c b;

    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.a) {
            case 0:
                b.a(this.b, businessResult);
                break;
            default:
                OpenWalletVerifyDataSource.g(businessResult, this.b);
                break;
        }
    }
}
