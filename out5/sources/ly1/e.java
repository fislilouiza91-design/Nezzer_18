package ly1;

import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.ssrcore.callback.SsrCallbackImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ g c;

    public e(g gVar, int i, Map map) {
        this.c = gVar;
        this.a = i;
        this.b = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gy1.g gVar = this.c.a;
        SsrCallbackImpl ssrCallbackImpl = gVar.k;
        if (ssrCallbackImpl != null) {
            String str = gVar.b;
            StringBuilder sb = new StringBuilder("onResponse code");
            int i = this.a;
            sb.append(i);
            TBSdkLog.b("ssr.SsrNetworkCallbackAdapter", str, sb.toString());
            ssrCallbackImpl.onResponse(gVar.g, i, this.b);
        }
    }
}
