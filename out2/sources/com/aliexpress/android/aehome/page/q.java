package com.aliexpress.android.aehome.page;

import androidx.lifecycle.f0;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class q implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                NewHomeFragment.P2((NewHomeFragment) this.b, (com.aliexpress.android.home.base.vm.b) obj);
                break;
            case 1:
                com.aliexpress.android.moduleaidetail.ui.toolbar.c.d((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this.b, (Integer) obj);
                break;
            case 2:
                KRHomeFragmentV5.i3((KRHomeFragmentV5) this.b, (Boolean) obj);
                break;
            default:
                OpenWalletVerifySMSCodeFragment.o3((OpenWalletVerifySMSCodeFragment) this.b, (com.alibaba.arch.i) obj);
                break;
        }
    }
}
