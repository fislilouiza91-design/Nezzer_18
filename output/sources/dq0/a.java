package dq0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends wp0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public String f51493a;

    @Override // wp0.a
    public final void N0(boolean z12) {
        throw null;
    }

    @Override // lt.d, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "280633473") ? (String) iSurgeon.surgeon$dispatch("280633473", new Object[]{this}) : this.f51493a;
    }

    @Override // lt.d
    public final void setFloorType(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1855501803")) {
            iSurgeon.surgeon$dispatch("-1855501803", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.f51493a = str;
        }
    }
}
