package d3;

import anet.channel.util.ALog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements anet.channel.strategy.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f12718a;

    public e(i iVar) {
        this.f12718a = iVar;
    }

    @Override // anet.channel.strategy.g
    public final void a(anet.channel.strategy.q.g gVar) {
        anet.channel.strategy.q.f[] fVarArr;
        int i10 = 0;
        ALog.f("anet.HorseRaceDetector", "onStrategyUpdated", null, new Object[0]);
        if (!anet.channel.b.n0() || (fVarArr = gVar.f4138d) == null || fVarArr.length == 0) {
            return;
        }
        synchronized (this.f12718a.f12729a) {
            while (true) {
                try {
                    anet.channel.strategy.q.f[] fVarArr2 = gVar.f4138d;
                    if (i10 < fVarArr2.length) {
                        anet.channel.strategy.q.f fVar = fVarArr2[i10];
                        this.f12718a.f12729a.put(fVar.f4133a, fVar);
                        i10++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
