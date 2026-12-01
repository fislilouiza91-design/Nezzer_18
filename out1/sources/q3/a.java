package q3;

import anet.channel.SessionCenter;
import anet.channel.k;
import anet.channel.m;
import anet.channel.util.ALog;
import u3.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f15394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SessionCenter f15395b;

    /* JADX INFO: renamed from: q3.a$a, reason: collision with other inner class name */
    public class C0179a implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f15396a;

        public C0179a(String str) {
            this.f15396a = str;
        }

        @Override // anet.channel.m
        public final void a() {
            b.f15400c.set(false);
            ALog.e("anet.NetworkFullLowLatency", "[low latency] onSessionGetFail! ", a.this.f15394a, "url", this.f15396a);
        }

        @Override // anet.channel.m
        public final void b(k kVar) {
            ALog.e("anet.NetworkFullLowLatency", "[low latency] onSessionGetSuccess！", a.this.f15394a, "newSession", kVar.mSeq, "pingReqCount", Long.valueOf(b.f15401d.get()), "url", this.f15396a);
            if (b.f15401d.get() > 0) {
                b.a(a.this.f15394a, kVar);
            }
        }
    }

    public a(SessionCenter sessionCenter, String str) {
        this.f15394a = str;
        this.f15395b = sessionCenter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b.f15401d.incrementAndGet();
        ALog.e("anet.NetworkFullLowLatency", "[low latency] [dueToNetFullLowLatency] ping req ++!!", this.f15394a, "pingReqCount", Long.valueOf(b.f15401d.get()));
        if (b.f15400c.get()) {
            ALog.e("anet.NetworkFullLowLatency", "[low latency] [dueToNetFullLowLatency] ping already start!!", this.f15394a, "pingReqCount", Long.valueOf(b.f15401d.get()));
            return;
        }
        ALog.e("anet.NetworkFullLowLatency", "[low latency] [dueToNetFullLowLatency] ping start!!", this.f15394a, "pingReqCount", Long.valueOf(b.f15401d.get()));
        b.f15400c.set(true);
        if (this.f15395b == null) {
            b.f15400c.set(false);
            ALog.e("anet.NetworkFullLowLatency", "[low latency] [dueToNetFullLowLatency] sessionCenter instance is null!!", this.f15394a, "pingReqCount", Long.valueOf(b.f15401d.get()));
            return;
        }
        for (String str : b.f15399b) {
            k sessionBySessionPool = this.f15395b.getSessionBySessionPool(str, 1);
            if (sessionBySessionPool != null) {
                b.a(this.f15394a, sessionBySessionPool);
                return;
            }
        }
        String strB = q.b("https", "://", b.f15399b[b.f15398a.nextInt(b.f15399b.length)]);
        this.f15395b.asyncGet(u3.i.b(strB), 1, 3000L, new C0179a(strB));
    }
}
