package gy1;

import android.os.Handler;
import com.taobao.mtop.IssrRequestCallback;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements Runnable {
    public final /* synthetic */ f a;

    public d(f fVar) {
        this.a = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.d.compareAndSet(false, true) && !this.a.i) {
            this.a.a();
            SsrResponse ssrResponseBuild = new SsrResponse.Builder().code(417).netErrorCode(417).retCode("SSRE_TIMEOUT").message("请求超时").build();
            f fVar = this.a;
            SsrRequest ssrRequest = fVar.f;
            IssrRequestCallback issrRequestCallback = fVar.k;
            Handler handler = fVar.b.handler;
            ny1.b bVar = new ny1.b(issrRequestCallback, ssrRequest, ssrResponseBuild);
            if (handler != null) {
                handler.post(bVar);
            } else {
                jy1.a.a().post(bVar);
            }
        }
    }
}
