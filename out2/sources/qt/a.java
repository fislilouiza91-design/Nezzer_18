package qt;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.DivideInfo;
import com.aliexpress.anc.core.container.vm.n;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final DivideInfo a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;
    public final boolean d;

    public a(@NotNull DivideInfo divideInfo, @NotNull String str, @NotNull String str2) {
        i.f(divideInfo, "divideInfo");
        i.f(str, "baseFloor");
        i.f(str2, "relatedFloor");
        this.a = divideInfo;
        this.b = str;
        this.c = str2;
        this.d = true;
    }

    public final boolean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "178801983") ? ((Boolean) iSurgeon.surgeon$dispatch("178801983", new Object[]{this})).booleanValue() : this.d;
    }

    @NotNull
    public final DivideInfo O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "920940525") ? (DivideInfo) iSurgeon.surgeon$dispatch("920940525", new Object[]{this}) : this.a;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "955115815")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("955115815", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        a aVar2 = aVar instanceof a ? (a) aVar : null;
        return aVar2 != null && i.a(O0(), aVar2.O0()) && i.a(this.b, aVar2.b) && i.a(this.c, aVar2.c);
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "711059803")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("711059803", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return this == aVar;
    }
}
