package com.aliexpress.android.aeaicart.ui.floor;

import android.content.Context;
import android.view.View;
import com.aliexpress.module.cart.anc.biz.components.invalid_title.UniInvalidHeaderVH;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f16815d;

    public /* synthetic */ f(int i12, Object obj, Object obj2, Object obj3) {
        this.f16812a = i12;
        this.f16813b = obj;
        this.f16814c = obj2;
        this.f16815d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f16812a) {
            case 0:
                CartHeaderComponent.VH.a0((CartHeaderComponent.VH) this.f16813b, (Context) this.f16814c, (String) this.f16815d, view);
                break;
            default:
                UniInvalidHeaderVH.VH.X((fm0.a) this.f16813b, (UniInvalidHeaderVH.VH) this.f16814c, (UniInvalidHeaderVH) this.f16815d, view);
                break;
        }
    }
}
