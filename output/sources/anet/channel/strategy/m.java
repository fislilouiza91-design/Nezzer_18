package anet.channel.strategy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OConstant;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<String, String> f4595a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4596b = true;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f4597a = new m();
    }

    public static m a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1044240331") ? (m) iSurgeon.surgeon$dispatch("1044240331", new Object[0]) : a.f4597a;
    }

    public final String b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-51930421")) {
            return (String) iSurgeon.surgeon$dispatch("-51930421", new Object[]{this, str});
        }
        if (!this.f4596b) {
            return null;
        }
        ConcurrentHashMap<String, String> concurrentHashMap = this.f4595a;
        String str2 = concurrentHashMap.get(str);
        if (str2 != null) {
            return str2;
        }
        concurrentHashMap.put(str, OConstant.HTTPS);
        return OConstant.HTTPS;
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "484277318")) {
            iSurgeon.surgeon$dispatch("484277318", new Object[]{this, str});
        } else {
            this.f4595a.put(str, OConstant.HTTP);
        }
    }

    public final void d(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "839423184")) {
            iSurgeon.surgeon$dispatch("839423184", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f4596b = z12;
        }
    }
}
