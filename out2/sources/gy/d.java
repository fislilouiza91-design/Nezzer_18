package gy;

import aa0.z0;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.types.SearchBarTextMode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SearchBarTextMode a;

    @Nullable
    public final String b;
    public final boolean c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;

    public d() {
        this(null, null, false, 63);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1438254399") ? (String) iSurgeon.surgeon$dispatch("1438254399", new Object[]{this}) : this.f;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1375332818") ? (String) iSurgeon.surgeon$dispatch("-1375332818", new Object[]{this}) : this.e;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "215594577") ? ((Boolean) iSurgeon.surgeon$dispatch("215594577", new Object[]{this})).booleanValue() : this.c;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-196404265") ? (String) iSurgeon.surgeon$dispatch("-196404265", new Object[]{this}) : this.d;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1284084882") ? (String) iSurgeon.surgeon$dispatch("1284084882", new Object[]{this}) : this.b;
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
        return this.a == dVar.a && kotlin.jvm.internal.i.a(this.b, dVar.b) && this.c == dVar.c && kotlin.jvm.internal.i.a(this.d, dVar.d) && kotlin.jvm.internal.i.a(this.e, dVar.e) && kotlin.jvm.internal.i.a(this.f, dVar.f);
    }

    @NotNull
    public final SearchBarTextMode f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1042089243") ? (SearchBarTextMode) iSurgeon.surgeon$dispatch("1042089243", new Object[]{this}) : this.a;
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
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        boolean z = this.c;
        return this.f.hashCode() + d1.a(d1.a((iHashCode2 + (z ? 1 : z)) * 31, 31, this.d), 31, this.e);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1341094943")) {
            return (String) iSurgeon.surgeon$dispatch("-1341094943", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SearchBarTextInput(textMode=");
        sb.append(this.a);
        sb.append(", staticText=");
        sb.append(this.b);
        sb.append(", needShading=");
        sb.append(this.c);
        sb.append(", rawQuery=");
        sb.append(this.d);
        sb.append(", dispQ=");
        sb.append(this.e);
        sb.append(", aiQuery=");
        return z0.b(sb, this.f, ')');
    }

    public d(SearchBarTextMode searchBarTextMode, String str, boolean z, int i) {
        searchBarTextMode = (i & 1) != 0 ? SearchBarTextMode.SHADING : searchBarTextMode;
        str = (i & 2) != 0 ? null : str;
        z = (i & 4) != 0 ? true : z;
        kotlin.jvm.internal.i.f(searchBarTextMode, "textMode");
        this.a = searchBarTextMode;
        this.b = str;
        this.c = z;
        this.d = InitSecurityBridge.BLANK_STRING;
        this.e = InitSecurityBridge.BLANK_STRING;
        this.f = InitSecurityBridge.BLANK_STRING;
    }
}
