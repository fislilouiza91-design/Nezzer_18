package hk;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class e extends c implements k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public ArrayList f13817c;

    @Nullable
    public final List<a> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "405234019") ? (List) iSurgeon.surgeon$dispatch("405234019", new Object[]{this}) : this.f13817c;
    }

    @Override // hk.k
    public final void k0(@NotNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "117964641")) {
            iSurgeon.surgeon$dispatch("117964641", new Object[]{this, arrayList});
        } else {
            this.f13817c = arrayList;
        }
    }
}
