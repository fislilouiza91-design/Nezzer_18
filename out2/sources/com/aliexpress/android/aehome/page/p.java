package com.aliexpress.android.aehome.page;

import androidx.lifecycle.f0;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.moduleaidetail.types.toolbar.ToolbarState;
import com.aliexpress.module.global.payment.second.AEPaymentSecondFragment2;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.w.library.page.open.fragment.OpenWalletVerifySMSCodeFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class p implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                NewHomeFragment.H2((NewHomeFragment) this.b, (com.aliexpress.android.home.base.vm.b) obj);
                break;
            case 1:
                ((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this.b).i((ToolbarState) obj);
                break;
            case 2:
                AEPaymentSecondFragment2.G3((AEPaymentSecondFragment2) this.b, (JSONObject) obj);
                break;
            case 3:
                KRHomeFragmentV5.l3((KRHomeFragmentV5) this.b, (com.aliexpress.android.home.base.vm.b) obj);
                break;
            default:
                OpenWalletVerifySMSCodeFragment.q3((OpenWalletVerifySMSCodeFragment) this.b, (com.alibaba.arch.h) obj);
                break;
        }
    }
}
