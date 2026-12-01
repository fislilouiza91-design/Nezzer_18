package mg0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f61813b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f61814a = new b();

    public static a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1382049342") ? (a) iSurgeon.surgeon$dispatch("1382049342", new Object[0]) : f61813b;
    }

    public final c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "649075960") ? (c) iSurgeon.surgeon$dispatch("649075960", new Object[]{this}) : this.f61814a;
    }
}
