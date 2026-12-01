package wy;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import dt.d;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lwy/b;", "Lwx/a;", "<init>", "()V", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class b extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String e = "rcmdAhe";

    @NotNull
    public String f = InitSecurityBridge.BLANK_STRING;

    @Override // wx.a
    public void P0(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "697365314")) {
            iSurgeon.surgeon$dispatch("697365314", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "json");
        String string = jSONObject.getString("tItemType");
        String str = InitSecurityBridge.BLANK_STRING;
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        this.f = string;
        String string2 = jSONObject.getString("stickTopStatus");
        if (string2 != null) {
            str = string2;
        }
        if (str.equals("stickTopHeader")) {
            setStickyInfo(new d(true, 14));
        }
    }

    @Nullable
    public final AHETemplateItem T0() {
        fy.a aVarO0;
        Map<String, AHETemplateItem> mapA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-857043475")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("-857043475", new Object[]{this});
        }
        if (this.f.length() == 0 || (aVarO0 = O0()) == null || (mapA = aVarO0.a()) == null) {
            return null;
        }
        return mapA.get(this.f);
    }

    @NotNull
    public final String getTItemType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "619754989") ? (String) iSurgeon.surgeon$dispatch("619754989", new Object[]{this}) : this.f;
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "324893892") ? (String) iSurgeon.surgeon$dispatch("324893892", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1607750651")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1607750651", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return (aVar instanceof b) && equals(aVar);
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-836006137")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-836006137", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return (aVar instanceof b) && i.a(this.f, ((b) aVar).f);
    }
}
