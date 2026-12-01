package pl1;

import com.hihonor.push.sdk.HonorMessageService;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f65807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f65808b;

    public f0(h0 h0Var, d dVar) {
        this.f65808b = h0Var;
        this.f65807a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f65808b.f65813c) {
            try {
                e eVar = this.f65808b.f65812b;
                if (eVar != null) {
                    d dVar = this.f65807a;
                    if (dVar.f()) {
                        b bVar = (b) dVar.d();
                        if (bVar != null) {
                            ((HonorMessageService) eVar.f65803a).onMessageReceived(bVar);
                        }
                    } else {
                        boolean z12 = dVar.c() instanceof JSONException;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
