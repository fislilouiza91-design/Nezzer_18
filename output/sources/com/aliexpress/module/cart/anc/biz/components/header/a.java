package com.aliexpress.module.cart.anc.biz.components.header;

import android.content.Context;
import android.view.View;
import com.aliexpress.module.cart.widget.n;
import com.aliexpress.module.cart.widget.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28648c;

    public /* synthetic */ a(Object obj, Object obj2, int i12) {
        this.f28646a = i12;
        this.f28647b = obj;
        this.f28648c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f28646a) {
            case 0:
                UniHeaderVH.VH.f0((Context) this.f28647b, (UniHeaderVH) this.f28648c, view);
                break;
            default:
                n.r((n) this.f28647b, (r.a) this.f28648c, view);
                break;
        }
    }
}
