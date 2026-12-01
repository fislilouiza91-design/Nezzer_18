package com.alibaba.aliexpresshd.home.manager;

import com.alibaba.global.verifysdk.sms.SMSOTPVerifyFragment;
import com.aliexpress.w.library.page.open.fragment.NameVerifyFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class k0 implements androidx.p002lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8232b;

    public /* synthetic */ k0(Object obj, int i10) {
        this.f8231a = i10;
        this.f8232b = obj;
    }

    @Override // androidx.p002lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f8231a) {
            case 0:
                o0.v0((o0) this.f8232b, (com.aliexpress.android.home.base.vm.b) obj);
                break;
            case 1:
                SMSOTPVerifyFragment.U2((SMSOTPVerifyFragment) this.f8232b, (Boolean) obj);
                break;
            default:
                NameVerifyFragment.o3((NameVerifyFragment.initObserver.3) this.f8232b, obj);
                break;
        }
    }
}
