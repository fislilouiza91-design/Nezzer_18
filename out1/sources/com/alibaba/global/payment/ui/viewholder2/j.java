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
    public final /* synthetic */ int f11608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11609b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f11608a = i10;
        this.f11609b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f11608a) {
            case 0:
                PaymentBannerViewHolder.e.e((PaymentBannerViewHolder.e) this.f11609b, view);
                break;
            case 1:
                ((u1.a) this.f11609b).f12480j.dismiss();
                break;
            case 2:
                CapacityLimitDialogUseCase.a((LinkedHashMap) this.f11609b, view);
                break;
            case 3:
                AISkuAddCartToastActivity.o((AISkuAddCartToastActivity) this.f11609b, view);
                break;
            case 4:
                OrderProductListFloatFragment.I2((OrderProductListFloatFragment) this.f11609b, view);
                break;
            case 5:
                PasswordEditText.a((PasswordEditText) this.f11609b, view);
                break;
            default:
                HomeBenefitSheetFragment.F2((HomeBenefitSheetFragment) this.f11609b, view);
                break;
        }
    }
}
