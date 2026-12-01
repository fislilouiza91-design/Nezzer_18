package com.aliexpress.module.shippingmethod.v2.data;

import com.aliexpress.module.account.AccountInfoFragment;
import com.aliexpress.module.account.service.pojo.AccountGetChangingUrlResult;
import com.aliexpress.service.task.task.BusinessResult;
import uu1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class g implements b61.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f37101b;

    public /* synthetic */ g(Object obj, int i12) {
        this.f37100a = i12;
        this.f37101b = obj;
    }

    @Override // b61.b
    public final void onBusinessResult(BusinessResult businessResult) {
        switch (this.f37100a) {
            case 0:
                ShipTrackingRepository.b((m) this.f37101b, businessResult);
                break;
            default:
                AccountInfoFragment accountInfoFragment = (AccountInfoFragment) this.f37101b;
                accountInfoFragment.getClass();
                if (businessResult.mResultCode == 0) {
                    if (businessResult.getData() instanceof AccountGetChangingUrlResult) {
                        accountInfoFragment.f27879q = (AccountGetChangingUrlResult) businessResult.getData();
                    }
                    accountInfoFragment.f27867e.setClickable(true);
                }
                break;
        }
    }
}
