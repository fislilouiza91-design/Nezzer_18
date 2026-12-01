package com.aliexpress.android.order.usecase;

import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.open.source.OpenWalletVerifyDataSource;
import kotlin.jvm.internal.Lambda;
import kv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24015a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.c f24016b;

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.internal.Lambda, kv1.p] */
    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f24015a) {
            case 0:
                b.a((Lambda) this.f24016b, businessResult);
                break;
            default:
                OpenWalletVerifyDataSource.g(businessResult, (l) this.f24016b);
                break;
        }
    }
}
