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
    public final int a;

    @NotNull
    public final TabSelectSource b;

    public c(int i, @NotNull TabSelectSource tabSelectSource) {
        i.f(tabSelectSource, "source");
        this.a = i;
        this.b = tabSelectSource;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-72647401") ? ((Integer) iSurgeon.surgeon$dispatch("-72647401", new Object[]{this})).intValue() : this.a;
    }

    @NotNull
    public final TabSelectSource b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1436409573") ? (TabSelectSource) iSurgeon.surgeon$dispatch("-1436409573", new Object[]{this}) : this.b;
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
        return this.a == cVar.a && this.b == cVar.b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-278066248") ? ((Integer) iSurgeon.surgeon$dispatch("-278066248", new Object[]{this})).intValue() : this.b.hashCode() + (this.a * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1330028364")) {
            return (String) iSurgeon.surgeon$dispatch("1330028364", new Object[]{this});
        }
        return "TabSelectEvent(index=" + this.a + ", source=" + this.b + ')';
    }
}
