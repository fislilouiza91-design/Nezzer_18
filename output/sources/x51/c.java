package x51;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f72823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f72824b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f72825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f72826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f72827c;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1666291734")) {
            return;
        }
        a aVar = new a();
        aVar.f72825a = "ADDRESS";
        aVar.f72826b = 60L;
        aVar.f72827c = true;
        this.f72824b.put("ADDRESS", aVar);
    }

    public final void b(long j12, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-842440068")) {
            return;
        }
        a aVar = new a();
        aVar.f72825a = str;
        aVar.f72826b = j12;
        aVar.f72827c = false;
        this.f72824b.put(str, aVar);
    }

    public final Collection<a> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1204635146") ? (Collection) iSurgeon.surgeon$dispatch("1204635146", new Object[]{this}) : this.f72824b.values();
    }

    public final Map<String, a> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1586400058") ? (Map) iSurgeon.surgeon$dispatch("-1586400058", new Object[]{this}) : this.f72824b;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1244226259") ? ((Integer) iSurgeon.surgeon$dispatch("-1244226259", new Object[]{this})).intValue() : this.f72823a;
    }

    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "949562181")) {
            return (String) iSurgeon.surgeon$dispatch("949562181", new Object[]{this});
        }
        return null;
    }

    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196400451")) {
            return (String) iSurgeon.surgeon$dispatch("-196400451", new Object[]{this});
        }
        return null;
    }

    public final long h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-254789660")) {
            return ((Long) iSurgeon.surgeon$dispatch("-254789660", new Object[]{this})).longValue();
        }
        return 0L;
    }
}
