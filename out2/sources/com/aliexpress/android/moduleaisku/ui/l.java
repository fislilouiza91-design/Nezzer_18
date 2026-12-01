package com.aliexpress.android.moduleaisku.ui;

import android.view.View;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.util.DebugInfoHelper;
import com.aliexpress.android.placeorder.ui.floors.pickup.PickUpHolder;
import com.aliexpress.w.library.page.home.bean.CreditCardOperations;
import com.aliexpress.w.library.page.home.component.card2.CardViewHolder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class l implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                AISkuNPANCBottomBarVHV2.k0(view, (AISkuNPANCBottomBarVHV2) this.b, (i70.c.a) this.c);
                break;
            case 1:
                CardViewHolder.V((CardViewHolder.onBindImpl.1.onBottomItemCLick.1) this.b, (CreditCardOperations) this.c, view);
                break;
            case 2:
                PickUpHolder.S((PickUpHolder) this.b, (String) this.c, view);
                break;
            default:
                DebugInfoHelper.a((DebugInfoHelper) this.b, (AHERootView) this.c, view);
                break;
        }
    }
}
