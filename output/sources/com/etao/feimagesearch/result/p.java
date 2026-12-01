package com.etao.feimagesearch.result;

import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RectF f42034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f42035c;

    public p(o oVar, int i12, RectF rectF) {
        this.f42035c = oVar;
        this.f42033a = i12;
        this.f42034b = rectF;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i12;
        o oVar = this.f42035c;
        int i13 = oVar.f42025h;
        int i14 = this.f42033a;
        if (i14 != i13) {
            if ((i13 < oVar.f42024g.size() || i14 < oVar.f42024g.size()) && (i12 = oVar.f42025h) >= 0 && i14 >= 0) {
                ((a) oVar.f42024g.get(i12)).a(false);
                ((a) oVar.f42024g.get(i14)).a(true);
                oVar.f42025h = i14;
                if (oVar.f42022e != null) {
                    o.a(oVar, (a) oVar.f42024g.get(i14));
                    oVar.f42022e.a(this.f42034b);
                    o.b(oVar, i14);
                }
            }
        }
    }
}
