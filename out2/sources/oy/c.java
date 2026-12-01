package oy;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONObject a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    public c() {
        this(7, null, null, null);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1139393533") ? (String) iSurgeon.surgeon$dispatch("1139393533", new Object[]{this}) : this.c;
    }

    @Nullable
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1930170881") ? (JSONObject) iSurgeon.surgeon$dispatch("1930170881", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-906949544") ? (String) iSurgeon.surgeon$dispatch("-906949544", new Object[]{this}) : this.b;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-404469085")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-404469085", new Object[]{this})).booleanValue();
        }
        return this.a != null && this.c.length() == 0;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1686015469")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1686015469", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.i.a(this.a, cVar.a) && kotlin.jvm.internal.i.a(this.b, cVar.b) && kotlin.jvm.internal.i.a(this.c, cVar.c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-429790262")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-429790262", new Object[]{this})).intValue();
        }
        JSONObject jSONObject = this.a;
        return this.c.hashCode() + d1.a((jSONObject != null ? jSONObject.hashCode() : 0) * 31, 31, this.b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "384804218")) {
            return (String) iSurgeon.surgeon$dispatch("384804218", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CommonRecommendNetworkResult(response=");
        sb.append(this.a);
        sb.append(", traceId=");
        sb.append(this.b);
        sb.append(", errorMessage=");
        return z0.b(sb, this.c, ')');
    }

    public c(int i, JSONObject jSONObject, String str, String str2) {
        jSONObject = (i & 1) != 0 ? null : jSONObject;
        str = (i & 2) != 0 ? InitSecurityBridge.BLANK_STRING : str;
        str2 = (i & 4) != 0 ? InitSecurityBridge.BLANK_STRING : str2;
        kotlin.jvm.internal.i.f(str, "traceId");
        this.a = jSONObject;
        this.b = str;
        this.c = str2;
    }
}
