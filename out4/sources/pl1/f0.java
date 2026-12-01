package pl1;

import com.hihonor.push.sdk.HonorMessageService;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f0 implements Runnable {
    public final /* synthetic */ d a;
    public final /* synthetic */ h0 b;

    public f0(h0 h0Var, d dVar) {
        this.b = h0Var;
        this.a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.c) {
            try {
                e eVar = this.b.b;
                if (eVar != null) {
                    d dVar = this.a;
                    if (dVar.f()) {
                        b bVar = (b) dVar.d();
                        if (bVar != null) {
                            ((HonorMessageService) eVar.a).onMessageReceived(bVar);
                        }
                    } else {
                        boolean z = dVar.c() instanceof JSONException;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
