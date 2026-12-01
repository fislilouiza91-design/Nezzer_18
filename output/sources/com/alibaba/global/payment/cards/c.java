package com.alibaba.global.payment.cards;

import androidx.p004lifecycle.f0;
import com.alibaba.arch.i;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.w.library.page.open.fragment.OpenWalletResultFragment;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13111b;

    public /* synthetic */ c(Object obj, int i12) {
        this.f13110a = i12;
        this.f13111b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f13110a) {
            case 0:
                AuthCardPollingResultPageViewModel2.I1((AuthCardPollingResultPageViewModel2) this.f13111b, (i) obj);
                break;
            case 1:
                AIProductDetailFragment.L2((AIProductDetailFragment) this.f13111b, (List) obj);
                break;
            case 2:
                KRHomeFragmentV5.V2((KRHomeFragmentV5) this.f13111b, (Boolean) obj);
                break;
            default:
                OpenWalletResultFragment.o3((OpenWalletResultFragment) this.f13111b, (i) obj);
                break;
        }
    }
}
