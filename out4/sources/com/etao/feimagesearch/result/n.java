package com.etao.feimagesearch.result;

import android.content.Context;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.imagesearch.irp.IrpActivity;
import com.etao.feimagesearch.model.IrpParamModel;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n implements com.google.android.datatransport.runtime.dagger.internal.b, zg0.c {
    public static String d = "PhotoSearchResult";
    public final Object a;
    public final Object b;
    public final Object c;

    public /* synthetic */ n(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object get() {
        return new sh1.a((Context) ((com.google.android.datatransport.runtime.dagger.internal.c) this.a).a, (th1.d) ((ev1.a) this.b).get(), (SchedulerConfig) ((rh1.f) this.c).get());
    }

    public void onConfigUpdate(String str, Map map) {
        if (map != null) {
            String str2 = (String) this.b;
            String str3 = (String) map.get(str2);
            if (str3 != null) {
                u7.a aVar = (u7.a) this.a;
                AEApp aEApp = (AEApp) this.c;
                if (str3.equals(u7.b.n(aEApp, str2))) {
                    return;
                }
                aVar.t(aEApp, false);
                u7.b.s(aEApp, str2, str3);
            }
        }
    }

    public n(IrpActivity.c cVar, l lVar, IrpParamModel irpParamModel) {
        this.b = cVar;
        this.c = lVar;
        this.a = irpParamModel;
    }
}
