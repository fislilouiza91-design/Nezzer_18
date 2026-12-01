package o40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f63769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f63770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f63771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f63772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f63773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f63774g = true;

    public f(String str, String str2, int i12, int i13) {
        this.f63768a = str;
        this.f63769b = str2;
        this.f63771d = i12;
        this.f63772e = i13;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2123982754")) {
            return (String) iSurgeon.surgeon$dispatch("-2123982754", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("HomeCacheImageInfo{url='");
        sb2.append(this.f63768a);
        sb2.append("', decideUrl='");
        sb2.append(this.f63769b);
        sb2.append("', templateName='");
        sb2.append(this.f63770c);
        sb2.append("', width=");
        sb2.append(this.f63771d);
        sb2.append(", height=");
        sb2.append(this.f63772e);
        sb2.append(", scaleType=");
        sb2.append(this.f63773f);
        sb2.append(", isReduceSize=");
        return androidx.recyclerview.widget.c.c(sb2, this.f63774g, '}');
    }

    public f(String str, int i12, int i13) {
        this.f63768a = str;
        this.f63771d = i12;
        this.f63772e = i13;
    }
}
