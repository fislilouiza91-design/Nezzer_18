package com.etao.feimagesearch.result;

import android.graphics.RectF;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f41988a;

    public j(k kVar) {
        this.f41988a = kVar;
    }

    public final void a(RectF rectF) {
        IrpPresenter irpPresenter = this.f41988a.f41991b;
        irpPresenter.getClass();
        xf1.f.f72972a.g(n.f42014d, "PartEdited", xf1.f.a(new String[0]));
        HashMap map = new HashMap();
        eg1.e eVar = irpPresenter.f41922h;
        if (eVar.f52198d == null) {
            return;
        }
        String strD = IrpPresenter.d(rectF, eVar.c(), irpPresenter.f41922h.b());
        map.put("region", strD);
        irpPresenter.f41936v.a("ImageSearch.result.regionEditor", map);
        if (irpPresenter.f41936v.b().getCurrentRect() != null) {
            irpPresenter.f41936v.b().updateRectWithAnim(rectF, true, 1);
        } else {
            irpPresenter.f41936v.b().updateRectWithAnim(rectF, true, 2);
        }
        irpPresenter.f41936v.f42006q.f5913a.invalidate();
        k kVar = irpPresenter.f41936v;
        com.aliexpress.module.imagesearch.irp.a aVar = kVar.f42011v;
        if (aVar != null) {
            aVar.d(strD);
            return;
        }
        ig1.a aVar2 = kVar.f42004o;
        if (aVar2 != null) {
            aVar2.e(strD);
        }
    }
}
