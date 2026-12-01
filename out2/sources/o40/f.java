package o40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String a;
    public final String b;
    public String c;
    public final int d;
    public final int e;
    public int f;
    public boolean g = true;

    public f(String str, String str2, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.d = i;
        this.e = i2;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2123982754")) {
            return (String) iSurgeon.surgeon$dispatch("-2123982754", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("HomeCacheImageInfo{url='");
        sb.append(this.a);
        sb.append("', decideUrl='");
        sb.append(this.b);
        sb.append("', templateName='");
        sb.append(this.c);
        sb.append("', width=");
        sb.append(this.d);
        sb.append(", height=");
        sb.append(this.e);
        sb.append(", scaleType=");
        sb.append(this.f);
        sb.append(", isReduceSize=");
        return androidx.recyclerview.widget.c.c(sb, this.g, '}');
    }

    public f(String str, int i, int i2) {
        this.a = str;
        this.d = i;
        this.e = i2;
    }
}
