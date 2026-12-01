package com.etao.feimagesearch.result;

import android.graphics.RectF;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j {
    public final /* synthetic */ k a;

    public j(k kVar) {
        this.a = kVar;
    }

    public final void a(RectF rectF) {
        IrpPresenter irpPresenter = this.a.b;
        irpPresenter.getClass();
        xf1.f.a.g(n.d, "PartEdited", xf1.f.a(new String[0]));
        HashMap map = new HashMap();
        eg1.e eVar = irpPresenter.h;
        if (eVar.d == null) {
            return;
        }
        String strD = IrpPresenter.d(rectF, eVar.c(), irpPresenter.h.b());
        map.put("region", strD);
        irpPresenter.v.a("ImageSearch.result.regionEditor", map);
        if (irpPresenter.v.b().getCurrentRect() != null) {
            irpPresenter.v.b().updateRectWithAnim(rectF, true, 1);
        } else {
            irpPresenter.v.b().updateRectWithAnim(rectF, true, 2);
        }
        irpPresenter.v.q.a.invalidate();
        k kVar = irpPresenter.v;
        com.aliexpress.module.imagesearch.irp.a aVar = kVar.v;
        if (aVar != null) {
            aVar.d(strD);
            return;
        }
        ig1.a aVar2 = kVar.o;
        if (aVar2 != null) {
            aVar2.e(strD);
        }
    }
}
