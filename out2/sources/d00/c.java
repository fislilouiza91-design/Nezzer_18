package d00;

import anet.channel.session.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Object a;

    public c() {
        this(0);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.String>] */
    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1283683845") ? (Map) iSurgeon.surgeon$dispatch("-1283683845", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-821885928")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-821885928", new Object[]{this, obj})).booleanValue();
        }
        return this == obj || ((obj instanceof c) && i.a(this.a, ((c) obj).a));
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "109717455") ? ((Integer) iSurgeon.surgeon$dispatch("109717455", new Object[]{this})).intValue() : this.a.hashCode();
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1403016213") ? (String) iSurgeon.surgeon$dispatch("1403016213", new Object[]{this}) : h.c(new StringBuilder("FilterTrace(utLogMap="), this.a, ')');
    }

    public c(@NotNull Map<String, String> map) {
        this.a = map;
    }

    public /* synthetic */ c(int i) {
        this((Map<String, String>) i0.e());
    }
}
