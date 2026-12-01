package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository;
import com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository$verifyEmailCode$1$1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21121b;

    public /* synthetic */ c(Object obj, int i12) {
        this.f21120a = i12;
        this.f21121b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f21120a) {
            case 0:
                AIDetailBottomBarHelper.p((AIDetailBottomBarHelper) this.f21121b, (Integer) obj);
                break;
            default:
                OpenWalletVerifyEmailRepository.g((OpenWalletVerifyEmailRepository$verifyEmailCode$1$1) this.f21121b, obj);
                break;
        }
    }
}
