package com.aliexpress.android.moduleaisku.ui.component.propview.horizontal;

import android.view.View;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.module.cart.dynamic_island.data.IslandAtmos;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class i implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22774c;

    public /* synthetic */ i(Object obj, Object obj2, int i12) {
        this.f22772a = i12;
        this.f22773b = obj;
        this.f22774c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f22772a) {
            case 0:
                h.b.W((h) this.f22773b, (GalaxySKUPropertyValue) this.f22774c, view);
                break;
            default:
                vl0.a.S2((IslandAtmos) this.f22773b, (vl0.a) this.f22774c, view);
                break;
        }
    }
}
