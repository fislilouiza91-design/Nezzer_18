package com.aliexpress.adc.sre.white;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f15783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f15784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15786d;

    public g(@NotNull String str, @NotNull String str2, int i12, int i13) {
        this.f15783a = str;
        this.f15784b = str2;
        this.f15785c = i12;
        this.f15786d = i13;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1829079040") ? (String) iSurgeon.surgeon$dispatch("-1829079040", new Object[]{this}) : this.f15784b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "639102933") ? ((Integer) iSurgeon.surgeon$dispatch("639102933", new Object[]{this})).intValue() : this.f15786d;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-691446679") ? ((Integer) iSurgeon.surgeon$dispatch("-691446679", new Object[]{this})).intValue() : this.f15785c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "3660731")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("3660731", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.i.a(this.f15783a, gVar.f15783a) && kotlin.jvm.internal.i.a(this.f15784b, gVar.f15784b) && this.f15785c == gVar.f15785c && this.f15786d == gVar.f15786d;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-164584078") ? ((Integer) iSurgeon.surgeon$dispatch("-164584078", new Object[]{this})).intValue() : ((d1.a(this.f15783a.hashCode() * 31, 31, this.f15784b) + this.f15785c) * 31) + this.f15786d;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1225158866")) {
            return (String) iSurgeon.surgeon$dispatch("1225158866", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("NativeWhiteConfig(className=");
        sb2.append(this.f15783a);
        sb2.append(", alias=");
        sb2.append(this.f15784b);
        sb2.append(", topContentRatioThreshold=");
        sb2.append(this.f15785c);
        sb2.append(", bottomContentRatioThreshold=");
        return android.taobao.windvane.webview.c.a(sb2, this.f15786d, ')');
    }
}
