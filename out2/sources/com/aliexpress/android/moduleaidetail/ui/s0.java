package com.aliexpress.android.moduleaidetail.ui;

import com.aliexpress.android.placeorder.types.ordertotal.DialogData;
import com.aliexpress.android.placeorder.ui.floors.ordertotal.OrderTotalHolder;
import com.aliexpress.module.addon.anc.ANCAddOnFragment;
import com.aliexpress.module.cart.engine.data.RenderData;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.fragment.PasswordVerifyFragment;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class s0 implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AIProductDetailFragment.U2((AIProductDetailFragment) this.b, (Pair) obj);
                break;
            case 1:
                ((com.aliexpress.android.moduleaidetail.ui.toolbar.c) this.b).y(((Float) obj).floatValue());
                break;
            case 2:
                PasswordVerifyFragment.r3((PasswordVerifyFragment) this.b, (OpenWalletData) obj);
                break;
            case 3:
                ANCAddOnFragment.H2((ANCAddOnFragment) this.b, (RenderData.PageConfig) obj);
                break;
            default:
                OrderTotalHolder.U((OrderTotalHolder) this.b, (DialogData) obj);
                break;
        }
    }
}
