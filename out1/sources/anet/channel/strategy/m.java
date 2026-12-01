package anet.channel.strategy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<String, String> f4054a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4055b = true;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f4056a = new m();
    }

    public static m a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1044240331") ? (m) iSurgeon.surgeon$dispatch("1044240331", new Object[0]) : a.f4056a;
    }

    public final String b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-51930421")) {
            return (String) iSurgeon.surgeon$dispatch("-51930421", new Object[]{this, str});
        }
        if (!this.f4055b) {
            return null;
        }
        ConcurrentHashMap<String, String> concurrentHashMap = this.f4054a;
        String str2 = concurrentHashMap.get(str);
        if (str2 != null) {
            return str2;
        }
        concurrentHashMap.put(str, "https");
        return "https";
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "484277318")) {
            iSurgeon.surgeon$dispatch("484277318", new Object[]{this, str});
        } else {
            this.f4054a.put(str, "http");
        }
    }

    public final void d(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "839423184")) {
            iSurgeon.surgeon$dispatch("839423184", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f4055b = z10;
        }
    }
}
