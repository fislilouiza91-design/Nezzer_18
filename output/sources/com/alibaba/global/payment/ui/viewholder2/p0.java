package com.alibaba.global.payment.ui.viewholder2;

import android.view.View;
import com.alibaba.global.payment.ui.pojo.OperationButtonGroupData;
import com.aliexpress.module.cart.widget.AddonUniProgressBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class p0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13750c;

    public /* synthetic */ p0(Object obj, Object obj2, int i12) {
        this.f13748a = i12;
        this.f13749b = obj;
        this.f13750c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f13748a) {
            case 0:
                PaymentResultFooterOperationViewHolder.X((PaymentResultFooterOperationViewHolder.b) this.f13749b, (OperationButtonGroupData.ButtonItemData) this.f13750c, view);
                break;
            case 1:
                AddonUniProgressBar.b(view, (AddonUniProgressBar) this.f13749b, (String) this.f13750c);
                break;
            default:
                f41.e.c.a0((f41.e.c) this.f13749b, (h41.b.a) this.f13750c, view);
                break;
        }
    }
}
