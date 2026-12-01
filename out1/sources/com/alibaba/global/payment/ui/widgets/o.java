package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.aliexpress.android.aesearch.srp.module.appbar.filter.DropdownFilterItemViewHolder;
import com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterAdapter;
import com.aliexpress.module.view.im.ConvListClearTipDialogFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class o implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12413b;

    public /* synthetic */ o(Object obj, int i10) {
        this.f12412a = i10;
        this.f12413b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f12412a) {
            case 0:
                p.K2((p) this.f12413b, view);
                break;
            case 1:
                DropdownFilterItemViewHolder.S((RapidFilterAdapter.onBindViewHolder.2.1) this.f12413b, view);
                break;
            case 2:
                ConvListClearTipDialogFragment.E2((ConvListClearTipDialogFragment) this.f12413b, view);
                break;
            default:
                kk.b.a((kk.b) this.f12413b, view);
                break;
        }
    }
}
