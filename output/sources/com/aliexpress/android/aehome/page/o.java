package com.aliexpress.android.aehome.page;

import androidx.p004lifecycle.f0;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class o implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18081b;

    public /* synthetic */ o(Object obj, int i12) {
        this.f18080a = i12;
        this.f18081b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f18080a) {
            case 0:
                NewHomeFragment.N2((NewHomeFragment) this.f18081b, (List) obj);
                break;
            case 1:
                AIProductDetailFragment.i3((n70.a) this.f18081b, (Long) obj);
                break;
            case 2:
                KRHomeFragmentV5.h3((KRHomeFragmentV5) this.f18081b, (com.aliexpress.android.home.base.vm.b) obj);
                break;
            default:
                OpenWalletVerifySMSCodeFragment.r3((OpenWalletVerifySMSCodeFragment) this.f18081b, (com.alibaba.arch.i) obj);
                break;
        }
    }
}
