package com.aliexpress.android.aesearch.common.ahe.handler;

import android.net.Uri;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.aliexpress.adc.module.navi.AdcUrlNavConfig;
import com.aliexpress.module.cart.impl.CartChoiceBarView;
import com.aliexpress.module.cart.impl.ChoiceBarBean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AHEAeSearchDispatchEventHandler.m373handleAddWishListPro$lambda4$lambda3((AHEAeSearchDispatchEventHandler) this.b, (AHERuntimeContext) this.c);
                break;
            case 1:
                AdcUrlNavConfig.a((Uri) this.b, (Uri) this.c);
                break;
            default:
                CartChoiceBarView.e((CartChoiceBarView) this.b, (ChoiceBarBean) this.c);
                break;
        }
    }
}
