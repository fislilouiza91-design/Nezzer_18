package w9;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f71943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f71944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f71945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f71946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f71947e;

    public c(@NotNull String str, @NotNull String time, @NotNull String str2, int i12, int i13) {
        i.f(time, "time");
        this.f71943a = str;
        this.f71944b = time;
        this.f71945c = str2;
        this.f71946d = i12;
        this.f71947e = i13;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1654262977") ? ((Integer) iSurgeon.surgeon$dispatch("-1654262977", new Object[]{this})).intValue() : this.f71946d;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1465442667") ? (String) iSurgeon.surgeon$dispatch("-1465442667", new Object[]{this}) : this.f71945c;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1140450300") ? (String) iSurgeon.surgeon$dispatch("1140450300", new Object[]{this}) : this.f71943a;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1923545359") ? (String) iSurgeon.surgeon$dispatch("-1923545359", new Object[]{this}) : this.f71944b;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-717842329") ? ((Integer) iSurgeon.surgeon$dispatch("-717842329", new Object[]{this})).intValue() : this.f71947e;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2014121753")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2014121753", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (this.f71943a.equals(cVar.f71943a) && i.a(this.f71944b, cVar.f71944b) && this.f71945c.equals(cVar.f71945c) && this.f71946d == cVar.f71946d && this.f71947e == cVar.f71947e) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1994675408") ? ((Integer) iSurgeon.surgeon$dispatch("1994675408", new Object[]{this})).intValue() : ((d1.a(d1.a(this.f71943a.hashCode() * 31, 31, this.f71944b), 31, this.f71945c) + this.f71946d) * 31) + this.f71947e;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-875058892")) {
            return (String) iSurgeon.surgeon$dispatch("-875058892", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SrpCardItem(productId=");
        sb2.append(this.f71943a);
        sb2.append(", time=");
        sb2.append(this.f71944b);
        sb2.append(", pageIndex=");
        sb2.append(this.f71945c);
        sb2.append(", isp4p=");
        sb2.append(this.f71946d);
        sb2.append(", isClick=");
        return android.taobao.windvane.webview.c.a(sb2, this.f71947e, ')');
    }
}
