package com.aliexpress.android.moduleaidetail.ui;

import com.aliexpress.module.addon.anc.ANCAddOnFragment;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.w.library.page.open.fragment.PasswordVerifyFragment;
import com.aliexpress.w.library.page.open.vm.SimpleViewModel;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class t0 implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AIProductDetailFragment.X2((AIProductDetailFragment) this.b, (Long) obj);
                break;
            case 1:
                com.aliexpress.android.moduleaidetail.ui.toolbar.c.g((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this.b, (Float) obj);
                break;
            case 2:
                KRHomeFragmentV5.f3((KRHomeFragmentV5) this.b, (List) obj);
                break;
            case 3:
                PasswordVerifyFragment.o3((PasswordVerifyFragment) this.b, (SimpleViewModel.a) obj);
                break;
            default:
                ANCAddOnFragment.E2((ANCAddOnFragment) this.b, (Integer) obj);
                break;
        }
    }
}
