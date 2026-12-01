package s;

import com.alipay.alipaysecuritysdk.rds.v2.face.RDSClient;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f67783a;

    public f(h hVar) {
        this.f67783a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f67783a;
        while (!hVar.f67787c.isEmpty()) {
            try {
                if (hVar.f67787c.pollFirst() != null) {
                    hVar.f67786b = "";
                    if (RDSClient.isDebug()) {
                        String str = hVar.f67786b;
                    } else {
                        continue;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        hVar.f67788d = null;
    }
}
