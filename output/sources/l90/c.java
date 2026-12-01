package l90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final lt.c f60629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f60630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final HashMap<String, String> f60631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f60632d;

    public c(@Nullable lt.c cVar, @NotNull String str, @Nullable HashMap<String, String> map, @Nullable String str2) {
        this.f60629a = cVar;
        this.f60630b = str;
        this.f60631c = map;
        this.f60632d = str2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-474710129") ? (String) iSurgeon.surgeon$dispatch("-474710129", new Object[]{this}) : this.f60630b;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "428134426") ? (String) iSurgeon.surgeon$dispatch("428134426", new Object[]{this}) : this.f60632d;
    }

    @Nullable
    public final lt.c c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "740906645") ? (lt.c) iSurgeon.surgeon$dispatch("740906645", new Object[]{this}) : this.f60629a;
    }

    @Nullable
    public final HashMap<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1232348714") ? (HashMap) iSurgeon.surgeon$dispatch("1232348714", new Object[]{this}) : this.f60631c;
    }
}
