package com.aliexpress.android.moduleaisku.ui;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.view.AISkuCountrySizeTypeFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class n implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                AISkuNPANCBottomBarVHV2.f0(view, (AISkuNPANCBottomBarVHV2) this.b, (i70.c.a) this.c);
                break;
            default:
                AISkuCountrySizeTypeFragment.d.p((AISkuCountrySizeTypeFragment) this.b, (AISkuCountrySizeTypeFragment.CountryListItem) this.c, view);
                break;
        }
    }
}
