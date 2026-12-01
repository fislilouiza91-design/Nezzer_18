package com.aliexpress.android.moduleaisku.ui.component.propview.flat;

import android.view.View;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.w.library.page.bonus.fragment.BaseBonusListFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22675c;

    public /* synthetic */ b(Object obj, Object obj2, int i12) {
        this.f22673a = i12;
        this.f22674b = obj;
        this.f22675c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f22673a) {
            case 0:
                AISkuFlatStyleSkuItemAdapter.ImageViewHolder.X(view, (GalaxySKUPropertyValue) this.f22674b, (AISkuFlatStyleSkuItemAdapter) this.f22675c);
                break;
            default:
                BaseBonusListFragment.J2((BaseBonusListFragment) this.f22674b, (String) this.f22675c, view);
                break;
        }
    }
}
