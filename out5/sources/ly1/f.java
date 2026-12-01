package ly1;

import mtopsdk.common.util.TBSdkLog;
import mtopsdk.ssrcore.callback.SsrCallbackImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements Runnable {
    public final /* synthetic */ byte[] a;
    public final /* synthetic */ g b;

    public f(g gVar, byte[] bArr) {
        this.b = gVar;
        this.a = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gy1.g gVar = this.b.a;
        SsrCallbackImpl ssrCallbackImpl = gVar.k;
        if (ssrCallbackImpl != null) {
            TBSdkLog.b("ssr.SsrNetworkCallbackAdapter", gVar.b, "onReceiveData");
            ssrCallbackImpl.onReceiveData(gVar.g, this.a);
        }
    }
}
