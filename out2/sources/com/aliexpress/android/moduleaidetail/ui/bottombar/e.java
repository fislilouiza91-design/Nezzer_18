package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.aliexpress.android.moduleaisku.ui.AISkuANCQuantityVH;
import com.aliexpress.android.moduleaisku.viewmodel.d2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements androidx.lifecycle.f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                AIDetailBottomBarHelper.i((AIDetailBottomBarHelper) this.b, (androidx.lifecycle.x) this.c, (com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d) obj);
                break;
            default:
                AISkuANCQuantityVH.V((d2) this.b, (AISkuANCQuantityVH) this.c, (String) obj);
                break;
        }
    }
}
