package t00;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import j00.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lt00/a;", "Lj00/b;", "<init>", "()V", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class a extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c = "direct";

    @NotNull
    public String d = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public Object e = i0.e();

    @Override // j00.b
    public final void O0(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1322734577")) {
            iSurgeon.surgeon$dispatch("1322734577", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "rawData");
        String string = jSONObject.getString("directUrl");
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        this.d = string;
        jSONObject.getString("directType");
        JSONObject jSONObject2 = jSONObject.getJSONObject("utLogMap");
        if (jSONObject2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : jSONObject2.keySet()) {
                String string2 = jSONObject2.getString(str);
                if (string2 != null) {
                    i.e(str, "key");
                    linkedHashMap.put(str, string2);
                }
            }
            this.e = linkedHashMap;
        }
    }

    @NotNull
    public final String P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1202657309") ? (String) iSurgeon.surgeon$dispatch("-1202657309", new Object[]{this}) : this.d;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.String>] */
    @NotNull
    public final Map<String, String> S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "900579365") ? (Map) iSurgeon.surgeon$dispatch("900579365", new Object[]{this}) : this.e;
    }

    public final boolean T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-182196401")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-182196401", new Object[]{this})).booleanValue();
        }
        return this.d.length() > 0;
    }

    @Override // wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1762929587") ? (String) iSurgeon.surgeon$dispatch("1762929587", new Object[]{this}) : this.c;
    }
}
