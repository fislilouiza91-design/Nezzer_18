package com.alibaba.global.payment.ui.viewholder2;

import android.view.View;
import com.alibaba.global.payment.ui.widgets.u1;
import com.aliexpress.android.aeaicart.usecase.CapacityLimitDialogUseCase;
import com.aliexpress.android.moduleaisku.ui.AISkuAddCartToastActivity;
import com.aliexpress.module.home.homev3.view.dialog.HomeBenefitSheetFragment;
import com.aliexpress.module.placeorder.biz.ui.OrderProductListFloatFragment;
import com.aliexpress.sky.user.widgets.PasswordEditText;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13726b;

    public /* synthetic */ j(Object obj, int i12) {
        this.f13725a = i12;
        this.f13726b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f13725a) {
            case 0:
                PaymentBannerViewHolder.e.e((PaymentBannerViewHolder.e) this.f13726b, view);
                break;
            case 1:
                ((u1.a) this.f13726b).f14597j.dismiss();
                break;
            case 2:
                CapacityLimitDialogUseCase.a((LinkedHashMap) this.f13726b, view);
                break;
            case 3:
                AISkuAddCartToastActivity.o((AISkuAddCartToastActivity) this.f13726b, view);
                break;
            case 4:
                OrderProductListFloatFragment.I2((OrderProductListFloatFragment) this.f13726b, view);
                break;
            case 5:
                PasswordEditText.a((PasswordEditText) this.f13726b, view);
                break;
            default:
                HomeBenefitSheetFragment.F2((HomeBenefitSheetFragment) this.f13726b, view);
                break;
        }
    }
}
