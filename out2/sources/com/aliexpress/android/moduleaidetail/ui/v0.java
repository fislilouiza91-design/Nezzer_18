package com.aliexpress.android.moduleaidetail.ui;

import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.module.myae.MyProfileFragment;
import com.aliexpress.w.library.page.open.rep.OpenWalletBindPhoneRepository;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class v0 implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AIProductDetailFragment.G2((AIProductDetailFragment) this.b, (a60.e) obj);
                break;
            case 1:
                KRHomeFragmentV5.c3((KRHomeFragmentV5) this.b, (String) obj);
                break;
            case 2:
                MyProfileFragment.I2((MyProfileFragment.onCreateView.1) this.b, obj);
                break;
            case 3:
                OpenWalletBindPhoneRepository.a((OpenWalletBindPhoneRepository.bindPhone.1.1) this.b, obj);
                break;
            default:
                pt.e.n((pt.e) this.b, (pt.e.c) obj);
                break;
        }
    }
}
