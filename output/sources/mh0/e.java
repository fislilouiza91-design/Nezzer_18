package mh0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e extends ih0.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f61845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Float f61846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Float f61847c;

    public e(@Nullable String str, @Nullable Float f12, @Nullable Float f13) {
        this.f61845a = str;
        this.f61846b = f12;
        this.f61847c = f13;
    }

    @Nullable
    public final Float a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1068854254") ? (Float) iSurgeon.surgeon$dispatch("-1068854254", new Object[]{this}) : this.f61847c;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-674707638") ? (String) iSurgeon.surgeon$dispatch("-674707638", new Object[]{this}) : this.f61845a;
    }

    @Nullable
    public final Float c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1028118531") ? (Float) iSurgeon.surgeon$dispatch("-1028118531", new Object[]{this}) : this.f61846b;
    }
}
