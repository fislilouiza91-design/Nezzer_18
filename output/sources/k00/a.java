package k00;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wx.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public JSONObject f57402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public String f57403b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public String f57404c = "";

    @Override // wx.b
    public final void C(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1459323716")) {
            iSurgeon.surgeon$dispatch("1459323716", new Object[]{this, jSONObject});
            return;
        }
        this.f57402a = jSONObject;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-111588320")) {
            iSurgeon2.surgeon$dispatch("-111588320", new Object[]{this, jSONObject});
            return;
        }
        Object obj = jSONObject.get("content");
        JSONObject jSONObject2 = obj instanceof JSONObject ? (JSONObject) obj : null;
        Object obj2 = jSONObject2 != null ? jSONObject2.get("brandTemplate") : null;
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str == null) {
            str = "";
        }
        this.f57403b = str;
        Object obj3 = jSONObject2 != null ? jSONObject2.get("sellerDTO") : null;
        JSONObject jSONObject3 = obj3 instanceof JSONObject ? (JSONObject) obj3 : null;
        Object obj4 = jSONObject3 != null ? jSONObject3.get("shopBackgroundImage") : null;
        String str2 = obj4 instanceof String ? (String) obj4 : null;
        this.f57404c = str2 != null ? str2 : "";
    }

    @Override // wx.b
    public final void F0(@Nullable fy.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1254401961")) {
            iSurgeon.surgeon$dispatch("1254401961", new Object[]{this, aVar});
        }
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "611980165") ? (String) iSurgeon.surgeon$dispatch("611980165", new Object[]{this}) : this.f57404c;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1647527249")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1647527249", new Object[]{this})).booleanValue();
        }
        return i.a(this.f57403b, "paid") && this.f57404c.length() > 0;
    }

    @Override // wx.b
    @Nullable
    public final JSONObject y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1070339520") ? (JSONObject) iSurgeon.surgeon$dispatch("-1070339520", new Object[]{this}) : this.f57402a;
    }
}
