package mtopsdk.network.impl;

import android.content.Context;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements by1.c.a {
    public Context a;

    @Override // by1.c.a
    public final by1.c a(cy1.a aVar) {
        boolean z = aVar.w;
        Context context = this.a;
        if (z) {
            c cVar = new c(aVar, context);
            tx1.c cVar2 = tx1.c.q;
            tx1.c.s.getClass();
            if (tx1.c.r.e) {
                cVar.i = new y3.a(context, 1);
                return cVar;
            }
            if (cVar.h == null) {
                cVar.h = new z3.a(context, 0);
            }
            cVar.i = cVar.h;
            return cVar;
        }
        b bVar = new b(aVar, context);
        String str = bVar.d;
        tx1.c cVar3 = tx1.c.q;
        tx1.c.s.getClass();
        if (tx1.c.r.e) {
            bVar.i = new y3.a(context, 1);
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.ANetworkCallImpl", str, "mNetwork=DegradableNetwork in ANetworkCallImpl");
            }
        } else {
            if (bVar.h == null) {
                bVar.h = new z3.a(context, 0);
            }
            bVar.i = bVar.h;
            if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.g("mtopsdk.ANetworkCallImpl", str, "mNetwork=HttpNetwork in ANetworkCallImpl");
                return bVar;
            }
        }
        return bVar;
    }
}
