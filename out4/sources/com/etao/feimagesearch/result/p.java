package com.etao.feimagesearch.result;

import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ RectF b;
    public final /* synthetic */ o c;

    public p(o oVar, int i, RectF rectF) {
        this.c = oVar;
        this.a = i;
        this.b = rectF;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        o oVar = this.c;
        int i2 = oVar.h;
        int i3 = this.a;
        if (i3 != i2) {
            if ((i2 < oVar.g.size() || i3 < oVar.g.size()) && (i = oVar.h) >= 0 && i3 >= 0) {
                ((a) oVar.g.get(i)).a(false);
                ((a) oVar.g.get(i3)).a(true);
                oVar.h = i3;
                if (oVar.e != null) {
                    o.a(oVar, (a) oVar.g.get(i3));
                    oVar.e.a(this.b);
                    o.b(oVar, i3);
                }
            }
        }
    }
}
