package cz;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @Nullable
    public final JSONObject e;
    public final boolean f;

    @NotNull
    public final String g;

    public a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable JSONObject jSONObject, boolean z, @NotNull String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = jSONObject;
        this.f = z;
        this.g = str5;
    }

    public static a a(a aVar, boolean z) {
        String str = aVar.a;
        String str2 = aVar.b;
        String str3 = aVar.c;
        String str4 = aVar.d;
        JSONObject jSONObject = aVar.e;
        String str5 = aVar.g;
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "72397341") ? (a) iSurgeon.surgeon$dispatch("72397341", new Object[]{aVar, str, str2, str3, str4, jSONObject, Boolean.valueOf(z), str5}) : new a(str, str2, str3, str4, jSONObject, z, str5);
    }

    @Nullable
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1991041207") ? (JSONObject) iSurgeon.surgeon$dispatch("1991041207", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1219707568") ? (String) iSurgeon.surgeon$dispatch("-1219707568", new Object[]{this}) : this.a;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "392213332") ? ((Boolean) iSurgeon.surgeon$dispatch("392213332", new Object[]{this})).booleanValue() : this.f;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1652694521") ? (String) iSurgeon.surgeon$dispatch("1652694521", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1066822570")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1066822570", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c) && i.a(this.d, aVar.d) && i.a(this.e, aVar.e) && this.f == aVar.f && i.a(this.g, aVar.g);
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1741460052") ? (String) iSurgeon.surgeon$dispatch("-1741460052", new Object[]{this}) : this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "322106209")) {
            return ((Integer) iSurgeon.surgeon$dispatch("322106209", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        JSONObject jSONObject = this.e;
        int iHashCode = (iA + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31;
        boolean z = this.f;
        return this.g.hashCode() + ((iHashCode + (z ? 1 : z)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-176562493")) {
            return (String) iSurgeon.surgeon$dispatch("-176562493", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SecondThemeTabItem(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", titleType=");
        sb.append(this.c);
        sb.append(", icon=");
        sb.append(this.d);
        sb.append(", appUrlParams=");
        sb.append(this.e);
        sb.append(", selected=");
        sb.append(this.f);
        sb.append(", utLogMap=");
        return z0.b(sb, this.g, ')');
    }
}
