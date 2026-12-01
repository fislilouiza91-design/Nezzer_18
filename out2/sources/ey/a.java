package ey;

import ah1.d;
import androidx.lifecycle.v0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ley/a;", "Landroidx/lifecycle/v0;", "Lwx/b;", "<init>", "()V", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class a extends v0 implements wx.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public JSONObject a;

    @Override // wx.b
    public final void C(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1773528903")) {
            iSurgeon.surgeon$dispatch("-1773528903", new Object[]{this, jSONObject});
            return;
        }
        this.a = jSONObject;
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1545771701")) {
                iSurgeon2.surgeon$dispatch("-1545771701", new Object[]{this, jSONObject});
            } else {
                wx.b.a.a(this, jSONObject);
            }
        } catch (Exception e) {
            getViewTypeId();
            qx.a.a.a("Page_ProductList", "30001", d.a(e, new StringBuilder("module onParseData error: ")), com.alibaba.global.payment.cards.d.a("viewTypeId", getViewTypeId()));
        }
    }

    @Override // wx.b
    public final void F0(@Nullable fy.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-929775980")) {
            iSurgeon.surgeon$dispatch("-929775980", new Object[]{this, aVar});
        }
    }

    @Override // wx.b
    @Nullable
    public final JSONObject y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1867361749") ? (JSONObject) iSurgeon.surgeon$dispatch("-1867361749", new Object[]{this}) : this.a;
    }
}
