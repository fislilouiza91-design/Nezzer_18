package com.aliexpress.adc.sre.white;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;
    public final int c;
    public final int d;

    public g(@NotNull String str, @NotNull String str2, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1829079040") ? (String) iSurgeon.surgeon$dispatch("-1829079040", new Object[]{this}) : this.b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "639102933") ? ((Integer) iSurgeon.surgeon$dispatch("639102933", new Object[]{this})).intValue() : this.d;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-691446679") ? ((Integer) iSurgeon.surgeon$dispatch("-691446679", new Object[]{this})).intValue() : this.c;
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
        return kotlin.jvm.internal.i.a(this.a, gVar.a) && kotlin.jvm.internal.i.a(this.b, gVar.b) && this.c == gVar.c && this.d == gVar.d;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-164584078") ? ((Integer) iSurgeon.surgeon$dispatch("-164584078", new Object[]{this})).intValue() : ((d1.a(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + this.d;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1225158866")) {
            return (String) iSurgeon.surgeon$dispatch("1225158866", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("NativeWhiteConfig(className=");
        sb.append(this.a);
        sb.append(", alias=");
        sb.append(this.b);
        sb.append(", topContentRatioThreshold=");
        sb.append(this.c);
        sb.append(", bottomContentRatioThreshold=");
        return android.taobao.windvane.webview.c.a(sb, this.d, ')');
    }
}
