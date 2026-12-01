package kz;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;
    public final int c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;

    @Nullable
    public final JSONObject g;
    public final boolean h;

    @NotNull
    public final String i;

    public b(@NotNull String str, @NotNull String str2, int i, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable JSONObject jSONObject, boolean z, @NotNull String str6) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = jSONObject;
        this.h = z;
        this.i = str6;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "7168282") ? (JSONObject) iSurgeon.surgeon$dispatch("7168282", new Object[]{this}) : this.g;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-948374677") ? ((Boolean) iSurgeon.surgeon$dispatch("-948374677", new Object[]{this})).booleanValue() : this.h;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-715312597") ? (String) iSurgeon.surgeon$dispatch("-715312597", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-10433651") ? (String) iSurgeon.surgeon$dispatch("-10433651", new Object[]{this}) : this.a;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "645034429") ? ((Integer) iSurgeon.surgeon$dispatch("645034429", new Object[]{this})).intValue() : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-757080409")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-757080409", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return i.a(this.a, bVar.a) && i.a(this.b, bVar.b) && this.c == bVar.c && i.a(this.d, bVar.d) && i.a(this.e, bVar.e) && i.a(this.f, bVar.f) && i.a(this.g, bVar.g) && this.h == bVar.h && i.a(this.i, bVar.i);
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "946277020") ? (String) iSurgeon.surgeon$dispatch("946277020", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1285481943") ? (String) iSurgeon.surgeon$dispatch("-1285481943", new Object[]{this}) : this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "439615582")) {
            return ((Integer) iSurgeon.surgeon$dispatch("439615582", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(d1.a((d1.a(this.a.hashCode() * 31, 31, this.b) + this.c) * 31, 31, this.d), 31, this.e), 31, this.f);
        JSONObject jSONObject = this.g;
        int iHashCode = (iA + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31;
        boolean z = this.h;
        return this.i.hashCode() + ((iHashCode + (z ? 1 : z)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-882979994")) {
            return (String) iSurgeon.surgeon$dispatch("-882979994", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("RecommendTabData(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", index=");
        sb.append(this.c);
        sb.append(", icon=");
        sb.append(this.d);
        sb.append(", selectedIcon=");
        sb.append(this.e);
        sb.append(", titleType=");
        sb.append(this.f);
        sb.append(", appUrlParams=");
        sb.append(this.g);
        sb.append(", complianceFlag=");
        sb.append(this.h);
        sb.append(", utLogMap=");
        return z0.b(sb, this.i, ')');
    }
}
