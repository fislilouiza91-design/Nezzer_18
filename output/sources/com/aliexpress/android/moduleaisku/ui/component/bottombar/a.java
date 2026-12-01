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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f22504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f22505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f22506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f22507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f22508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f22509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f22510g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final Drawable f22511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f22512i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f22513j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f22514k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final AISkuBottomBarButtons.ExtraMap f22515l;

    public a(String str, String str2, boolean z12, boolean z13, String str3, String str4, boolean z14, Drawable drawable, int i12, int i13, int i14, AISkuBottomBarButtons.ExtraMap extraMap, int i15) {
        str2 = (i15 & 2) != 0 ? null : str2;
        boolean z15 = (i15 & 4) != 0 ? true : z12;
        boolean z16 = (i15 & 8) == 0 ? z13 : true;
        String str5 = (i15 & 16) != 0 ? null : str3;
        String str6 = (i15 & 32) != 0 ? null : str4;
        boolean z17 = (i15 & 64) != 0 ? false : z14;
        Drawable drawable2 = (i15 & 128) != 0 ? null : drawable;
        int i16 = (i15 & 512) != 0 ? -1 : i12;
        int i17 = (i15 & 1024) != 0 ? Integer.MAX_VALUE : i13;
        int i18 = (i15 & 2048) == 0 ? i14 : Integer.MAX_VALUE;
        AISkuBottomBarButtons.ExtraMap extraMap2 = (i15 & 4096) == 0 ? extraMap : null;
        this.f22504a = str;
        this.f22505b = str2;
        this.f22506c = z15;
        this.f22507d = z16;
        this.f22508e = str5;
        this.f22509f = str6;
        this.f22510g = z17;
        this.f22511h = drawable2;
        this.f22512i = i16;
        this.f22513j = i17;
        this.f22514k = i18;
        this.f22515l = extraMap2;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1824383199") ? (String) iSurgeon.surgeon$dispatch("-1824383199", new Object[]{this}) : this.f22508e;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1589480341") ? ((Integer) iSurgeon.surgeon$dispatch("-1589480341", new Object[]{this})).intValue() : this.f22512i;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1109653073") ? (String) iSurgeon.surgeon$dispatch("1109653073", new Object[]{this}) : this.f22509f;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "957565126") ? ((Boolean) iSurgeon.surgeon$dispatch("957565126", new Object[]{this})).booleanValue() : this.f22510g;
    }

    @Nullable
    public final Drawable e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1764596608") ? (Drawable) iSurgeon.surgeon$dispatch("1764596608", new Object[]{this}) : this.f22511h;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-554840401")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-554840401", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (kotlin.jvm.internal.i.a(this.f22504a, aVar.f22504a) && kotlin.jvm.internal.i.a(this.f22505b, aVar.f22505b) && this.f22506c == aVar.f22506c && this.f22507d == aVar.f22507d && kotlin.jvm.internal.i.a(this.f22508e, aVar.f22508e) && kotlin.jvm.internal.i.a(this.f22509f, aVar.f22509f) && this.f22510g == aVar.f22510g && kotlin.jvm.internal.i.a(this.f22511h, aVar.f22511h) && this.f22512i == aVar.f22512i && this.f22513j == aVar.f22513j && this.f22514k == aVar.f22514k && kotlin.jvm.internal.i.a(this.f22515l, aVar.f22515l)) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1703700615") ? ((Boolean) iSurgeon.surgeon$dispatch("1703700615", new Object[]{this})).booleanValue() : this.f22507d;
    }

    @Nullable
    public final AISkuBottomBarButtons.ExtraMap g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "843358226") ? (AISkuBottomBarButtons.ExtraMap) iSurgeon.surgeon$dispatch("843358226", new Object[]{this}) : this.f22515l;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "130003213") ? ((Boolean) iSurgeon.surgeon$dispatch("130003213", new Object[]{this})).booleanValue() : this.f22506c;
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
        String str = this.f22504a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f22505b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        boolean z12 = this.f22506c;
        ?? r6 = z12;
        if (z12) {
            r6 = 1;
        }
        int i12 = (iHashCode2 + r6) * 31;
        boolean z13 = this.f22507d;
        ?? r12 = z13;
        if (z13) {
            r12 = 1;
        }
        int i13 = (i12 + r12) * 31;
        String str3 = this.f22508e;
        int iHashCode3 = (i13 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f22509f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        boolean z14 = this.f22510g;
        int i14 = (iHashCode4 + (z14 ? 1 : z14)) * 31;
        Drawable drawable = this.f22511h;
        int iHashCode5 = (((((((((i14 + (drawable == null ? 0 : drawable.hashCode())) * 31) - 1) * 31) + this.f22512i) * 31) + this.f22513j) * 31) + this.f22514k) * 31;
        AISkuBottomBarButtons.ExtraMap extraMap = this.f22515l;
        return iHashCode5 + (extraMap != null ? extraMap.hashCode() : 0);
    }

    @Nullable
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-242316279") ? (String) iSurgeon.surgeon$dispatch("-242316279", new Object[]{this}) : this.f22505b;
    }

    public final int j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2072391783") ? ((Integer) iSurgeon.surgeon$dispatch("-2072391783", new Object[]{this})).intValue() : this.f22514k;
    }

    @Nullable
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1344850151") ? (String) iSurgeon.surgeon$dispatch("1344850151", new Object[]{this}) : this.f22504a;
    }

    public final int l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-887295391") ? ((Integer) iSurgeon.surgeon$dispatch("-887295391", new Object[]{this})).intValue() : this.f22513j;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1091492958")) {
            return (String) iSurgeon.surgeon$dispatch("1091492958", new Object[]{this});
        }
        return "AISkuBottomBarButtonItem(text=" + this.f22504a + ", subText=" + this.f22505b + ", show=" + this.f22506c + ", enable=" + this.f22507d + ", actionTarget=" + this.f22508e + ", backgroundColor=" + this.f22509f + ", backgroundDisableAlpha=" + this.f22510g + ", backgroundDrawable=" + this.f22511h + ", textColorFormServer=-1, background=" + this.f22512i + ", textColor=" + this.f22513j + ", subtitleTextColor=" + this.f22514k + ", extraMap=" + this.f22515l + ')';
    }
}
