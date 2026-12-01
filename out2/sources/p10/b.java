package p10;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lp10/b;", "Lwx/a;", "Lcom/aliexpress/android/aesearch/srp/module/base/BaseFloorViewModel;", "<init>", "()V", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class b extends wx.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public q10.a f;

    @NotNull
    public final String e = "searchTips";

    @NotNull
    public final String g = "native";

    @Override // wx.a
    public final void P0(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1634758513")) {
            iSurgeon.surgeon$dispatch("-1634758513", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "rawData");
        JSONObject jSONObject2 = jSONObject.getJSONObject("content");
        if (jSONObject2 == null) {
            return;
        }
        String string = jSONObject2.getString("tipsType");
        String str = InitSecurityBridge.BLANK_STRING;
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        String string2 = jSONObject2.getString("tipsMessage");
        if (string2 != null) {
            str = string2;
        }
        this.f = new q10.a(string, str, q10.b.a.b(string));
    }

    @Nullable
    public final q10.a T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1184087205") ? (q10.a) iSurgeon.surgeon$dispatch("1184087205", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @Nullable
    public final Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "634863379") ? iSurgeon.surgeon$dispatch("634863379", new Object[]{this}) : y0();
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "98881654") ? (String) iSurgeon.surgeon$dispatch("98881654", new Object[]{this}) : "searchTips";
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getFloorType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1982183333") ? (String) iSurgeon.surgeon$dispatch("1982183333", new Object[]{this}) : this.g;
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1736616191") ? (String) iSurgeon.surgeon$dispatch("1736616191", new Object[]{this}) : "searchTips";
    }

    @Override // wx.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1174817583") ? (String) iSurgeon.surgeon$dispatch("-1174817583", new Object[]{this}) : this.e;
    }
}
