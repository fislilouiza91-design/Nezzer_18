package com.aliexpress.android.aehome.page;

import androidx.p004lifecycle.f0;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.moduleaidetail.types.toolbar.ToolbarState;
import com.aliexpress.module.global.payment.second.AEPaymentSecondFragment2;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class p implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18083b;

    public /* synthetic */ p(Object obj, int i12) {
        this.f18082a = i12;
        this.f18083b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f18082a) {
            case 0:
                NewHomeFragment.H2((NewHomeFragment) this.f18083b, (com.aliexpress.android.home.base.vm.b) obj);
                break;
            case 1:
                ((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this.f18083b).i((ToolbarState) obj);
                break;
            case 2:
                AEPaymentSecondFragment2.G3((AEPaymentSecondFragment2) this.f18083b, (JSONObject) obj);
                break;
            case 3:
                KRHomeFragmentV5.l3((KRHomeFragmentV5) this.f18083b, (com.aliexpress.android.home.base.vm.b) obj);
                break;
            default:
                OpenWalletVerifySMSCodeFragment.q3((OpenWalletVerifySMSCodeFragment) this.f18083b, (com.alibaba.arch.h) obj);
                break;
        }
    }
}
