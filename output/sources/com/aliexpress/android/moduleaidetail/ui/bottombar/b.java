package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository;
import com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository$requestEmailCode$1$1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21116b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f21115a = i12;
        this.f21116b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f21115a) {
            case 0:
                AIDetailBottomBarHelper.k((AIDetailBottomBarHelper) this.f21116b, (String) obj);
                break;
            default:
                OpenWalletVerifyEmailRepository.h((OpenWalletVerifyEmailRepository$requestEmailCode$1$1) this.f21116b, obj);
                break;
        }
    }
}
