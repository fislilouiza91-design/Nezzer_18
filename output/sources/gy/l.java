package gy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f54122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f54123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f54124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final j f54125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final k f54126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f54127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f54128g;

    public l(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable j jVar, @Nullable k kVar, boolean z12, boolean z13) {
        this.f54122a = str;
        this.f54123b = str2;
        this.f54124c = str3;
        this.f54125d = jVar;
        this.f54126e = kVar;
        this.f54127f = z12;
        this.f54128g = z13;
    }

    public static l a(l lVar) {
        String str = lVar.f54122a;
        String str2 = lVar.f54123b;
        String str3 = lVar.f54124c;
        j jVar = lVar.f54125d;
        k kVar = lVar.f54126e;
        boolean z12 = lVar.f54128g;
        lVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1787550011") ? (l) iSurgeon.surgeon$dispatch("-1787550011", new Object[]{lVar, str, str2, str3, jVar, kVar, true, Boolean.valueOf(z12)}) : new l(str, str2, str3, jVar, kVar, true, z12);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-488252070") ? ((Boolean) iSurgeon.surgeon$dispatch("-488252070", new Object[]{this})).booleanValue() : this.f54127f;
    }

    @Nullable
    public final j c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "102224456") ? (j) iSurgeon.surgeon$dispatch("102224456", new Object[]{this}) : this.f54125d;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1620821126") ? (String) iSurgeon.surgeon$dispatch("1620821126", new Object[]{this}) : this.f54123b;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2015260325") ? (String) iSurgeon.surgeon$dispatch("-2015260325", new Object[]{this}) : this.f54122a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1275662216")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1275662216", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.i.a(this.f54122a, lVar.f54122a) && kotlin.jvm.internal.i.a(this.f54123b, lVar.f54123b) && kotlin.jvm.internal.i.a(this.f54124c, lVar.f54124c) && kotlin.jvm.internal.i.a(this.f54125d, lVar.f54125d) && kotlin.jvm.internal.i.a(this.f54126e, lVar.f54126e) && this.f54127f == lVar.f54127f && this.f54128g == lVar.f54128g;
    }

    @Nullable
    public final k f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "427001446") ? (k) iSurgeon.surgeon$dispatch("427001446", new Object[]{this}) : this.f54126e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1163733969")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1163733969", new Object[]{this})).intValue();
        }
        String str = this.f54122a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f54123b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f54124c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        j jVar = this.f54125d;
        int iHashCode4 = (iHashCode3 + (jVar == null ? 0 : jVar.hashCode())) * 31;
        k kVar = this.f54126e;
        int iHashCode5 = (iHashCode4 + (kVar != null ? kVar.hashCode() : 0)) * 31;
        boolean z12 = this.f54127f;
        ?? r1 = z12;
        if (z12) {
            r1 = 1;
        }
        int i12 = (iHashCode5 + r1) * 31;
        boolean z13 = this.f54128g;
        return i12 + (z13 ? 1 : z13);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220853173")) {
            return (String) iSurgeon.surgeon$dispatch("220853173", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ShadingWord(query=");
        sb2.append(this.f54122a);
        sb2.append(", placeholder=");
        sb2.append(this.f54123b);
        sb2.append(", color=");
        sb2.append(this.f54124c);
        sb2.append(", image=");
        sb2.append(this.f54125d);
        sb2.append(", traceInfo=");
        sb2.append(this.f54126e);
        sb2.append(", fromMemoryCache=");
        sb2.append(this.f54127f);
        sb2.append(", fromCache=");
        return androidx.recyclerview.widget.c.c(sb2, this.f54128g, ')');
    }
}
