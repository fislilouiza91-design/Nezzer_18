package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.aliexpress.android.aeaicart.ui.dialog.base.TransactionCommonDialog;
import com.aliexpress.module.home.debug.HomeQuickDebugActivity;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                h.c((h) this.b, (TransactionCommonDialog) this.c, view);
                break;
            case 1:
                com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.a.b.S((com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.a.b) this.b, (com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.a) this.c, view);
                break;
            case 2:
                HomeQuickDebugActivity.k((HomeQuickDebugActivity) this.b, (Pair) this.c, view);
                break;
            default:
                d90.b.A((d90.b) this.b, (d90.e.a) this.c, view);
                break;
        }
    }
}
