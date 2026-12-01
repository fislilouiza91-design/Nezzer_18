package vj;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f71546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f71547b;

    public c(@NotNull String str, boolean z12) {
        this.f71546a = str;
        this.f71547b = z12;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "154811921") ? ((Boolean) iSurgeon.surgeon$dispatch("154811921", new Object[]{this})).booleanValue() : this.f71547b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "848292527") ? (String) iSurgeon.surgeon$dispatch("848292527", new Object[]{this}) : this.f71546a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1384748582")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1384748582", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (this.f71546a.equals(cVar.f71546a) && this.f71547b == cVar.f71547b) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-748513827")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-748513827", new Object[]{this})).intValue();
        }
        int iHashCode = this.f71546a.hashCode() * 31;
        boolean z12 = this.f71547b;
        return iHashCode + (z12 ? 1 : z12);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1089209287")) {
            return (String) iSurgeon.surgeon$dispatch("1089209287", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("DDCData(requestId=");
        sb2.append(this.f71546a);
        sb2.append(", done=");
        return androidx.recyclerview.widget.c.c(sb2, this.f71547b, ')');
    }
}
