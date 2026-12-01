package l90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final lt.c a;

    @NotNull
    public final String b;

    @Nullable
    public final HashMap<String, String> c;

    @Nullable
    public final String d;

    public c(@Nullable lt.c cVar, @NotNull String str, @Nullable HashMap<String, String> map, @Nullable String str2) {
        this.a = cVar;
        this.b = str;
        this.c = map;
        this.d = str2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-474710129") ? (String) iSurgeon.surgeon$dispatch("-474710129", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "428134426") ? (String) iSurgeon.surgeon$dispatch("428134426", new Object[]{this}) : this.d;
    }

    @Nullable
    public final lt.c c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "740906645") ? (lt.c) iSurgeon.surgeon$dispatch("740906645", new Object[]{this}) : this.a;
    }

    @Nullable
    public final HashMap<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1232348714") ? (HashMap) iSurgeon.surgeon$dispatch("1232348714", new Object[]{this}) : this.c;
    }
}
