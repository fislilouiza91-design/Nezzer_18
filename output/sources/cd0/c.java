package cd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ec.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements fd0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f6651a = new c();

    @Override // fd0.b
    public final void a(@Nullable String str, @Nullable l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "702203856")) {
            iSurgeon.surgeon$dispatch("702203856", new Object[]{this, str, lVar});
        }
    }

    @Override // fd0.b
    public final void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-857610837")) {
            iSurgeon.surgeon$dispatch("-857610837", new Object[]{this, str, null});
        }
    }

    @Override // fd0.b
    public final void c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-684433577")) {
            iSurgeon.surgeon$dispatch("-684433577", new Object[]{this, str});
        }
    }

    @Override // fd0.b
    public final void d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-902307719")) {
            iSurgeon.surgeon$dispatch("-902307719", new Object[]{this, str});
        }
    }

    @Override // fd0.b
    public final void e(@NotNull ke.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "634774853")) {
            iSurgeon.surgeon$dispatch("634774853", new Object[]{this, fVar});
        }
    }

    @Override // fd0.b
    public final void f(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "810690731")) {
            iSurgeon.surgeon$dispatch("810690731", new Object[]{this, str});
        }
    }
}
