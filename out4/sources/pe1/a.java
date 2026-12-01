package pe1;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @Nullable
    public static OpenSourceData b;

    @Nullable
    public static JSONObject c;

    @Nullable
    public static String d;
    public static boolean e;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912832134")) {
            iSurgeon.surgeon$dispatch("-1912832134", new Object[]{this});
            return;
        }
        b = null;
        c = null;
        d = null;
    }

    @Nullable
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-410593811") ? (JSONObject) iSurgeon.surgeon$dispatch("-410593811", new Object[]{this}) : c;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2090918795") ? (String) iSurgeon.surgeon$dispatch("2090918795", new Object[]{this}) : d;
    }

    @Nullable
    public final OpenSourceData d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-604539957") ? (OpenSourceData) iSurgeon.surgeon$dispatch("-604539957", new Object[]{this}) : b;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-609697723") ? ((Boolean) iSurgeon.surgeon$dispatch("-609697723", new Object[]{this})).booleanValue() : e;
    }

    public final void f(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1658757583")) {
            iSurgeon.surgeon$dispatch("1658757583", new Object[]{this, jSONObject});
        } else {
            c = jSONObject;
        }
    }

    public final void g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-777821517")) {
            iSurgeon.surgeon$dispatch("-777821517", new Object[]{this, str});
        } else {
            d = str;
        }
    }

    public final void h(@Nullable OpenSourceData openSourceData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-568426815")) {
            iSurgeon.surgeon$dispatch("-568426815", new Object[]{this, openSourceData});
        } else {
            b = openSourceData;
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "815496383")) {
            iSurgeon.surgeon$dispatch("815496383", new Object[]{this, Boolean.TRUE});
        } else {
            e = true;
        }
    }
}
