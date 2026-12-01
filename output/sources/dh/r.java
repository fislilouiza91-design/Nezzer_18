package dh;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.accs.utl.UTMini;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f51306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedList f51307c = new LinkedList();

    public r(int i12, long j12) {
        this.f51305a = i12;
        this.f51306b = j12;
        sf.a.a("SlidingWindowRateLimiter", "maxCount:" + i12 + ",windowSizeMillis:" + j12);
    }

    public final synchronized boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-773818975")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-773818975", new Object[]{this})).booleanValue();
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (!this.f51307c.isEmpty() && ((Long) this.f51307c.peek()).longValue() < jCurrentTimeMillis - this.f51306b) {
                this.f51307c.poll();
            }
            if (this.f51307c.size() >= this.f51305a) {
                sf.a.a("SlidingWindowRateLimiter", "SlidingWindowRateLimiter isAllowed return false");
                return false;
            }
            this.f51307c.offer(Long.valueOf(jCurrentTimeMillis));
            sf.a.a("SlidingWindowRateLimiter", "SlidingWindowRateLimiter isAllowed return true");
            return true;
        } catch (Exception unused) {
            aj1.j.f(UTMini.PAGE_AGOO, "SlidingWindowRateLimiter_Error", null);
            return false;
        }
    }

    public final void b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1980754549")) {
            iSurgeon.surgeon$dispatch("1980754549", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f51305a = i12;
        }
    }
}
