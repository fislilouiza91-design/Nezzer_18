package ly1;

import android.content.Context;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements by1.c.a {
    public Context a;

    @Override // by1.c.a
    public final by1.c a(cy1.a aVar) {
        Context context = this.a;
        c cVar = new c(aVar, context);
        cVar.h = new y3.a(context, 1);
        if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.g("ssr.SsrNetworkCallImpl", cVar.d, "mNetwork=DegradableNetwork in ANetworkCallImpl");
        }
        return cVar;
    }
}
