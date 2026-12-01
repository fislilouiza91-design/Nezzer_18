package me1;

import androidx.credentials.d1;
import anet.channel.session.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.bean.CountryConfig;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final Object d;

    public f(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<CountryConfig> list) {
        i.f(list, "countryConfig");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
    }

    @Override // me1.e, oe1.b
    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2140493303")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2140493303", new Object[]{this})).intValue();
        }
        return 1;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1946711918") ? (String) iSurgeon.surgeon$dispatch("1946711918", new Object[]{this}) : this.c;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<com.aliexpress.w.library.page.common.bean.CountryConfig>] */
    @NotNull
    public final List<CountryConfig> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1199561430") ? (List) iSurgeon.surgeon$dispatch("-1199561430", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "319224643") ? (String) iSurgeon.surgeon$dispatch("319224643", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-674562624")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-674562624", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof f) {
                f fVar = (f) obj;
                if (i.a(this.a, fVar.a) && i.a(this.b, fVar.b) && i.a(this.c, fVar.c) && i.a(this.d, fVar.d)) {
                }
            }
            return false;
        }
        return true;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-790638941") ? (String) iSurgeon.surgeon$dispatch("-790638941", new Object[]{this}) : this.a;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1349881481") ? ((Integer) iSurgeon.surgeon$dispatch("-1349881481", new Object[]{this})).intValue() : this.d.hashCode() + d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1675071341")) {
            return (String) iSurgeon.surgeon$dispatch("1675071341", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("TopData(title=");
        sb.append(this.a);
        sb.append(", subTitle=");
        sb.append(this.b);
        sb.append(", countryCode=");
        sb.append(this.c);
        sb.append(", countryConfig=");
        return h.c(sb, this.d, ')');
    }
}
