package com.aliexpress.android.moduleaisku.ui;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.view.AISkuCountrySizeTypeFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class n implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22835c;

    public /* synthetic */ n(Object obj, Object obj2, int i12) {
        this.f22833a = i12;
        this.f22834b = obj;
        this.f22835c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f22833a) {
            case 0:
                AISkuNPANCBottomBarVHV2.f0(view, (AISkuNPANCBottomBarVHV2) this.f22834b, (i70.c.a) this.f22835c);
                break;
            default:
                AISkuCountrySizeTypeFragment.d.p((AISkuCountrySizeTypeFragment) this.f22834b, (AISkuCountrySizeTypeFragment.CountryListItem) this.f22835c, view);
                break;
        }
    }
}
