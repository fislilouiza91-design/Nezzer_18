package eb;

import ca.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends da.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // da.c
    @NotNull
    public final h.a e(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "742502926") ? (h.a) iSurgeon.surgeon$dispatch("742502926", new Object[]{this, map}) : new h.a("mtop.relationrecommend.aliexpressrecommend.recommend", "1.0", "AeRecommend");
    }
}
