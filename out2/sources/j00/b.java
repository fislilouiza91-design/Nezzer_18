package j00;

import androidx.lifecycle.v0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lj00/b;", "Landroidx/lifecycle/v0;", "Lwx/b;", "Lcom/aliexpress/android/aesearch/srp/module/base/IModuleData;", "<init>", "()V", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class b extends v0 implements wx.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public JSONObject a;

    @Nullable
    public fy.a b;

    @Override // wx.b
    public final void C(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-344431081")) {
            iSurgeon.surgeon$dispatch("-344431081", new Object[]{this, jSONObject});
            return;
        }
        this.a = jSONObject;
        if (jSONObject != null) {
            try {
                O0(jSONObject);
            } catch (Exception e) {
                getViewTypeId();
                qx.a.a.a("Page_ProductList", "30001", ah1.d.a(e, new StringBuilder("module onParseData error: ")), com.alibaba.global.payment.cards.d.a("viewTypeId", getViewTypeId()));
            }
        }
    }

    @Override // wx.b
    public final void F0(@Nullable fy.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2144188554")) {
            iSurgeon.surgeon$dispatch("-2144188554", new Object[]{this, aVar});
        } else {
            this.b = aVar;
        }
    }

    @Nullable
    public final fy.a N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1825076926") ? (fy.a) iSurgeon.surgeon$dispatch("1825076926", new Object[]{this}) : this.b;
    }

    public void O0(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-193412179")) {
            iSurgeon.surgeon$dispatch("-193412179", new Object[]{this, jSONObject});
        } else {
            wx.b.a.a(this, jSONObject);
        }
    }

    @Override // wx.b
    @Nullable
    public final JSONObject y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1544167155") ? (JSONObject) iSurgeon.surgeon$dispatch("-1544167155", new Object[]{this}) : this.a;
    }
}
