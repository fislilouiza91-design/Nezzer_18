package zr0;

import androidx.p004lifecycle.e0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e0<a> f75653a = new e0<>();

    @NotNull
    public final e0<a> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-281565111") ? (e0) iSurgeon.surgeon$dispatch("-281565111", new Object[]{this}) : this.f75653a;
    }
}
