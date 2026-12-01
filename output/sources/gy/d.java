package gy;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.types.SearchBarTextMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final SearchBarTextMode f54099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f54100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f54101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f54102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f54103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f54104f;

    public d() {
        this(null, null, false, 63);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1438254399") ? (String) iSurgeon.surgeon$dispatch("1438254399", new Object[]{this}) : this.f54104f;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1375332818") ? (String) iSurgeon.surgeon$dispatch("-1375332818", new Object[]{this}) : this.f54103e;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "215594577") ? ((Boolean) iSurgeon.surgeon$dispatch("215594577", new Object[]{this})).booleanValue() : this.f54101c;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-196404265") ? (String) iSurgeon.surgeon$dispatch("-196404265", new Object[]{this}) : this.f54102d;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1284084882") ? (String) iSurgeon.surgeon$dispatch("1284084882", new Object[]{this}) : this.f54100b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1999088332")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1999088332", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f54099a == dVar.f54099a && kotlin.jvm.internal.i.a(this.f54100b, dVar.f54100b) && this.f54101c == dVar.f54101c && kotlin.jvm.internal.i.a(this.f54102d, dVar.f54102d) && kotlin.jvm.internal.i.a(this.f54103e, dVar.f54103e) && kotlin.jvm.internal.i.a(this.f54104f, dVar.f54104f);
    }

    @NotNull
    public final SearchBarTextMode f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1042089243") ? (SearchBarTextMode) iSurgeon.surgeon$dispatch("1042089243", new Object[]{this}) : this.f54099a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-568674685")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-568674685", new Object[]{this})).intValue();
        }
        int iHashCode = this.f54099a.hashCode() * 31;
        String str = this.f54100b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        boolean z12 = this.f54101c;
        return this.f54104f.hashCode() + d1.a(d1.a((iHashCode2 + (z12 ? 1 : z12)) * 31, 31, this.f54102d), 31, this.f54103e);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1341094943")) {
            return (String) iSurgeon.surgeon$dispatch("-1341094943", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SearchBarTextInput(textMode=");
        sb2.append(this.f54099a);
        sb2.append(", staticText=");
        sb2.append(this.f54100b);
        sb2.append(", needShading=");
        sb2.append(this.f54101c);
        sb2.append(", rawQuery=");
        sb2.append(this.f54102d);
        sb2.append(", dispQ=");
        sb2.append(this.f54103e);
        sb2.append(", aiQuery=");
        return z0.b(sb2, this.f54104f, ')');
    }

    public d(SearchBarTextMode textMode, String str, boolean z12, int i12) {
        textMode = (i12 & 1) != 0 ? SearchBarTextMode.SHADING : textMode;
        str = (i12 & 2) != 0 ? null : str;
        z12 = (i12 & 4) != 0 ? true : z12;
        kotlin.jvm.internal.i.f(textMode, "textMode");
        this.f54099a = textMode;
        this.f54100b = str;
        this.f54101c = z12;
        this.f54102d = "";
        this.f54103e = "";
        this.f54104f = "";
    }
}
