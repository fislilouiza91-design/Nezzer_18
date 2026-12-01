package ny1;

import com.taobao.mtop.IssrRequestCallback;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements Runnable {
    public final /* synthetic */ IssrRequestCallback a;
    public final /* synthetic */ SsrRequest b;
    public final /* synthetic */ SsrResponse c;

    public b(IssrRequestCallback issrRequestCallback, SsrRequest ssrRequest, SsrResponse ssrResponse) {
        this.a = issrRequestCallback;
        this.b = ssrRequest;
        this.c = ssrResponse;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IssrRequestCallback issrRequestCallback = this.a;
        if (issrRequestCallback != null) {
            issrRequestCallback.onError(this.b, this.c);
        }
    }
}
