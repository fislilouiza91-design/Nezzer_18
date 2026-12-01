package dh;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f12944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedList f12945c = new LinkedList();

    public r(int i10, long j10) {
        this.f12943a = i10;
        this.f12944b = j10;
        sf.a.a("SlidingWindowRateLimiter", "maxCount:" + i10 + ",windowSizeMillis:" + j10);
    }

    public final synchronized boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-773818975")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-773818975", new Object[]{this})).booleanValue();
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (!this.f12945c.isEmpty() && ((Long) this.f12945c.peek()).longValue() < jCurrentTimeMillis - this.f12944b) {
                this.f12945c.poll();
            }
            if (this.f12945c.size() >= this.f12943a) {
                sf.a.a("SlidingWindowRateLimiter", "SlidingWindowRateLimiter isAllowed return false");
                return false;
            }
            this.f12945c.offer(Long.valueOf(jCurrentTimeMillis));
            sf.a.a("SlidingWindowRateLimiter", "SlidingWindowRateLimiter isAllowed return true");
            return true;
        } catch (Exception unused) {
            aj1.j.f("Page_Push", "SlidingWindowRateLimiter_Error", (Map) null);
            return false;
        }
    }

    public final void b(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1980754549")) {
            iSurgeon.surgeon$dispatch("1980754549", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f12943a = i10;
        }
    }
}
