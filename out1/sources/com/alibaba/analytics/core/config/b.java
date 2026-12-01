package com.alibaba.analytics.core.config;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements f.a {
    public static void b(String str) {
        ph.e.f("AudidConfigListener", "parseConfig value", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (SplashScreen.track.spmD.equalsIgnoreCase(str)) {
            Context context = fh.c.E.f13359b;
            ph.o oVarB = ph.o.b();
            a aVar = new a(context, true);
            oVarB.getClass();
            ph.o.d(aVar);
            return;
        }
        Context context2 = fh.c.E.f13359b;
        ph.o oVarB2 = ph.o.b();
        a aVar2 = new a(context2, false);
        oVarB2.getClass();
        ph.o.d(aVar2);
    }

    @Override // com.alibaba.analytics.core.config.f.a
    public final void a(String str, String str2) {
        b(str2);
    }
}
