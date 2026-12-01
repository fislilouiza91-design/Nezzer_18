package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.aliexpress.android.aesearch.srp.module.appbar.filter.DropdownFilterItemViewHolder;
import com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterAdapter$onBindViewHolder$2$1;
import com.aliexpress.module.view.im.ConvListClearTipDialogFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class o implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14530b;

    public /* synthetic */ o(Object obj, int i12) {
        this.f14529a = i12;
        this.f14530b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f14529a) {
            case 0:
                p.K2((p) this.f14530b, view);
                break;
            case 1:
                DropdownFilterItemViewHolder.S((RapidFilterAdapter$onBindViewHolder$2$1) this.f14530b, view);
                break;
            case 2:
                ConvListClearTipDialogFragment.E2((ConvListClearTipDialogFragment) this.f14530b, view);
                break;
            default:
                kk.b.a((kk.b) this.f14530b, view);
                break;
        }
    }
}
