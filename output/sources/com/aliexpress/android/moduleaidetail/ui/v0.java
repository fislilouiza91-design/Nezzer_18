package com.aliexpress.android.moduleaidetail.ui;

import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.module.myae.MyProfileFragment;
import com.aliexpress.w.library.page.open.rep.OpenWalletBindPhoneRepository;
import com.aliexpress.w.library.page.open.rep.OpenWalletBindPhoneRepository$bindPhone$1$1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class v0 implements androidx.p004lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22031b;

    public /* synthetic */ v0(Object obj, int i12) {
        this.f22030a = i12;
        this.f22031b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f22030a) {
            case 0:
                AIProductDetailFragment.G2((AIProductDetailFragment) this.f22031b, (a60.e) obj);
                break;
            case 1:
                KRHomeFragmentV5.c3((KRHomeFragmentV5) this.f22031b, (String) obj);
                break;
            case 2:
                MyProfileFragment.I2((MyProfileFragment.AnonymousClass1) this.f22031b, obj);
                break;
            case 3:
                OpenWalletBindPhoneRepository.a((OpenWalletBindPhoneRepository$bindPhone$1$1) this.f22031b, obj);
                break;
            default:
                pt.e.n((pt.e) this.f22031b, (pt.e.c) obj);
                break;
        }
    }
}
