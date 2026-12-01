package pa0;

import androidx.core.app.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.channel.hybrid.multitab.model.HybridMultiTabUltronModel;
import com.taobao.android.ultron.common.model.IDMComponent;
import lt.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements lt.e.c, sb0.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // lt.e.c
    @Nullable
    public final lt.d b(@NotNull IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-873069913")) {
            return (lt.d) iSurgeon.surgeon$dispatch("-873069913", new Object[]{this, iDMComponent});
        }
        String strB = f.b(iDMComponent);
        if (strB == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        if (a0.c(strB, "(this as java.lang.String).toLowerCase()", HybridMultiTabUltronModel.NAVI_BAR, false)) {
            return new HybridMultiTabUltronModel(iDMComponent);
        }
        return null;
    }

    @Override // sb0.d
    @NotNull
    public final lt.c c(@NotNull lt.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "645855237") ? (lt.c) iSurgeon.surgeon$dispatch("645855237", new Object[]{this, cVar}) : cVar;
    }
}
