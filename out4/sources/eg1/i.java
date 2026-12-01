package eg1;

import com.taobao.android.ultron.datamodel.imp.ProtocolConst;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ k b;

    public i(k kVar, long j) {
        this.b = kVar;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.b;
        if (kVar.g.isFinishing()) {
            return;
        }
        long j = this.a - kVar.f;
        kVar.f = j;
        kVar.a.put(ProtocolConst.KEY_REQUEST, Double.valueOf(j));
    }
}
