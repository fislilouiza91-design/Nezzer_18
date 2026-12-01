package ny1;

import com.taobao.mtop.IssrRequestCallback;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IssrRequestCallback f63503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SsrRequest f63504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SsrResponse f63505c;

    public b(IssrRequestCallback issrRequestCallback, SsrRequest ssrRequest, SsrResponse ssrResponse) {
        this.f63503a = issrRequestCallback;
        this.f63504b = ssrRequest;
        this.f63505c = ssrResponse;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IssrRequestCallback issrRequestCallback = this.f63503a;
        if (issrRequestCallback != null) {
            issrRequestCallback.onError(this.f63504b, this.f63505c);
        }
    }
}
