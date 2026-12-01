package com.aliexpress.android.aesearch.service.searchbar;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchBarOptions {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final StyleVariant a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    @NotNull
    public final String l;

    @NotNull
    public final Map<String, String> m;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/aesearch/service/searchbar/SearchBarOptions$StyleVariant;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "DEFAULT", "TRANSPARENT_BORDER", "harness-ae-search-service_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum StyleVariant {
        DEFAULT,
        TRANSPARENT_BORDER
    }

    public SearchBarOptions() {
        this(null, null, null, null, null, null, false, false, null, 65535);
    }

    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-167010954") ? (Map) iSurgeon.surgeon$dispatch("-167010954", new Object[]{this}) : this.m;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1573748801") ? ((Boolean) iSurgeon.surgeon$dispatch("1573748801", new Object[]{this})).booleanValue() : this.g;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1324029188") ? ((Boolean) iSurgeon.surgeon$dispatch("-1324029188", new Object[]{this})).booleanValue() : this.h;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2067479990") ? ((Boolean) iSurgeon.surgeon$dispatch("-2067479990", new Object[]{this})).booleanValue() : this.j;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2012860679") ? ((Boolean) iSurgeon.surgeon$dispatch("2012860679", new Object[]{this})).booleanValue() : this.i;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068938946")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2068938946", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof SearchBarOptions) {
                SearchBarOptions searchBarOptions = (SearchBarOptions) obj;
                if (this.a == searchBarOptions.a && i.a(this.b, searchBarOptions.b) && i.a(this.c, searchBarOptions.c) && i.a(this.d, searchBarOptions.d) && i.a(this.e, searchBarOptions.e) && i.a(this.f, searchBarOptions.f) && this.g == searchBarOptions.g && this.h == searchBarOptions.h && this.i == searchBarOptions.i && this.j == searchBarOptions.j && this.k == searchBarOptions.k && i.a(this.l, searchBarOptions.l) && i.a(this.m, searchBarOptions.m)) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1576900665") ? ((Boolean) iSurgeon.surgeon$dispatch("-1576900665", new Object[]{this})).booleanValue() : this.k;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1736829173") ? (String) iSurgeon.surgeon$dispatch("-1736829173", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1375154681") ? (String) iSurgeon.surgeon$dispatch("-1375154681", new Object[]{this}) : this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15, types: [int] */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r3v11, types: [int] */
    /* JADX WARN: Type inference failed for: r3v13, types: [int] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v9, types: [int] */
    public final int hashCode() {
        ?? r3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-433375111")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-433375111", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(d1.a(d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 29791, this.f);
        boolean z = this.g;
        if (z) {
            r3 = z;
            r3 = 1;
        }
        r3 = z;
        int i = (iA + r3) * 31;
        boolean z2 = this.h;
        ?? r4 = z2;
        if (z2) {
            r4 = 1;
        }
        int i2 = (i + r4) * 31;
        boolean z3 = this.i;
        ?? r5 = z3;
        if (z3) {
            r5 = 1;
        }
        int i3 = (i2 + r5) * 31;
        boolean z4 = this.j;
        ?? r6 = z4;
        if (z4) {
            r6 = 1;
        }
        int i4 = (i3 + r6) * 31;
        boolean z5 = this.k;
        return this.m.hashCode() + d1.a((i4 + (z5 ? 1 : z5)) * 31, 961, this.l);
    }

    @NotNull
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1104229514") ? (String) iSurgeon.surgeon$dispatch("-1104229514", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2049047879") ? (String) iSurgeon.surgeon$dispatch("-2049047879", new Object[]{this}) : this.c;
    }

    @Nullable
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "847026696")) {
            return (String) iSurgeon.surgeon$dispatch("847026696", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public final StyleVariant l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "876656957") ? (StyleVariant) iSurgeon.surgeon$dispatch("876656957", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1932166723") ? (String) iSurgeon.surgeon$dispatch("-1932166723", new Object[]{this}) : this.l;
    }

    @Nullable
    public final Integer n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-594239188")) {
            return (Integer) iSurgeon.surgeon$dispatch("-594239188", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "824274091")) {
            return (String) iSurgeon.surgeon$dispatch("824274091", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("SearchBarOptions(styleVariant=");
        sb.append(this.a);
        sb.append(", pageName=");
        sb.append(this.b);
        sb.append(", spm=");
        sb.append(this.c);
        sb.append(", photoSource=");
        sb.append(this.d);
        sb.append(", osf=");
        sb.append(this.e);
        sb.append(", from=");
        sb.append(this.f);
        sb.append(", itemId=null, staticText=null, needBackIcon=");
        sb.append(this.g);
        sb.append(", needCamera=");
        sb.append(this.h);
        sb.append(", needSearchButton=");
        sb.append(this.i);
        sb.append(", needMessage=");
        sb.append(this.j);
        sb.append(", needShading=");
        sb.append(this.k);
        sb.append(", textMode=");
        sb.append(this.l);
        sb.append(", widthDp=null, extraParams=");
        return m.b(sb, this.m, ')');
    }

    public SearchBarOptions(StyleVariant styleVariant, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, Map map, int i) {
        styleVariant = (i & 1) != 0 ? StyleVariant.DEFAULT : styleVariant;
        str = (i & 2) != 0 ? InitSecurityBridge.BLANK_STRING : str;
        str2 = (i & 4) != 0 ? InitSecurityBridge.BLANK_STRING : str2;
        str3 = (i & 8) != 0 ? InitSecurityBridge.BLANK_STRING : str3;
        str4 = (i & 16) != 0 ? InitSecurityBridge.BLANK_STRING : str4;
        str5 = (i & 32) != 0 ? InitSecurityBridge.BLANK_STRING : str5;
        z = (i & 256) != 0 ? false : z;
        boolean z3 = (i & 512) != 0;
        z2 = (i & 2048) != 0 ? false : z2;
        map = (i & 32768) != 0 ? i0.e() : map;
        i.f(styleVariant, "styleVariant");
        i.f(map, "extraParams");
        this.a = styleVariant;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = z;
        this.h = z3;
        this.i = true;
        this.j = z2;
        this.k = true;
        this.l = "shading";
        this.m = map;
    }
}
