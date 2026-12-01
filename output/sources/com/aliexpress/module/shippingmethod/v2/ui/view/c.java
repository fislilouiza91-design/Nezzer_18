package com.aliexpress.module.shippingmethod.v2.ui.view;

import android.view.View;
import com.aliexpress.module.shippingmethod.v2.data.CarrierInfoItem;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f37224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f37225c;

    public /* synthetic */ c(int i12, Serializable serializable, Object obj) {
        this.f37223a = i12;
        this.f37224b = obj;
        this.f37225c = serializable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f37223a) {
            case 0:
                d.s((d) this.f37224b, (CarrierInfoItem) this.f37225c, view);
                break;
            default:
                td1.a.p((td1.a) this.f37224b, (String) this.f37225c, view);
                break;
        }
    }
}
