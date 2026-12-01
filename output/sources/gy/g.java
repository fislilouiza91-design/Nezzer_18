package gy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object f54108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f54109b;

    public g(@NotNull List<l> words, @NotNull e carousel) {
        kotlin.jvm.internal.i.f(words, "words");
        kotlin.jvm.internal.i.f(carousel, "carousel");
        this.f54108a = words;
        this.f54109b = carousel;
    }

    @NotNull
    public final e a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-847654808") ? (e) iSurgeon.surgeon$dispatch("-847654808", new Object[]{this}) : this.f54109b;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<gy.l>] */
    @NotNull
    public final List<l> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1046545923") ? (List) iSurgeon.surgeon$dispatch("1046545923", new Object[]{this}) : this.f54108a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "303827928")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("303827928", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof g) {
                g gVar = (g) obj;
                if (kotlin.jvm.internal.i.a(this.f54108a, gVar.f54108a) && kotlin.jvm.internal.i.a(this.f54109b, gVar.f54109b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1982508943") ? ((Integer) iSurgeon.surgeon$dispatch("1982508943", new Object[]{this})).intValue() : this.f54109b.hashCode() + (this.f54108a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1940407381")) {
            return (String) iSurgeon.surgeon$dispatch("1940407381", new Object[]{this});
        }
        return "ShadingData(words=" + this.f54108a + ", carousel=" + this.f54109b + ')';
    }
}
