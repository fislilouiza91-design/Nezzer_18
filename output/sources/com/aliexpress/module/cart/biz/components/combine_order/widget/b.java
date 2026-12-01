package com.aliexpress.module.cart.biz.components.combine_order.widget;

import android.view.View;
import com.aliexpress.component.searchframework.rcmd.detail.combine.DetailStoreCombineRcmdActivityV2;
import com.aliexpress.module.cart.biz.components.uni_productitem.CouponPriceDialog;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginPassFragment;
import com.facebook.login.DeviceAuthDialog;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28983b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f28982a = i12;
        this.f28983b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f28982a) {
            case 0:
                f.a((f) this.f28983b);
                break;
            case 1:
                DeviceAuthDialog this$0 = (DeviceAuthDialog) this.f28983b;
                i.f(this$0, "this$0");
                this$0.G2();
                break;
            case 2:
                DetailStoreCombineRcmdActivityV2.n((DetailStoreCombineRcmdActivityV2) this.f28983b, view);
                break;
            case 3:
                CouponPriceDialog.F2((CouponPriceDialog) this.f28983b, view);
                break;
            case 4:
                SkyReloginPassFragment.O2((SkyReloginPassFragment) this.f28983b);
                break;
            default:
                wg.b.d((wg.b) this.f28983b, view);
                break;
        }
    }
}
