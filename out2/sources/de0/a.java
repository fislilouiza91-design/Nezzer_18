package de0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAncDetailRcmdDatasource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AncDetailRcmdDatasource.kt\ncom/aliexpress/component/searchframework/rcmd/detail/AncDetailRcmdDatasource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,36:1\n1#2:37\n*E\n"})
public final class a extends ia.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void M(@NotNull HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1327832864")) {
            iSurgeon.surgeon$dispatch("1327832864", new Object[]{this, map});
        } else {
            super.M(map);
        }
    }

    public final void N(@NotNull HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "941529265")) {
            iSurgeon.surgeon$dispatch("941529265", new Object[]{this, map});
        } else {
            super.N(map);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public final ia.e x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1181695163")) {
            return (ia.e) iSurgeon.surgeon$dispatch("1181695163", new Object[]{this});
        }
        X();
        return new c();
    }

    public final void p0(@NotNull HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-509708565")) {
            iSurgeon.surgeon$dispatch("-509708565", new Object[]{this, map});
            return;
        }
        kotlin.jvm.internal.i.f(map, "tppParams");
        super.p0(map);
        ph.e.j("AncDetailRcmdDatasource", new Object[]{"updateTppParams end"});
    }
}
