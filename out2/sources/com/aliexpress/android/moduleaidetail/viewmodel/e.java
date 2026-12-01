package com.aliexpress.android.moduleaidetail.viewmodel;

import com.alibaba.aliexpresshd.push.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public RenderDataType a;

    @NotNull
    public final LinkedHashSet b = new LinkedHashSet();

    public final boolean a(@NotNull RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1782163317")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1782163317", new Object[]{this, renderDataType})).booleanValue();
        }
        kotlin.jvm.internal.i.f(renderDataType, "type");
        if (renderDataType.isRealData()) {
            return true;
        }
        return this.b.isEmpty();
    }

    @Nullable
    public final RenderDataType b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1835723526") ? (RenderDataType) iSurgeon.surgeon$dispatch("-1835723526", new Object[]{this}) : this.a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2025419077")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2025419077", new Object[]{this})).booleanValue();
        }
        return this.a != null;
    }

    public final boolean d(@NotNull RenderDataType renderDataType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "262019126")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("262019126", new Object[]{this, renderDataType})).booleanValue();
        }
        kotlin.jvm.internal.i.f(renderDataType, "type");
        if (!a(renderDataType)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!(InstrumentAPI.support(iSurgeon2, "1719241937") ? ((Boolean) iSurgeon2.surgeon$dispatch("1719241937", new Object[]{this})).booleanValue() : o.b("ae_detail_switches", "phase_force_record_enable", "false"))) {
                return false;
            }
        }
        this.a = renderDataType;
        this.b.add(renderDataType);
        return true;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1600368809")) {
            iSurgeon.surgeon$dispatch("1600368809", new Object[]{this});
        } else {
            this.a = null;
            this.b.clear();
        }
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "511477303")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("511477303", new Object[]{this})).booleanValue();
        }
        return this.a == RenderDataType.REAL_DATA;
    }
}
