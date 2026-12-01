package com.aliexpress.android.moduleaisku.ui;

import android.content.Context;
import android.view.View;
import com.aliexpress.module.addon.anc.biz.components.search.ANCSearchVH;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class o implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22848c;

    public /* synthetic */ o(Object obj, Object obj2, int i12) {
        this.f22846a = i12;
        this.f22847b = obj;
        this.f22848c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f22846a) {
            case 0:
                AISkuNPANCBottomBarVHV2.b0(view, (AISkuNPANCBottomBarVHV2) this.f22847b, (i70.c.a) this.f22848c);
                break;
            default:
                ANCSearchVH.VH.U((Context) this.f22847b, (ANCSearchVH) this.f22848c, view);
                break;
        }
    }
}
