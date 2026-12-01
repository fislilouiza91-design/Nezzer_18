package ax;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public JSONObject a;

    @Nullable
    public AHETemplateItem b;

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1351076753") ? (JSONObject) iSurgeon.surgeon$dispatch("-1351076753", new Object[]{this}) : this.a;
    }

    @Nullable
    public final AHETemplateItem b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "966991826") ? (AHETemplateItem) iSurgeon.surgeon$dispatch("966991826", new Object[]{this}) : this.b;
    }

    public final void c(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1572277389")) {
            iSurgeon.surgeon$dispatch("1572277389", new Object[]{this, jSONObject});
        } else {
            this.a = jSONObject;
        }
    }

    public final void d(@Nullable AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1722048648")) {
            iSurgeon.surgeon$dispatch("1722048648", new Object[]{this, aHETemplateItem});
        } else {
            this.b = aHETemplateItem;
        }
    }
}
