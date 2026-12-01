package p00;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lp00/e;", "Lj00/b;", "<init>", "()V", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class e extends j00.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c = "searchPopup";

    @NotNull
    public String d = InitSecurityBridge.BLANK_STRING;

    @Nullable
    public r00.a e;

    @Nullable
    public r00.a f;

    @Nullable
    public JSONObject g;

    @Nullable
    public String h;

    @Nullable
    public s00.a i;

    @Override // j00.b
    public final void O0(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "750061734")) {
            iSurgeon.surgeon$dispatch("750061734", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "rawData");
        this.h = jSONObject.getString("tpp_trace");
        JSONObject jSONObject2 = jSONObject.getJSONObject("content");
        if (jSONObject2 == null) {
            return;
        }
        String string = jSONObject2.getString("message");
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        this.d = string;
        this.e = W0(jSONObject2.getJSONObject("positiveAction"));
        this.f = W0(jSONObject2.getJSONObject("negativeAction"));
        this.g = jSONObject2.getJSONObject("passThroughInfo");
    }

    public final void P0(@NotNull q00.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1377951025")) {
            iSurgeon.surgeon$dispatch("-1377951025", new Object[]{this, cVar});
        } else {
            this.i = new s00.a(cVar);
        }
    }

    @NotNull
    public final String S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "755762127") ? (String) iSurgeon.surgeon$dispatch("755762127", new Object[]{this}) : this.d;
    }

    @Nullable
    public final r00.a T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1495639067") ? (r00.a) iSurgeon.surgeon$dispatch("-1495639067", new Object[]{this}) : this.f;
    }

    @Nullable
    public final r00.a U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "950367393") ? (r00.a) iSurgeon.surgeon$dispatch("950367393", new Object[]{this}) : this.e;
    }

    public final void V0() {
        s00.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1354383443")) {
            iSurgeon.surgeon$dispatch("1354383443", new Object[]{this});
            return;
        }
        r00.a aVar2 = this.e;
        if (aVar2 == null || (aVar = this.i) == null) {
            return;
        }
        aVar.a(this.g, this.h, aVar2.a());
    }

    public final r00.a W0(JSONObject jSONObject) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124217791")) {
            return (r00.a) iSurgeon.surgeon$dispatch("-124217791", new Object[]{this, jSONObject});
        }
        if (jSONObject == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObject2 = jSONObject.getJSONObject("params");
        String str = InitSecurityBridge.BLANK_STRING;
        if (jSONObject2 != null) {
            for (String str2 : jSONObject2.keySet()) {
                i.e(str2, "key");
                Object obj = jSONObject2.get(str2);
                if (obj == null || (string = obj.toString()) == null) {
                    string = InitSecurityBridge.BLANK_STRING;
                }
                linkedHashMap.put(str2, string);
            }
        }
        String string2 = jSONObject.getString("title");
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        String string3 = jSONObject.getString("action");
        if (string3 != null) {
            str = string3;
        }
        return new r00.a(string2, str, linkedHashMap);
    }

    public final boolean X0() {
        s00.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1771432682")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1771432682", new Object[]{this})).booleanValue();
        }
        if (this.e == null || this.f == null || (aVar = this.i) == null) {
            return false;
        }
        return aVar.b();
    }

    @Override // wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-920710872") ? (String) iSurgeon.surgeon$dispatch("-920710872", new Object[]{this}) : this.c;
    }
}
