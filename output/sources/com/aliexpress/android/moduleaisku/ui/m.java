package com.aliexpress.android.moduleaisku.ui;

import android.view.View;
import com.aliexpress.module.cart.dynamic_island.data.IslandAtmos;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22829c;

    public /* synthetic */ m(Object obj, Object obj2, int i12) {
        this.f22827a = i12;
        this.f22828b = obj;
        this.f22829c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f22827a) {
            case 0:
                AISkuNPANCBottomBarVHV2.Z(view, (AISkuNPANCBottomBarVHV2) this.f22828b, (i70.c.a) this.f22829c);
                break;
            default:
                vl0.b.w((IslandAtmos) this.f22828b, (vl0.b) this.f22829c, view);
                break;
        }
    }
}
