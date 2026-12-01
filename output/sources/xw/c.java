package xw;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f73438a;

    public c(int i12) {
        this.f73438a = i12;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "123011066") ? ((Integer) iSurgeon.surgeon$dispatch("123011066", new Object[]{this})).intValue() : this.f73438a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137431611")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-137431611", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f73438a == ((c) obj).f73438a;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-373222532") ? ((Integer) iSurgeon.surgeon$dispatch("-373222532", new Object[]{this})).intValue() : this.f73438a;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1146263560") ? (String) iSurgeon.surgeon$dispatch("1146263560", new Object[]{this}) : android.taobao.windvane.webview.c.a(new StringBuilder("PageSelectedEvent(position="), this.f73438a, ')');
    }
}
