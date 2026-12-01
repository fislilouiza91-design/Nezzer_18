package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import android.graphics.drawable.Drawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.data.bottombar.AISkuBottomBarButtons;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final String a;

    @Nullable
    public final String b;
    public final boolean c;
    public final boolean d;

    @Nullable
    public final String e;

    @Nullable
    public final String f;
    public final boolean g;

    @Nullable
    public final Drawable h;
    public final int i;
    public final int j;
    public final int k;

    @Nullable
    public final AISkuBottomBarButtons.ExtraMap l;

    public a(String str, String str2, boolean z, boolean z2, String str3, String str4, boolean z3, Drawable drawable, int i, int i2, int i3, AISkuBottomBarButtons.ExtraMap extraMap, int i4) {
        str2 = (i4 & 2) != 0 ? null : str2;
        boolean z4 = (i4 & 4) != 0 ? true : z;
        boolean z5 = (i4 & 8) == 0 ? z2 : true;
        String str5 = (i4 & 16) != 0 ? null : str3;
        String str6 = (i4 & 32) != 0 ? null : str4;
        boolean z6 = (i4 & 64) != 0 ? false : z3;
        Drawable drawable2 = (i4 & 128) != 0 ? null : drawable;
        int i5 = (i4 & 512) != 0 ? -1 : i;
        int i6 = (i4 & 1024) != 0 ? Integer.MAX_VALUE : i2;
        int i7 = (i4 & 2048) == 0 ? i3 : Integer.MAX_VALUE;
        AISkuBottomBarButtons.ExtraMap extraMap2 = (i4 & 4096) == 0 ? extraMap : null;
        this.a = str;
        this.b = str2;
        this.c = z4;
        this.d = z5;
        this.e = str5;
        this.f = str6;
        this.g = z6;
        this.h = drawable2;
        this.i = i5;
        this.j = i6;
        this.k = i7;
        this.l = extraMap2;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1824383199") ? (String) iSurgeon.surgeon$dispatch("-1824383199", new Object[]{this}) : this.e;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1589480341") ? ((Integer) iSurgeon.surgeon$dispatch("-1589480341", new Object[]{this})).intValue() : this.i;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1109653073") ? (String) iSurgeon.surgeon$dispatch("1109653073", new Object[]{this}) : this.f;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "957565126") ? ((Boolean) iSurgeon.surgeon$dispatch("957565126", new Object[]{this})).booleanValue() : this.g;
    }

    @Nullable
    public final Drawable e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1764596608") ? (Drawable) iSurgeon.surgeon$dispatch("1764596608", new Object[]{this}) : this.h;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-554840401")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-554840401", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d && kotlin.jvm.internal.i.a(this.e, aVar.e) && kotlin.jvm.internal.i.a(this.f, aVar.f) && this.g == aVar.g && kotlin.jvm.internal.i.a(this.h, aVar.h) && this.i == aVar.i && this.j == aVar.j && this.k == aVar.k && kotlin.jvm.internal.i.a(this.l, aVar.l)) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1703700615") ? ((Boolean) iSurgeon.surgeon$dispatch("1703700615", new Object[]{this})).booleanValue() : this.d;
    }

    @Nullable
    public final AISkuBottomBarButtons.ExtraMap g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "843358226") ? (AISkuBottomBarButtons.ExtraMap) iSurgeon.surgeon$dispatch("843358226", new Object[]{this}) : this.l;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "130003213") ? ((Boolean) iSurgeon.surgeon$dispatch("130003213", new Object[]{this})).booleanValue() : this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v5, types: [int] */
    /* JADX WARN: Type inference failed for: r3v7, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-17629082")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-17629082", new Object[]{this})).intValue();
        }
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        boolean z = this.c;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        int i = (iHashCode2 + r3) * 31;
        boolean z2 = this.d;
        ?? r4 = z2;
        if (z2) {
            r4 = 1;
        }
        int i2 = (i + r4) * 31;
        String str3 = this.e;
        int iHashCode3 = (i2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        boolean z3 = this.g;
        int i3 = (iHashCode4 + (z3 ? 1 : z3)) * 31;
        Drawable drawable = this.h;
        int iHashCode5 = (((((((((i3 + (drawable == null ? 0 : drawable.hashCode())) * 31) - 1) * 31) + this.i) * 31) + this.j) * 31) + this.k) * 31;
        AISkuBottomBarButtons.ExtraMap extraMap = this.l;
        return iHashCode5 + (extraMap != null ? extraMap.hashCode() : 0);
    }

    @Nullable
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-242316279") ? (String) iSurgeon.surgeon$dispatch("-242316279", new Object[]{this}) : this.b;
    }

    public final int j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2072391783") ? ((Integer) iSurgeon.surgeon$dispatch("-2072391783", new Object[]{this})).intValue() : this.k;
    }

    @Nullable
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1344850151") ? (String) iSurgeon.surgeon$dispatch("1344850151", new Object[]{this}) : this.a;
    }

    public final int l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-887295391") ? ((Integer) iSurgeon.surgeon$dispatch("-887295391", new Object[]{this})).intValue() : this.j;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1091492958")) {
            return (String) iSurgeon.surgeon$dispatch("1091492958", new Object[]{this});
        }
        return "AISkuBottomBarButtonItem(text=" + this.a + ", subText=" + this.b + ", show=" + this.c + ", enable=" + this.d + ", actionTarget=" + this.e + ", backgroundColor=" + this.f + ", backgroundDisableAlpha=" + this.g + ", backgroundDrawable=" + this.h + ", textColorFormServer=-1, background=" + this.i + ", textColor=" + this.j + ", subtitleTextColor=" + this.k + ", extraMap=" + this.l + ')';
    }
}
