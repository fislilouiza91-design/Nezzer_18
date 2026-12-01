package com.aliexpress.android.moduleaidetail.ui;

import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.w.library.page.open.fragment.PasswordVerifyFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class r0 implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AIProductDetailFragment.W2((AIProductDetailFragment) this.b, (Long) obj);
                break;
            case 1:
                ((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this.b).s(((Float) obj).floatValue());
                break;
            case 2:
                KRHomeFragmentV5.I2((KRHomeFragmentV5) this.b, (com.aliexpress.android.home.base.vm.d) obj);
                break;
            default:
                PasswordVerifyFragment.n3((PasswordVerifyFragment) this.b, (Integer) obj);
                break;
        }
    }
}
