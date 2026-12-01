package sy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f68608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f68609b;

    public a() {
        this(0, 0);
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "415082552") ? ((Integer) iSurgeon.surgeon$dispatch("415082552", new Object[]{this})).intValue() : this.f68609b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "275997235") ? ((Integer) iSurgeon.surgeon$dispatch("275997235", new Object[]{this})).intValue() : this.f68608a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1784046063")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1784046063", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f68608a == aVar.f68608a && this.f68609b == aVar.f68609b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2035428408") ? ((Integer) iSurgeon.surgeon$dispatch("-2035428408", new Object[]{this})).intValue() : (this.f68608a * 31) + this.f68609b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1640823100")) {
            return (String) iSurgeon.surgeon$dispatch("1640823100", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("JarvisInsertHistory(times=");
        sb2.append(this.f68608a);
        sb2.append(", lastPosition=");
        return android.taobao.windvane.webview.c.a(sb2, this.f68609b, ')');
    }

    public a(int i12, int i13) {
        this.f68608a = i12;
        this.f68609b = i13;
    }
}
