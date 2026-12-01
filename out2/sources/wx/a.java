package wx;

import ah1.d;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vm.n;
import com.aliexpress.android.aesearch.common.floor.base.LayoutAreaType;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lwx/a;", "Lcom/aliexpress/anc/core/container/vm/n;", InitSecurityBridge.BLANK_STRING, "Lwx/b;", "<init>", "()V", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class a extends n implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public JSONObject b;

    @Nullable
    public fy.a c;

    @NotNull
    public LayoutAreaType a = LayoutAreaType.UNKNOWN;
    public boolean d = true;

    @Override // wx.b
    public final void C(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1607024529")) {
            iSurgeon.surgeon$dispatch("1607024529", new Object[]{this, jSONObject});
            return;
        }
        this.b = jSONObject;
        if (jSONObject != null) {
            try {
                P0(jSONObject);
            } catch (Exception e) {
                getViewTypeId();
                qx.a.a.a("Page_ProductList", "30001", d.a(e, new StringBuilder("floor onParseData error: ")), com.alibaba.global.payment.cards.d.a("viewTypeId", getViewTypeId()));
            }
        }
    }

    @Override // wx.b
    public final void F0(@Nullable fy.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1665440580")) {
            iSurgeon.surgeon$dispatch("-1665440580", new Object[]{this, aVar});
        } else {
            this.c = aVar;
        }
    }

    @NotNull
    public final LayoutAreaType N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1924871595") ? (LayoutAreaType) iSurgeon.surgeon$dispatch("-1924871595", new Object[]{this}) : this.a;
    }

    @Nullable
    public final fy.a O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "732141752") ? (fy.a) iSurgeon.surgeon$dispatch("732141752", new Object[]{this}) : this.c;
    }

    public void P0(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "172169587")) {
            iSurgeon.surgeon$dispatch("172169587", new Object[]{this, jSONObject});
        } else {
            b.a.a(this, jSONObject);
        }
    }

    public final void S0(@NotNull LayoutAreaType layoutAreaType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-945720421")) {
            iSurgeon.surgeon$dispatch("-945720421", new Object[]{this, layoutAreaType});
        } else {
            i.f(layoutAreaType, "<set-?>");
            this.a = layoutAreaType;
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public abstract String getViewTypeId();

    public final boolean isShow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2027616972") ? ((Boolean) iSurgeon.surgeon$dispatch("2027616972", new Object[]{this})).booleanValue() : this.d;
    }

    public final void setShow(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1051873912")) {
            iSurgeon.surgeon$dispatch("1051873912", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.d = z;
        }
    }

    @Override // wx.b
    @Nullable
    public final JSONObject y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-372838317") ? (JSONObject) iSurgeon.surgeon$dispatch("-372838317", new Object[]{this}) : this.b;
    }
}
