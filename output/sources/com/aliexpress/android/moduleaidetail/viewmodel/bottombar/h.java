package com.aliexpress.android.moduleaidetail.viewmodel.bottombar;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f22221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f22222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f22223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f22224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f22225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f22226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f22227g;

    public h(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, boolean z12) {
        this.f22221a = str;
        this.f22222b = str2;
        this.f22223c = str3;
        this.f22224d = str4;
        this.f22225e = z12;
        this.f22226f = str5;
        this.f22227g = str6;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "872870132") ? (String) iSurgeon.surgeon$dispatch("872870132", new Object[]{this}) : this.f22224d;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-200687081") ? (String) iSurgeon.surgeon$dispatch("-200687081", new Object[]{this}) : this.f22227g;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "682579259") ? (String) iSurgeon.surgeon$dispatch("682579259", new Object[]{this}) : this.f22226f;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "88833260") ? (String) iSurgeon.surgeon$dispatch("88833260", new Object[]{this}) : this.f22221a;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1495580097") ? (String) iSurgeon.surgeon$dispatch("-1495580097", new Object[]{this}) : this.f22223c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1971036201")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1971036201", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return i.a(this.f22221a, hVar.f22221a) && i.a(this.f22222b, hVar.f22222b) && i.a(this.f22223c, hVar.f22223c) && i.a(this.f22224d, hVar.f22224d) && this.f22225e == hVar.f22225e && i.a(this.f22226f, hVar.f22226f) && i.a(this.f22227g, hVar.f22227g);
    }

    @Nullable
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "912681498") ? (String) iSurgeon.surgeon$dispatch("912681498", new Object[]{this}) : this.f22222b;
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1875751014") ? ((Boolean) iSurgeon.surgeon$dispatch("1875751014", new Object[]{this})).booleanValue() : this.f22225e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-617151008")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-617151008", new Object[]{this})).intValue();
        }
        String str = this.f22221a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f22222b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f22223c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f22224d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        boolean z12 = this.f22225e;
        int i12 = (iHashCode4 + (z12 ? 1 : z12)) * 31;
        String str5 = this.f22226f;
        int iHashCode5 = (i12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f22227g;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2084256292")) {
            return (String) iSurgeon.surgeon$dispatch("2084256292", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("NNAddCartParams(productId=");
        sb2.append(this.f22221a);
        sb2.append(", skuId=");
        sb2.append(this.f22222b);
        sb2.append(", quantity=");
        sb2.append(this.f22223c);
        sb2.append(", business=");
        sb2.append(this.f22224d);
        sb2.append(", isFreeGift=");
        sb2.append(this.f22225e);
        sb2.append(", fromPageHash=");
        sb2.append(this.f22226f);
        sb2.append(", eventId=");
        return z0.b(sb2, this.f22227g, ')');
    }
}
