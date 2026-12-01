package com.aliexpress.module.smart.sku.ui.component.bottombar;

import android.graphics.drawable.Drawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.smart.sku.ui.ultronfloors.normal.bottombarV2.data.Buttons;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f38074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f38075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f38076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f38077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f38078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f38079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f38080g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final Drawable f38081h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f38082i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f38083j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f38084k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final Buttons.ExtraMap f38085l;

    public a(String str, String str2, boolean z12, boolean z13, String str3, String str4, boolean z14, Drawable drawable, int i12, int i13, int i14, Buttons.ExtraMap extraMap, int i15) {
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
        Buttons.ExtraMap extraMap2 = (i15 & 4096) == 0 ? extraMap : null;
        this.f38074a = str;
        this.f38075b = str2;
        this.f38076c = z15;
        this.f38077d = z16;
        this.f38078e = str5;
        this.f38079f = str6;
        this.f38080g = z17;
        this.f38081h = drawable2;
        this.f38082i = i16;
        this.f38083j = i17;
        this.f38084k = i18;
        this.f38085l = extraMap2;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1848325490") ? (String) iSurgeon.surgeon$dispatch("1848325490", new Object[]{this}) : this.f38078e;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1611995718") ? ((Integer) iSurgeon.surgeon$dispatch("-1611995718", new Object[]{this})).intValue() : this.f38082i;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "482341472") ? (String) iSurgeon.surgeon$dispatch("482341472", new Object[]{this}) : this.f38079f;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-334939243") ? ((Boolean) iSurgeon.surgeon$dispatch("-334939243", new Object[]{this})).booleanValue() : this.f38080g;
    }

    @Nullable
    public final Drawable e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1392316113") ? (Drawable) iSurgeon.surgeon$dispatch("1392316113", new Object[]{this}) : this.f38081h;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1897317888")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1897317888", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (!i.a(this.f38074a, aVar.f38074a) || !i.a(this.f38075b, aVar.f38075b) || this.f38076c != aVar.f38076c || this.f38077d != aVar.f38077d || !i.a(this.f38078e, aVar.f38078e) || !i.a(this.f38079f, aVar.f38079f) || this.f38080g != aVar.f38080g || !i.a(this.f38081h, aVar.f38081h) || this.f38082i != aVar.f38082i || this.f38083j != aVar.f38083j || this.f38084k != aVar.f38084k || !i.a(this.f38085l, aVar.f38085l)) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-469247658") ? ((Boolean) iSurgeon.surgeon$dispatch("-469247658", new Object[]{this})).booleanValue() : this.f38077d;
    }

    @Nullable
    public final Buttons.ExtraMap g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1846152950") ? (Buttons.ExtraMap) iSurgeon.surgeon$dispatch("1846152950", new Object[]{this}) : this.f38085l;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "78580124") ? ((Boolean) iSurgeon.surgeon$dispatch("78580124", new Object[]{this})).booleanValue() : this.f38076c;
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
        if (InstrumentAPI.support(iSurgeon, "-1611744841")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1611744841", new Object[]{this})).intValue();
        }
        String str = this.f38074a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f38075b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z12 = this.f38076c;
        ?? r6 = z12;
        if (z12) {
            r6 = 1;
        }
        int i12 = (iHashCode2 + r6) * 31;
        boolean z13 = this.f38077d;
        ?? r12 = z13;
        if (z13) {
            r12 = 1;
        }
        int i13 = (i12 + r12) * 31;
        String str3 = this.f38078e;
        int iHashCode3 = (i13 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f38079f;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        boolean z14 = this.f38080g;
        int i14 = (iHashCode4 + (z14 ? 1 : z14)) * 31;
        Drawable drawable = this.f38081h;
        int iHashCode5 = (((((((((i14 + (drawable != null ? drawable.hashCode() : 0)) * 31) - 1) * 31) + this.f38082i) * 31) + this.f38083j) * 31) + this.f38084k) * 31;
        Buttons.ExtraMap extraMap = this.f38085l;
        return iHashCode5 + (extraMap != null ? extraMap.hashCode() : 0);
    }

    @Nullable
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1093466344") ? (String) iSurgeon.surgeon$dispatch("-1093466344", new Object[]{this}) : this.f38075b;
    }

    public final int j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1407379606") ? ((Integer) iSurgeon.surgeon$dispatch("-1407379606", new Object[]{this})).intValue() : this.f38084k;
    }

    @Nullable
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-497958856") ? (String) iSurgeon.surgeon$dispatch("-497958856", new Object[]{this}) : this.f38074a;
    }

    public final int l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1442211022") ? ((Integer) iSurgeon.surgeon$dispatch("-1442211022", new Object[]{this})).intValue() : this.f38083j;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-201011411")) {
            return (String) iSurgeon.surgeon$dispatch("-201011411", new Object[]{this});
        }
        return "BottomBarButtonItem(text=" + this.f38074a + ", subText=" + this.f38075b + ", show=" + this.f38076c + ", enable=" + this.f38077d + ", actionTarget=" + this.f38078e + ", backgroundColor=" + this.f38079f + ", backgroundDisableAlpha=" + this.f38080g + ", backgroundDrawable=" + this.f38081h + ", textColorFormServer=-1, background=" + this.f38082i + ", textColor=" + this.f38083j + ", subtitleTextColor=" + this.f38084k + ", extraMap=" + this.f38085l + ")";
    }
}
