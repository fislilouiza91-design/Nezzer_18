package com.aliexpress.android.placeorder.ui.half;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aliexpress.android.moduleaidetail.ahe.widget.DXImpressionTagsView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class n implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ ViewGroup b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n(ViewGroup viewGroup, Object obj, Object obj2, int i) {
        this.a = i;
        this.b = viewGroup;
        this.c = obj;
        this.d = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                SemiSummaryLineBuilderKt.a((LinearLayout) this.b, (SemiSummaryLineBuilderKt$buildSummaryLine$1) this.c, (TextView) this.d, view);
                break;
            default:
                DXImpressionTagsView.b((DXImpressionTagsView) this.b, (DXImpressionTagsView.b) this.c, (String) this.d, view);
                break;
        }
    }
}
