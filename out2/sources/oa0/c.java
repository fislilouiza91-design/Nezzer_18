package oa0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import lt.e;
import lt.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements e.c, d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // lt.e.c
    @Nullable
    public final lt.d b(@NotNull IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1876043733")) {
            return (lt.d) iSurgeon.surgeon$dispatch("-1876043733", new Object[]{this, iDMComponent});
        }
        String strB = f.b(iDMComponent);
        if (strB == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = strB.toLowerCase();
        i.e(lowerCase, "(this as java.lang.String).toLowerCase()");
        if (w.u(lowerCase, "ae_hybrid_nav_bar", false)) {
            return new sa0.c(iDMComponent, null, null, null, 14, null);
        }
        if (w.u(lowerCase, "hybrid_container_adc", false)) {
            return new la0.a(iDMComponent, null, null, null, 14, null);
        }
        return null;
    }

    @Override // sb0.d
    @NotNull
    public final lt.c c(@NotNull lt.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1560226167") ? (lt.c) iSurgeon.surgeon$dispatch("-1560226167", new Object[]{this, cVar}) : cVar;
    }
}
