package z50;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final a a;

    @NotNull
    public final a b;

    @NotNull
    public final a c;

    @NotNull
    public final a d;

    @NotNull
    public final a e;

    @NotNull
    public final a f;

    @NotNull
    public final a g;

    @NotNull
    public final a h;

    @NotNull
    public final a i;

    @NotNull
    public final a j;

    @NotNull
    public final a k;

    @NotNull
    public final a l;

    @NotNull
    public final a m;

    @Nullable
    public final g n;

    @Nullable
    public final c o;
    public final boolean p;

    @Nullable
    public final String q;

    public d() {
        this((a) null, (a) null, (a) null, (a) null, (a) null, (a) null, (a) null, (a) null, (a) null, (a) null, (a) null, (a) null, (g) null, (c) null, false, (String) null, 131071);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static d a(d dVar, a aVar, a aVar2, a aVar3, a aVar4, a aVar5, a aVar6, a aVar7, a aVar8, int i) {
        a aVar9 = (i & 1) != 0 ? dVar.a : aVar;
        a aVar10 = (i & 2) != 0 ? dVar.b : aVar2;
        a aVar11 = (i & 4) != 0 ? dVar.c : aVar3;
        a aVar12 = (i & 8) != 0 ? dVar.d : aVar4;
        a aVar13 = (i & 32) != 0 ? dVar.f : aVar5;
        a aVar14 = (i & 64) != 0 ? dVar.g : aVar6;
        a aVar15 = (i & 128) != 0 ? dVar.h : aVar7;
        a aVar16 = (i & 2048) != 0 ? dVar.l : aVar8;
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon, "-1637699287");
        a aVar17 = dVar.e;
        a aVar18 = dVar.i;
        a aVar19 = dVar.j;
        a aVar20 = dVar.k;
        a aVar21 = dVar.m;
        g gVar = dVar.n;
        c cVar = dVar.o;
        boolean z = dVar.p;
        String str = dVar.q;
        if (zSupport) {
            return (d) iSurgeon.surgeon$dispatch("-1637699287", new Object[]{dVar, aVar9, aVar10, aVar11, aVar12, aVar17, aVar13, aVar14, aVar15, aVar18, aVar19, aVar20, aVar16, aVar21, gVar, cVar, Boolean.valueOf(z), str});
        }
        i.f(aVar9, "firstLeftBtn");
        i.f(aVar10, "secondLeftBtn");
        i.f(aVar11, "thirdLeftBtn");
        i.f(aVar12, "addCartBtnItem");
        i.f(aVar17, "buyNowBtnItem");
        i.f(aVar13, "remindMeBtnItem");
        i.f(aVar14, "groupBuyNormalBtnItem");
        i.f(aVar15, "groupBuyBtnItem");
        i.f(aVar18, "shareBtnItem");
        i.f(aVar19, "jumpUrlBtnItem");
        i.f(aVar20, "findSimilarBtnItem");
        i.f(aVar16, "ladderAddCartBtnItem");
        i.f(aVar21, "applyBundleSaleItem");
        return new d(aVar9, aVar10, aVar11, aVar12, aVar17, aVar13, aVar14, aVar15, aVar18, aVar19, aVar20, aVar16, aVar21, gVar, cVar, z, str);
    }

    @NotNull
    public final a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1323565859") ? (a) iSurgeon.surgeon$dispatch("-1323565859", new Object[]{this}) : this.d;
    }

    @NotNull
    public final a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1387376237") ? (a) iSurgeon.surgeon$dispatch("1387376237", new Object[]{this}) : this.m;
    }

    @Nullable
    public final c d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1971882966") ? (c) iSurgeon.surgeon$dispatch("1971882966", new Object[]{this}) : this.o;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1835004547") ? (String) iSurgeon.surgeon$dispatch("-1835004547", new Object[]{this}) : this.q;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-400173370")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-400173370", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return i.a(this.a, dVar.a) && i.a(this.b, dVar.b) && i.a(this.c, dVar.c) && i.a(this.d, dVar.d) && i.a(this.e, dVar.e) && i.a(this.f, dVar.f) && i.a(this.g, dVar.g) && i.a(this.h, dVar.h) && i.a(this.i, dVar.i) && i.a(this.j, dVar.j) && i.a(this.k, dVar.k) && i.a(this.l, dVar.l) && i.a(this.m, dVar.m) && i.a(this.n, dVar.n) && i.a(this.o, dVar.o) && this.p == dVar.p && i.a(this.q, dVar.q);
    }

    @NotNull
    public final a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1912448952") ? (a) iSurgeon.surgeon$dispatch("1912448952", new Object[]{this}) : this.e;
    }

    @NotNull
    public final a g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1326601234") ? (a) iSurgeon.surgeon$dispatch("-1326601234", new Object[]{this}) : this.k;
    }

    @NotNull
    public final a h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1735675302") ? (a) iSurgeon.surgeon$dispatch("1735675302", new Object[]{this}) : this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "299112061")) {
            return ((Integer) iSurgeon.surgeon$dispatch("299112061", new Object[]{this})).intValue();
        }
        int iHashCode = (this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        g gVar = this.n;
        int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        c cVar = this.o;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        boolean z = this.p;
        int i = (iHashCode3 + (z ? 1 : z)) * 31;
        String str = this.q;
        return i + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final a i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "895680975") ? (a) iSurgeon.surgeon$dispatch("895680975", new Object[]{this}) : this.h;
    }

    @NotNull
    public final a j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1062144918") ? (a) iSurgeon.surgeon$dispatch("1062144918", new Object[]{this}) : this.g;
    }

    @NotNull
    public final a k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-316010531") ? (a) iSurgeon.surgeon$dispatch("-316010531", new Object[]{this}) : this.j;
    }

    @NotNull
    public final a l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-294389797") ? (a) iSurgeon.surgeon$dispatch("-294389797", new Object[]{this}) : this.l;
    }

    @NotNull
    public final a m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1764912325") ? (a) iSurgeon.surgeon$dispatch("1764912325", new Object[]{this}) : this.f;
    }

    @Nullable
    public final g n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-609317250") ? (g) iSurgeon.surgeon$dispatch("-609317250", new Object[]{this}) : this.n;
    }

    @NotNull
    public final a o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-514686922") ? (a) iSurgeon.surgeon$dispatch("-514686922", new Object[]{this}) : this.b;
    }

    @NotNull
    public final a p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "228567259") ? (a) iSurgeon.surgeon$dispatch("228567259", new Object[]{this}) : this.i;
    }

    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-612271803") ? ((Boolean) iSurgeon.surgeon$dispatch("-612271803", new Object[]{this})).booleanValue() : this.p;
    }

    @NotNull
    public final a r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "475940573") ? (a) iSurgeon.surgeon$dispatch("475940573", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1591203623")) {
            return (String) iSurgeon.surgeon$dispatch("1591203623", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("BottomBarState(firstLeftBtn=");
        sb.append(this.a);
        sb.append(", secondLeftBtn=");
        sb.append(this.b);
        sb.append(", thirdLeftBtn=");
        sb.append(this.c);
        sb.append(", addCartBtnItem=");
        sb.append(this.d);
        sb.append(", buyNowBtnItem=");
        sb.append(this.e);
        sb.append(", remindMeBtnItem=");
        sb.append(this.f);
        sb.append(", groupBuyNormalBtnItem=");
        sb.append(this.g);
        sb.append(", groupBuyBtnItem=");
        sb.append(this.h);
        sb.append(", shareBtnItem=");
        sb.append(this.i);
        sb.append(", jumpUrlBtnItem=");
        sb.append(this.j);
        sb.append(", findSimilarBtnItem=");
        sb.append(this.k);
        sb.append(", ladderAddCartBtnItem=");
        sb.append(this.l);
        sb.append(", applyBundleSaleItem=");
        sb.append(this.m);
        sb.append(", ribbonInfo=");
        sb.append(this.n);
        sb.append(", bottomBarOverrideItem=");
        sb.append(this.o);
        sb.append(", showCoin=");
        sb.append(this.p);
        sb.append(", buttonArrangement=");
        return z0.b(sb, this.q, ')');
    }

    public d(@NotNull a aVar, @NotNull a aVar2, @NotNull a aVar3, @NotNull a aVar4, @NotNull a aVar5, @NotNull a aVar6, @NotNull a aVar7, @NotNull a aVar8, @NotNull a aVar9, @NotNull a aVar10, @NotNull a aVar11, @NotNull a aVar12, @NotNull a aVar13, @Nullable g gVar, @Nullable c cVar, boolean z, @Nullable String str) {
        i.f(aVar, "firstLeftBtn");
        i.f(aVar2, "secondLeftBtn");
        i.f(aVar3, "thirdLeftBtn");
        i.f(aVar4, "addCartBtnItem");
        i.f(aVar5, "buyNowBtnItem");
        i.f(aVar6, "remindMeBtnItem");
        i.f(aVar7, "groupBuyNormalBtnItem");
        i.f(aVar8, "groupBuyBtnItem");
        i.f(aVar9, "shareBtnItem");
        i.f(aVar10, "jumpUrlBtnItem");
        i.f(aVar11, "findSimilarBtnItem");
        i.f(aVar12, "ladderAddCartBtnItem");
        i.f(aVar13, "applyBundleSaleItem");
        this.a = aVar;
        this.b = aVar2;
        this.c = aVar3;
        this.d = aVar4;
        this.e = aVar5;
        this.f = aVar6;
        this.g = aVar7;
        this.h = aVar8;
        this.i = aVar9;
        this.j = aVar10;
        this.k = aVar11;
        this.l = aVar12;
        this.m = aVar13;
        this.n = gVar;
        this.o = cVar;
        this.p = z;
        this.q = str;
    }

    public /* synthetic */ d(a aVar, a aVar2, a aVar3, a aVar4, a aVar5, a aVar6, a aVar7, a aVar8, a aVar9, a aVar10, a aVar11, a aVar12, g gVar, c cVar, boolean z, String str, int i) {
        this((i & 1) != 0 ? e.a() : aVar, (i & 2) != 0 ? e.a() : aVar2, (i & 4) != 0 ? e.a() : aVar3, (i & 8) != 0 ? e.a() : aVar4, (i & 16) != 0 ? e.a() : aVar5, (i & 32) != 0 ? e.a() : aVar6, (i & 64) != 0 ? e.a() : aVar7, (i & 128) != 0 ? e.a() : aVar8, (i & 256) != 0 ? e.a() : aVar9, (i & 512) != 0 ? e.a() : aVar10, (i & 1024) != 0 ? e.a() : aVar11, (i & 2048) != 0 ? e.a() : aVar12, e.a(), (i & 8192) != 0 ? null : gVar, (i & 16384) != 0 ? null : cVar, (32768 & i) != 0 ? false : z, (i & 65536) != 0 ? null : str);
    }
}
