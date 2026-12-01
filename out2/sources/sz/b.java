package sz;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lsz/b;", "Lwx/a;", "Lcom/aliexpress/android/aesearch/srp/module/base/BaseFloorViewModel;", "<init>", "()V", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class b extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String e = "appBarAhe";

    @NotNull
    public uz.a f = new uz.a(0);

    @Override // wx.a
    public void P0(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "614114399")) {
            iSurgeon.surgeon$dispatch("614114399", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "json");
        String string = jSONObject.getString("tItemType");
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        uz.a aVar = new uz.a(string, jSONObject.getJSONObject("content"));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1792526521")) {
            iSurgeon2.surgeon$dispatch("1792526521", new Object[]{this, aVar});
        } else {
            this.f = aVar;
        }
    }

    @Nullable
    public final AHETemplateItem T0() {
        fy.a aVarO0;
        Map<String, AHETemplateItem> mapA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-88951670")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("-88951670", new Object[]{this});
        }
        String strA = U0().a();
        if (strA.length() == 0 || (aVarO0 = O0()) == null || (mapA = aVarO0.a()) == null) {
            return null;
        }
        return mapA.get(strA);
    }

    @NotNull
    public final uz.a U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1305477011") ? (uz.a) iSurgeon.surgeon$dispatch("-1305477011", new Object[]{this}) : this.f;
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-949439327") ? (String) iSurgeon.surgeon$dispatch("-949439327", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "128040638")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("128040638", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return (aVar instanceof b) && aVar.equals(this);
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    public final boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-860564700")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-860564700", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        return (aVar instanceof b) && i.a(U0().a(), ((b) aVar).U0().a());
    }
}
