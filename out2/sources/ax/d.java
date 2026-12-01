package ax;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lax/d;", "Lwx/a;", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class d extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final c e;

    @NotNull
    public final String f;

    @Nullable
    public b g;

    public d() {
        this(0);
    }

    @Override // wx.a
    public final void P0(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1436983252")) {
            iSurgeon.surgeon$dispatch("-1436983252", new Object[]{this, jSONObject});
        } else {
            i.f(jSONObject, "rawData");
            this.g = c.a(this.e, jSONObject);
        }
    }

    @Nullable
    public final b T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1500557593") ? (b) iSurgeon.surgeon$dispatch("-1500557593", new Object[]{this}) : this.g;
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1023699758") ? (String) iSurgeon.surgeon$dispatch("1023699758", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "204574929")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("204574929", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        if (aVar instanceof d) {
            b bVar = ((d) aVar).g;
            JSONObject jSONObjectA = bVar != null ? bVar.a() : null;
            b bVar2 = this.g;
            if (i.a(jSONObjectA, bVar2 != null ? bVar2.a() : null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameItem(@NotNull dt.a aVar) {
        AHETemplateItem aHETemplateItemB;
        AHETemplateItem aHETemplateItemB2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1817539057")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1817539057", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        if (aVar instanceof d) {
            b bVar = ((d) aVar).g;
            String str = null;
            String str2 = (bVar == null || (aHETemplateItemB2 = bVar.b()) == null) ? null : aHETemplateItemB2.name;
            b bVar2 = this.g;
            if (bVar2 != null && (aHETemplateItemB = bVar2.b()) != null) {
                str = aHETemplateItemB.name;
            }
            if (i.a(str2, str)) {
                return true;
            }
        }
        return false;
    }

    public d(int i) {
        this.e = new c();
        this.f = "CategoryCommonAHEViewModel";
    }
}
