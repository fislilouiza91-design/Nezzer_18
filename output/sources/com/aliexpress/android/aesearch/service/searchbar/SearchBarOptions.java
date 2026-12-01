package com.aliexpress.android.aesearch.service.searchbar;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchBarOptions {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final StyleVariant f19399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f19400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f19401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f19402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f19403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f19404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f19405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f19406h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f19407i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f19408j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f19409k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final String f19410l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f19411m;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/aesearch/service/searchbar/SearchBarOptions$StyleVariant;", "", "(Ljava/lang/String;I)V", "DEFAULT", "TRANSPARENT_BORDER", "harness-ae-search-service_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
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
        return InstrumentAPI.support(iSurgeon, "-167010954") ? (Map) iSurgeon.surgeon$dispatch("-167010954", new Object[]{this}) : this.f19411m;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1573748801") ? ((Boolean) iSurgeon.surgeon$dispatch("1573748801", new Object[]{this})).booleanValue() : this.f19405g;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1324029188") ? ((Boolean) iSurgeon.surgeon$dispatch("-1324029188", new Object[]{this})).booleanValue() : this.f19406h;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2067479990") ? ((Boolean) iSurgeon.surgeon$dispatch("-2067479990", new Object[]{this})).booleanValue() : this.f19408j;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2012860679") ? ((Boolean) iSurgeon.surgeon$dispatch("2012860679", new Object[]{this})).booleanValue() : this.f19407i;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068938946")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2068938946", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof SearchBarOptions) {
                SearchBarOptions searchBarOptions = (SearchBarOptions) obj;
                if (this.f19399a == searchBarOptions.f19399a && i.a(this.f19400b, searchBarOptions.f19400b) && i.a(this.f19401c, searchBarOptions.f19401c) && i.a(this.f19402d, searchBarOptions.f19402d) && i.a(this.f19403e, searchBarOptions.f19403e) && i.a(this.f19404f, searchBarOptions.f19404f) && this.f19405g == searchBarOptions.f19405g && this.f19406h == searchBarOptions.f19406h && this.f19407i == searchBarOptions.f19407i && this.f19408j == searchBarOptions.f19408j && this.f19409k == searchBarOptions.f19409k && i.a(this.f19410l, searchBarOptions.f19410l) && i.a(this.f19411m, searchBarOptions.f19411m)) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1576900665") ? ((Boolean) iSurgeon.surgeon$dispatch("-1576900665", new Object[]{this})).booleanValue() : this.f19409k;
    }

    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1736829173") ? (String) iSurgeon.surgeon$dispatch("-1736829173", new Object[]{this}) : this.f19403e;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1375154681") ? (String) iSurgeon.surgeon$dispatch("-1375154681", new Object[]{this}) : this.f19400b;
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
        ?? r6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-433375111")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-433375111", new Object[]{this})).intValue();
        }
        int iA = d1.a(d1.a(d1.a(d1.a(d1.a(this.f19399a.hashCode() * 31, 31, this.f19400b), 31, this.f19401c), 31, this.f19402d), 31, this.f19403e), 29791, this.f19404f);
        boolean z12 = this.f19405g;
        if (z12) {
            r6 = z12;
            r6 = 1;
        }
        r6 = z12;
        int i12 = (iA + r6) * 31;
        boolean z13 = this.f19406h;
        ?? r12 = z13;
        if (z13) {
            r12 = 1;
        }
        int i13 = (i12 + r12) * 31;
        boolean z14 = this.f19407i;
        ?? r13 = z14;
        if (z14) {
            r13 = 1;
        }
        int i14 = (i13 + r13) * 31;
        boolean z15 = this.f19408j;
        ?? r14 = z15;
        if (z15) {
            r14 = 1;
        }
        int i15 = (i14 + r14) * 31;
        boolean z16 = this.f19409k;
        return this.f19411m.hashCode() + d1.a((i15 + (z16 ? 1 : z16)) * 31, 961, this.f19410l);
    }

    @NotNull
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1104229514") ? (String) iSurgeon.surgeon$dispatch("-1104229514", new Object[]{this}) : this.f19402d;
    }

    @NotNull
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2049047879") ? (String) iSurgeon.surgeon$dispatch("-2049047879", new Object[]{this}) : this.f19401c;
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
        return InstrumentAPI.support(iSurgeon, "876656957") ? (StyleVariant) iSurgeon.surgeon$dispatch("876656957", new Object[]{this}) : this.f19399a;
    }

    @NotNull
    public final String m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1932166723") ? (String) iSurgeon.surgeon$dispatch("-1932166723", new Object[]{this}) : this.f19410l;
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
        StringBuilder sb2 = new StringBuilder("SearchBarOptions(styleVariant=");
        sb2.append(this.f19399a);
        sb2.append(", pageName=");
        sb2.append(this.f19400b);
        sb2.append(", spm=");
        sb2.append(this.f19401c);
        sb2.append(", photoSource=");
        sb2.append(this.f19402d);
        sb2.append(", osf=");
        sb2.append(this.f19403e);
        sb2.append(", from=");
        sb2.append(this.f19404f);
        sb2.append(", itemId=null, staticText=null, needBackIcon=");
        sb2.append(this.f19405g);
        sb2.append(", needCamera=");
        sb2.append(this.f19406h);
        sb2.append(", needSearchButton=");
        sb2.append(this.f19407i);
        sb2.append(", needMessage=");
        sb2.append(this.f19408j);
        sb2.append(", needShading=");
        sb2.append(this.f19409k);
        sb2.append(", textMode=");
        sb2.append(this.f19410l);
        sb2.append(", widthDp=null, extraParams=");
        return m.b(sb2, this.f19411m, ')');
    }

    public SearchBarOptions(StyleVariant styleVariant, String str, String str2, String str3, String str4, String str5, boolean z12, boolean z13, Map extraParams, int i12) {
        styleVariant = (i12 & 1) != 0 ? StyleVariant.DEFAULT : styleVariant;
        str = (i12 & 2) != 0 ? "" : str;
        str2 = (i12 & 4) != 0 ? "" : str2;
        str3 = (i12 & 8) != 0 ? "" : str3;
        str4 = (i12 & 16) != 0 ? "" : str4;
        str5 = (i12 & 32) != 0 ? "" : str5;
        z12 = (i12 & 256) != 0 ? false : z12;
        boolean z14 = (i12 & 512) != 0;
        z13 = (i12 & 2048) != 0 ? false : z13;
        extraParams = (i12 & 32768) != 0 ? i0.e() : extraParams;
        i.f(styleVariant, "styleVariant");
        i.f(extraParams, "extraParams");
        this.f19399a = styleVariant;
        this.f19400b = str;
        this.f19401c = str2;
        this.f19402d = str3;
        this.f19403e = str4;
        this.f19404f = str5;
        this.f19405g = z12;
        this.f19406h = z14;
        this.f19407i = true;
        this.f19408j = z13;
        this.f19409k = true;
        this.f19410l = "shading";
        this.f19411m = extraParams;
    }
}
