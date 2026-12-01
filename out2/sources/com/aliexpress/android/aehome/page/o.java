package com.aliexpress.android.aehome.page;

import androidx.lifecycle.f0;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class o implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                NewHomeFragment.N2((NewHomeFragment) this.b, (List) obj);
                break;
            case 1:
                AIProductDetailFragment.i3((n70.a) this.b, (Long) obj);
                break;
            case 2:
                KRHomeFragmentV5.h3((KRHomeFragmentV5) this.b, (com.aliexpress.android.home.base.vm.b) obj);
                break;
            default:
                OpenWalletVerifySMSCodeFragment.r3((OpenWalletVerifySMSCodeFragment) this.b, (com.alibaba.arch.i) obj);
                break;
        }
    }
}
