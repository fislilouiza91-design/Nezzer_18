package gy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f54105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f54106b;

    public e() {
        this(false, 0);
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1118371014") ? ((Boolean) iSurgeon.surgeon$dispatch("-1118371014", new Object[]{this})).booleanValue() : this.f54105a;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1598840880") ? ((Integer) iSurgeon.surgeon$dispatch("-1598840880", new Object[]{this})).intValue() : this.f54106b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "859309922")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("859309922", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f54105a == eVar.f54105a && this.f54106b == eVar.f54106b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1070399719")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1070399719", new Object[]{this})).intValue();
        }
        boolean z12 = this.f54105a;
        return ((z12 ? 1 : z12) * 31) + this.f54106b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1980480011")) {
            return (String) iSurgeon.surgeon$dispatch("1980480011", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ShadingCarousel(enabled=");
        sb2.append(this.f54105a);
        sb2.append(", intervalSeconds=");
        return android.taobao.windvane.webview.c.a(sb2, this.f54106b, ')');
    }

    public e(boolean z12, int i12) {
        this.f54105a = z12;
        this.f54106b = i12;
    }
}
