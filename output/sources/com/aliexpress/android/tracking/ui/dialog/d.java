package com.aliexpress.android.tracking.ui.dialog;

import android.content.Context;
import android.view.View;
import com.aliexpress.android.tracking.types.tracking.model.CarrierInfoItem;
import com.aliexpress.module.addon.anc.biz.components.header.ANCHeaderVH;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24938c;

    public /* synthetic */ d(Object obj, Object obj2, int i12) {
        this.f24936a = i12;
        this.f24937b = obj;
        this.f24938c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f24936a) {
            case 0:
                e.r((e) this.f24937b, (CarrierInfoItem) this.f24938c, view);
                break;
            default:
                ANCHeaderVH.VH.V((ANCHeaderVH) this.f24937b, (Context) this.f24938c, view);
                break;
        }
    }
}
