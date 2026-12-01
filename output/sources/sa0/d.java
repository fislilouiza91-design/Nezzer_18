package sa0;

import androidx.p004lifecycle.e0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f68036a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e0<a.C0917a> f68037b = new e0<>();

    @NotNull
    public final a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "143125671") ? (a) iSurgeon.surgeon$dispatch("143125671", new Object[]{this}) : this.f68036a;
    }

    @NotNull
    public final e0<a.C0917a> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1567555287") ? (e0) iSurgeon.surgeon$dispatch("-1567555287", new Object[]{this}) : this.f68037b;
    }
}
