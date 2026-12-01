package wf0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.ut.abtest.EmptyVariationSet;
import com.alibaba.ut.abtest.VariationSet;
import java.util.Map;
import kotlin.Deprecated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d extends wf0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f72022c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EmptyVariationSet f72020a = new EmptyVariationSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final d f72021b = new d();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final d a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "634378099") ? (d) iSurgeon.surgeon$dispatch("634378099", new Object[]{this}) : d.f72021b;
        }
    }

    @Override // wf0.a
    @Deprecated(message = "IAEABTestFacade instead")
    @NotNull
    public final VariationSet a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-237981977") ? (VariationSet) iSurgeon.surgeon$dispatch("-237981977", new Object[]{this, str, "isUltron"}) : f72020a;
    }

    @Override // wf0.a
    @Deprecated(message = "IAEABTestFacade instead")
    @NotNull
    public final VariationSet b(@Nullable String str, @Nullable String str2, @Nullable Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "770970538") ? (VariationSet) iSurgeon.surgeon$dispatch("770970538", new Object[]{this, str, str2, map, null}) : f72020a;
    }

    @Override // wf0.a
    @Deprecated(message = "IAEABTestFacade instead")
    @NotNull
    public final VariationSet d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "833613122") ? (VariationSet) iSurgeon.surgeon$dispatch("833613122", new Object[]{this, "Settings", "title"}) : f72020a;
    }
}
