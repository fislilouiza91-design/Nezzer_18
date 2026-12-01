package com.aliexpress.android.aehome.page;

import androidx.p004lifecycle.f0;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class q implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18104b;

    public /* synthetic */ q(Object obj, int i12) {
        this.f18103a = i12;
        this.f18104b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f18103a) {
            case 0:
                NewHomeFragment.P2((NewHomeFragment) this.f18104b, (com.aliexpress.android.home.base.vm.b) obj);
                break;
            case 1:
                com.aliexpress.android.moduleaidetail.ui.toolbar.c.d((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this.f18104b, (Integer) obj);
                break;
            case 2:
                KRHomeFragmentV5.i3((KRHomeFragmentV5) this.f18104b, (Boolean) obj);
                break;
            default:
                OpenWalletVerifySMSCodeFragment.o3((OpenWalletVerifySMSCodeFragment) this.f18104b, (com.alibaba.arch.i) obj);
                break;
        }
    }
}
