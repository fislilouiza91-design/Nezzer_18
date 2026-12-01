package com.aliexpress.android.order.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import java.util.HashMap;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class s implements jt.c.InterfaceC0150c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // jt.c.InterfaceC0150c
    @Nullable
    public final jt.b a(@NotNull IGalaxyComponent iGalaxyComponent) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1586579388")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-1586579388", new Object[]{this, iGalaxyComponent});
        }
        if (!c(iGalaxyComponent)) {
            return null;
        }
        try {
            obj = Result.constructor-impl(d(iGalaxyComponent));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "82448567")) {
                iSurgeon2.surgeon$dispatch("82448567", new Object[]{this, iGalaxyComponent, th2});
            } else {
                try {
                    String compName = iGalaxyComponent.getCompName();
                    if (compName == null) {
                        compName = "unknown";
                    }
                    com.aliexpress.service.utils.l.c("OrderFloorParser", "parse floor failed: comp=" + compName + ", err=" + th2.getMessage(), new Object[0]);
                    HashMap map = new HashMap();
                    map.put("print", th2.toString());
                    map.put("tag", "OrderFloorParser_".concat(compName));
                    ke.i.u("OrderJSONParseError", map);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th3) {
                    Result.constructor-impl(kotlin.g.a(th3));
                }
            }
        }
        return (jt.b) (Result.isFailure-impl(obj) ? null : obj);
    }

    public abstract boolean c(@NotNull IGalaxyComponent iGalaxyComponent);

    @NotNull
    public abstract jt.b d(@NotNull IGalaxyComponent iGalaxyComponent);
}
