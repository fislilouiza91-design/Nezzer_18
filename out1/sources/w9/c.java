package w9;

import androidx.credentials.d1;
import com.alibaba.analytics.core.model.Log;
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
    public final String f16758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f16759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f16760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16762e;

    public c(@NotNull String str, @NotNull String str2, @NotNull String str3, int i10, int i11) {
        i.f(str2, Log.FIELD_NAME_TIME);
        this.f16758a = str;
        this.f16759b = str2;
        this.f16760c = str3;
        this.f16761d = i10;
        this.f16762e = i11;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1654262977") ? ((Integer) iSurgeon.surgeon$dispatch("-1654262977", new Object[]{this})).intValue() : this.f16761d;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1465442667") ? (String) iSurgeon.surgeon$dispatch("-1465442667", new Object[]{this}) : this.f16760c;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1140450300") ? (String) iSurgeon.surgeon$dispatch("1140450300", new Object[]{this}) : this.f16758a;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1923545359") ? (String) iSurgeon.surgeon$dispatch("-1923545359", new Object[]{this}) : this.f16759b;
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-717842329") ? ((Integer) iSurgeon.surgeon$dispatch("-717842329", new Object[]{this})).intValue() : this.f16762e;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2014121753")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2014121753", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (this.f16758a.equals(cVar.f16758a) && i.a(this.f16759b, cVar.f16759b) && this.f16760c.equals(cVar.f16760c) && this.f16761d == cVar.f16761d && this.f16762e == cVar.f16762e) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1994675408") ? ((Integer) iSurgeon.surgeon$dispatch("1994675408", new Object[]{this})).intValue() : ((d1.a(d1.a(this.f16758a.hashCode() * 31, 31, this.f16759b), 31, this.f16760c) + this.f16761d) * 31) + this.f16762e;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-875058892")) {
            return (String) iSurgeon.surgeon$dispatch("-875058892", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SrpCardItem(productId=");
        sb2.append(this.f16758a);
        sb2.append(", time=");
        sb2.append(this.f16759b);
        sb2.append(", pageIndex=");
        sb2.append(this.f16760c);
        sb2.append(", isp4p=");
        sb2.append(this.f16761d);
        sb2.append(", isClick=");
        return android.taobao.windvane.webview.c.a(sb2, this.f16762e, ')');
    }
}
