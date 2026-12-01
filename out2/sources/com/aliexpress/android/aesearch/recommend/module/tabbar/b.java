package com.aliexpress.android.aesearch.recommend.module.tabbar;

import android.view.View;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaidetail.ui.AIDetailAHEAdapterDelegate;
import com.aliexpress.android.moduleaidetail.ui.headerimage.DescSummaryPageView;
import com.aliexpress.module.cart.anc.biz.components.uni_productitem.OptUniProductItemVH;
import com.aliexpress.sky.user.PasskeyDebugToolActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                a.b.S((a.b) this.b, view);
                break;
            case 1:
                AIDetailAHEAdapterDelegate.AIDetailAHEHolder.r0((IGalaxyComponent) this.b, view);
                break;
            case 2:
                DescSummaryPageView.a((DescSummaryPageView) this.b, view);
                break;
            case 3:
                OptUniProductItemVH.VH.j0((com.aliexpress.module.cart.biz.components.uni_productitem.a) this.b, view);
                break;
            case 4:
                PasskeyDebugToolActivity.q((PasskeyDebugToolActivity) this.b, view);
                break;
            default:
                zk0.d.a((zk0.d) this.b, view);
                break;
        }
    }
}
