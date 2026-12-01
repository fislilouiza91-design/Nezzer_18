package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.shipping.AICardShippingProvider;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16627c;

    public /* synthetic */ e0(Object obj, Object obj2, int i12) {
        this.f16625a = i12;
        this.f16626b = obj;
        this.f16627c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f16625a) {
            case 0:
                g0.G2((LinkedHashMap) this.f16626b, (g0) this.f16627c, view);
                break;
            default:
                AICardShippingProvider.AICardShippingHolder.Y((com.aliexpress.android.moduleaidetail.ui.shipping.e) this.f16626b, (AICardShippingProvider.AICardShippingHolder) this.f16627c, view);
                break;
        }
    }
}
