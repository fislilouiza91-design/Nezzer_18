package hx;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;
    public final long c;

    @Nullable
    public final JSONObject d;
    public final boolean e;
    public final boolean f;

    public j() {
        this(0);
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-212512004") ? (JSONObject) iSurgeon.surgeon$dispatch("-212512004", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1540342847") ? (String) iSurgeon.surgeon$dispatch("1540342847", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1489089231") ? (String) iSurgeon.surgeon$dispatch("-1489089231", new Object[]{this}) : this.b;
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2092259002") ? ((Long) iSurgeon.surgeon$dispatch("2092259002", new Object[]{this})).longValue() : this.c;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-805623346") ? ((Boolean) iSurgeon.surgeon$dispatch("-805623346", new Object[]{this})).booleanValue() : this.f;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-556692465")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-556692465", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.i.a(this.a, jVar.a) && kotlin.jvm.internal.i.a(this.b, jVar.b) && this.c == jVar.c && kotlin.jvm.internal.i.a(this.d, jVar.d) && this.e == jVar.e && this.f == jVar.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1581417018")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1581417018", new Object[]{this})).intValue();
        }
        int iA = d1.a(this.a.hashCode() * 31, 31, this.b);
        long j = this.c;
        int i = (iA + ((int) (j ^ (j >>> 32)))) * 31;
        JSONObject jSONObject = this.d;
        int iHashCode = (i + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31;
        boolean z = this.e;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i2 = (iHashCode + r0) * 31;
        boolean z2 = this.f;
        return i2 + (z2 ? 1 : z2);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1034078974")) {
            return (String) iSurgeon.surgeon$dispatch("1034078974", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryPromiseData(templateName=");
        sb.append(this.a);
        sb.append(", templateUrl=");
        sb.append(this.b);
        sb.append(", templateVersion=");
        sb.append(this.c);
        sb.append(", data=");
        sb.append(this.d);
        sb.append(", isStickyTop=");
        sb.append(this.e);
        sb.append(", isValid=");
        return androidx.recyclerview.widget.c.c(sb, this.f, ')');
    }

    public /* synthetic */ j(int i) {
        this(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, 0L, null, false, false);
    }

    public j(@NotNull String str, @NotNull String str2, long j, @Nullable JSONObject jSONObject, boolean z, boolean z2) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = jSONObject;
        this.e = z;
        this.f = z2;
    }
}
