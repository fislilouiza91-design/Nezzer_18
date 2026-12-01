package kz;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.types.TabSelectSource;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f60401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final TabSelectSource f60402b;

    public c(int i12, @NotNull TabSelectSource source) {
        i.f(source, "source");
        this.f60401a = i12;
        this.f60402b = source;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-72647401") ? ((Integer) iSurgeon.surgeon$dispatch("-72647401", new Object[]{this})).intValue() : this.f60401a;
    }

    @NotNull
    public final TabSelectSource b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1436409573") ? (TabSelectSource) iSurgeon.surgeon$dispatch("-1436409573", new Object[]{this}) : this.f60402b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1101335039")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1101335039", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f60401a == cVar.f60401a && this.f60402b == cVar.f60402b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-278066248") ? ((Integer) iSurgeon.surgeon$dispatch("-278066248", new Object[]{this})).intValue() : this.f60402b.hashCode() + (this.f60401a * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1330028364")) {
            return (String) iSurgeon.surgeon$dispatch("1330028364", new Object[]{this});
        }
        return "TabSelectEvent(index=" + this.f60401a + ", source=" + this.f60402b + ')';
    }
}
