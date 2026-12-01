package qa;

import ca.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends da.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f15429b = "mtop.relationrecommend.aliexpressrecommend.recommend";

    @Override // da.c
    @NotNull
    public final h.a e(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1934201263") ? (h.a) iSurgeon.surgeon$dispatch("-1934201263", new Object[]{this, map}) : new h.a(this.f15429b, "1.0", "AESearchDoorSuggest");
    }
}
