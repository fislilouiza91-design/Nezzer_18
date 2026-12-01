package com.aliexpress.android.placeorder.ui.half;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aliexpress.android.moduleaidetail.ahe.widget.DXImpressionTagsView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class n implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f24550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24552d;

    public /* synthetic */ n(ViewGroup viewGroup, Object obj, Object obj2, int i12) {
        this.f24549a = i12;
        this.f24550b = viewGroup;
        this.f24551c = obj;
        this.f24552d = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f24549a) {
            case 0:
                SemiSummaryLineBuilderKt.a((LinearLayout) this.f24550b, (SemiSummaryLineBuilderKt$buildSummaryLine$1) this.f24551c, (TextView) this.f24552d, view);
                break;
            default:
                DXImpressionTagsView.b((DXImpressionTagsView) this.f24550b, (DXImpressionTagsView.b) this.f24551c, (String) this.f24552d, view);
                break;
        }
    }
}
