package eg1;

import com.taobao.android.ultron.datamodel.imp.ProtocolConst;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f52216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f52217b;

    public i(k kVar, long j12) {
        this.f52217b = kVar;
        this.f52216a = j12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.f52217b;
        if (kVar.f52227g.isFinishing()) {
            return;
        }
        long j12 = this.f52216a - kVar.f52226f;
        kVar.f52226f = j12;
        kVar.f52221a.put(ProtocolConst.KEY_REQUEST, Double.valueOf(j12));
    }
}
