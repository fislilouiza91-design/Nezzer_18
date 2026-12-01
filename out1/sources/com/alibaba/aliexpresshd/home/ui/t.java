package com.alibaba.aliexpresshd.home.ui;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.fragments.BasePaymentFragment2;
import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.w.library.page.open.rep.OpenWalletVerifyCodeRepository;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class t implements androidx.p002lifecycle.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8552b;

    public /* synthetic */ t(Object obj, int i10) {
        this.f8551a = i10;
        this.f8552b = obj;
    }

    @Override // androidx.p002lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f8551a) {
            case 0:
                MainActivity.U((MainActivity) this.f8552b, (Boolean) obj);
                break;
            case 1:
                BasePaymentFragment2.E2((BasePaymentFragment2) this.f8552b, (com.alibaba.arch.i) obj);
                break;
            case 2:
                AIDetailBottomBarHelper.q((AIDetailBottomBarHelper) this.f8552b, (String) obj);
                break;
            case 3:
                AIProductDetailViewModel.N0((AIProductDetailViewModel.findSimilarChipVisible.1.recompute.1) this.f8552b, (JSONObject) obj);
                break;
            default:
                OpenWalletVerifyCodeRepository.b((OpenWalletVerifyCodeRepository.requestSmsCode.1.1) this.f8552b, obj);
                break;
        }
    }
}
