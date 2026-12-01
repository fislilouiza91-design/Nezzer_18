package lz;

import com.alibaba.aliexpresshd.home.ui.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final Map<String, String> b;
    public final int c;

    public b() {
        throw null;
    }

    public b(String str) {
        Map<String, String> mapE = i0.e();
        i.f(str, "bizType");
        this.a = str;
        this.b = mapE;
        this.c = 20;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-567835513") ? (String) iSurgeon.surgeon$dispatch("-567835513", new Object[]{this}) : this.a;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1408966791") ? ((Integer) iSurgeon.surgeon$dispatch("1408966791", new Object[]{this})).intValue() : this.c;
    }

    @NotNull
    public final Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-803147290") ? (Map) iSurgeon.surgeon$dispatch("-803147290", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-667643311")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-667643311", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (i.a(this.a, bVar.a) && i.a(this.b, bVar.b) && this.c == bVar.c) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-64403448") ? ((Integer) iSurgeon.surgeon$dispatch("-64403448", new Object[]{this})).intValue() : j.b(this.a.hashCode() * 31, 31, this.b) + this.c;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1889570044")) {
            return (String) iSurgeon.surgeon$dispatch("1889570044", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CommonRecommendConfig(bizType=");
        sb.append(this.a);
        sb.append(", requestParams=");
        sb.append(this.b);
        sb.append(", pageSize=");
        return android.taobao.windvane.webview.c.a(sb, this.c, ')');
    }
}
