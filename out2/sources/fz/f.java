package fz;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean a;
    public final boolean b;

    @NotNull
    public final String c;

    @Nullable
    public final JSONArray d;

    @Nullable
    public final JSONObject e;

    public f(boolean z, boolean z2, @NotNull String str, @Nullable JSONArray jSONArray, @Nullable JSONObject jSONObject) {
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = jSONArray;
        this.e = jSONObject;
    }

    @Nullable
    public final JSONArray a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2142815874") ? (JSONArray) iSurgeon.surgeon$dispatch("2142815874", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-491481212") ? (String) iSurgeon.surgeon$dispatch("-491481212", new Object[]{this}) : this.c;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "838282847") ? ((Boolean) iSurgeon.surgeon$dispatch("838282847", new Object[]{this})).booleanValue() : this.b;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1962982178") ? ((Boolean) iSurgeon.surgeon$dispatch("-1962982178", new Object[]{this})).booleanValue() : this.a;
    }

    @Nullable
    public final JSONObject e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "193070002") ? (JSONObject) iSurgeon.surgeon$dispatch("193070002", new Object[]{this}) : this.e;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-370904440")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-370904440", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a == fVar.a && this.b == fVar.b && i.a(this.c, fVar.c) && i.a(this.d, fVar.d) && i.a(this.e, fVar.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    public final int hashCode() {
        ?? r2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1836480063")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1836480063", new Object[]{this})).intValue();
        }
        boolean z = this.a;
        if (z) {
            r2 = z;
            r2 = 1;
        }
        r2 = z;
        int i = r2 * 31;
        boolean z2 = this.b;
        int iA = d1.a((i + (z2 ? 1 : z2)) * 31, 31, this.c);
        JSONArray jSONArray = this.d;
        int iHashCode = (iA + (jSONArray == null ? 0 : jSONArray.hashCode())) * 31;
        JSONObject jSONObject = this.e;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1796426843")) {
            return (String) iSurgeon.surgeon$dispatch("-1796426843", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("DaiSortResult(success=");
        sb.append(this.a);
        sb.append(", shouldReRank=");
        sb.append(this.b);
        sb.append(", msg=");
        sb.append(this.c);
        sb.append(", itemList=");
        sb.append(this.d);
        sb.append(", track=");
        return android.taobao.windvane.webview.c.b(sb, this.e, ')');
    }
}
