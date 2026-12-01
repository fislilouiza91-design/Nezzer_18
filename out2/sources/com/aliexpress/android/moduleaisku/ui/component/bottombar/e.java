package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.product.service.pojo.ProductUltronDetail;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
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

    @Nullable
    public final ProductUltronDetail.RibbonInfo l;
    public final boolean m;

    public e(a aVar, a aVar2, a aVar3, a aVar4, a aVar5, a aVar6, a aVar7, a aVar8, ProductUltronDetail.RibbonInfo ribbonInfo, boolean z, int i) {
        a aVar9 = o.b;
        aVar4 = (i & 32) != 0 ? o.a.f() : aVar4;
        aVar5 = (i & 64) != 0 ? o.a.f() : aVar5;
        aVar6 = (i & 128) != 0 ? o.a.f() : aVar6;
        aVar7 = (i & 256) != 0 ? o.a.f() : aVar7;
        aVar8 = (i & 512) != 0 ? o.a.f() : aVar8;
        z = (i & 4096) != 0 ? false : z;
        kotlin.jvm.internal.i.f(aVar, "addCartBtnItem");
        kotlin.jvm.internal.i.f(aVar2, "remindMeBtnItem");
        kotlin.jvm.internal.i.f(aVar3, "buyNowBtnItem");
        kotlin.jvm.internal.i.f(aVar4, "groupBuyNormalBtnItem");
        kotlin.jvm.internal.i.f(aVar5, "groupBuyBtnItem");
        kotlin.jvm.internal.i.f(aVar6, "jumpUrlBtnItem");
        kotlin.jvm.internal.i.f(aVar7, "findSimilarBtnItem");
        kotlin.jvm.internal.i.f(aVar8, "shareBtnItem");
        this.a = aVar9;
        this.b = aVar9;
        this.c = aVar;
        this.d = aVar2;
        this.e = aVar3;
        this.f = aVar4;
        this.g = aVar5;
        this.h = aVar6;
        this.i = aVar7;
        this.j = aVar8;
        this.k = aVar9;
        this.l = ribbonInfo;
        this.m = z;
    }

    @NotNull
    public final a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "524615532") ? (a) iSurgeon.surgeon$dispatch("524615532", new Object[]{this}) : this.c;
    }

    @NotNull
    public final a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-172466029") ? (a) iSurgeon.surgeon$dispatch("-172466029", new Object[]{this}) : this.e;
    }

    @NotNull
    public final a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-431817733") ? (a) iSurgeon.surgeon$dispatch("-431817733", new Object[]{this}) : this.i;
    }

    @NotNull
    public final a d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1341080548") ? (a) iSurgeon.surgeon$dispatch("-1341080548", new Object[]{this}) : this.g;
    }

    @NotNull
    public final a e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "118228341") ? (a) iSurgeon.surgeon$dispatch("118228341", new Object[]{this}) : this.f;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1582497925")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1582497925", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.i.a(this.a, eVar.a) && kotlin.jvm.internal.i.a(this.b, eVar.b) && kotlin.jvm.internal.i.a(this.c, eVar.c) && kotlin.jvm.internal.i.a(this.d, eVar.d) && kotlin.jvm.internal.i.a(this.e, eVar.e) && kotlin.jvm.internal.i.a(this.f, eVar.f) && kotlin.jvm.internal.i.a(this.g, eVar.g) && kotlin.jvm.internal.i.a(this.h, eVar.h) && kotlin.jvm.internal.i.a(this.i, eVar.i) && kotlin.jvm.internal.i.a(this.j, eVar.j) && kotlin.jvm.internal.i.a(this.k, eVar.k) && kotlin.jvm.internal.i.a(this.l, eVar.l) && this.m == eVar.m;
    }

    @NotNull
    public final a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "106712172") ? (a) iSurgeon.surgeon$dispatch("106712172", new Object[]{this}) : this.h;
    }

    @NotNull
    public final a g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1687181178") ? (a) iSurgeon.surgeon$dispatch("-1687181178", new Object[]{this}) : this.b;
    }

    @NotNull
    public final a h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2089502182") ? (a) iSurgeon.surgeon$dispatch("2089502182", new Object[]{this}) : this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v26, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1093836348")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1093836348", new Object[]{this})).intValue();
        }
        int iHashCode = (this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        ProductUltronDetail.RibbonInfo ribbonInfo = this.l;
        int iHashCode2 = (iHashCode + (ribbonInfo != null ? ribbonInfo.hashCode() : 0)) * 31;
        boolean z = this.m;
        return iHashCode2 + (z ? 1 : z);
    }

    @Nullable
    public final ProductUltronDetail.RibbonInfo i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "43156236") ? (ProductUltronDetail.RibbonInfo) iSurgeon.surgeon$dispatch("43156236", new Object[]{this}) : this.l;
    }

    @NotNull
    public final a j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "608679150") ? (a) iSurgeon.surgeon$dispatch("608679150", new Object[]{this}) : this.j;
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1159226662") ? ((Boolean) iSurgeon.surgeon$dispatch("1159226662", new Object[]{this})).booleanValue() : this.m;
    }

    @NotNull
    public final a l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1476979924") ? (a) iSurgeon.surgeon$dispatch("-1476979924", new Object[]{this}) : this.a;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1370495672")) {
            return (String) iSurgeon.surgeon$dispatch("-1370495672", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AISkuBottomBarState(storeBtnItem=");
        sb.append(this.a);
        sb.append(", messageBtnItem=");
        sb.append(this.b);
        sb.append(", addCartBtnItem=");
        sb.append(this.c);
        sb.append(", remindMeBtnItem=");
        sb.append(this.d);
        sb.append(", buyNowBtnItem=");
        sb.append(this.e);
        sb.append(", groupBuyNormalBtnItem=");
        sb.append(this.f);
        sb.append(", groupBuyBtnItem=");
        sb.append(this.g);
        sb.append(", jumpUrlBtnItem=");
        sb.append(this.h);
        sb.append(", findSimilarBtnItem=");
        sb.append(this.i);
        sb.append(", shareBtnItem=");
        sb.append(this.j);
        sb.append(", applyBundleSaleItem=");
        sb.append(this.k);
        sb.append(", ribbonInfo=");
        sb.append(this.l);
        sb.append(", showCoin=");
        return androidx.recyclerview.widget.c.c(sb, this.m, ')');
    }
}
