package com.aliexpress.android.tracking.ui.render;

import com.aliexpress.android.tracking.ui.ahe.event.AHEAETKShowDialog;
import com.aliexpress.module.widget.widget.AEInteraction2x2NormalWidget;
import d61.f;
import th1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements AHEAETKShowDialog.a, f.a, uh1.a.a {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public Object execute() {
        return Integer.valueOf(((d) this.b).cleanUp());
    }

    public Object run(f.b bVar) {
        switch (this.a) {
            case 1:
                return dh.a.a((String) this.b, (f.e) bVar);
            default:
                return AEInteraction2x2NormalWidget.b((AEInteraction2x2NormalWidget) this.b, (f.e) bVar);
        }
    }
}
