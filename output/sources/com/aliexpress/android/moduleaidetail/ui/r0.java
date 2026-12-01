package com.aliexpress.android.moduleaidetail.ui;

import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.w.library.page.open.fragment.PasswordVerifyFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class r0 implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21807b;

    public /* synthetic */ r0(Object obj, int i12) {
        this.f21806a = i12;
        this.f21807b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f21806a) {
            case 0:
                AIProductDetailFragment.W2((AIProductDetailFragment) this.f21807b, (Long) obj);
                break;
            case 1:
                ((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this.f21807b).s(((Float) obj).floatValue());
                break;
            case 2:
                KRHomeFragmentV5.I2((KRHomeFragmentV5) this.f21807b, (com.aliexpress.android.home.base.vm.d) obj);
                break;
            default:
                PasswordVerifyFragment.n3((PasswordVerifyFragment) this.f21807b, (Integer) obj);
                break;
        }
    }
}
