package vz;

import androidx.annotation.NonNull;
import androidx.credentials.d1;
import anet.channel.session.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final Object d;

    @NotNull
    public final Object e;

    @NotNull
    public final Object f;

    @NotNull
    public final Object g;

    @NotNull
    public final Object h;

    public a(@NonNull @NotNull String str, @NonNull @NotNull String str2, @NonNull @NotNull String str3, @NonNull @NotNull List<String> list, @NonNull @NotNull Map<String, String> map, @NonNull @NotNull Map<String, String> map2, @NonNull @NotNull Map<String, String> map3, @NonNull @NotNull Map<String, ? extends Map<String, String>> map4) {
        i.f(list, "sortedTerms");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = map;
        this.f = map2;
        this.g = map3;
        this.h = map4;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-391192749") ? (String) iSurgeon.surgeon$dispatch("-391192749", new Object[]{this}) : this.a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.String>] */
    @NotNull
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1773399188") ? (Map) iSurgeon.surgeon$dispatch("-1773399188", new Object[]{this}) : this.g;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1062924475") ? (String) iSurgeon.surgeon$dispatch("-1062924475", new Object[]{this}) : this.b;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.String>] */
    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2071979006") ? (Map) iSurgeon.surgeon$dispatch("-2071979006", new Object[]{this}) : this.f;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.String>>] */
    @NotNull
    public final Map<String, Map<String, String>> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1931726375") ? (Map) iSurgeon.surgeon$dispatch("1931726375", new Object[]{this}) : this.h;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1049634940")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1049634940", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.a.equals(aVar.a) && this.b.equals(aVar.b) && this.c.equals(aVar.c) && i.a(this.d, aVar.d) && this.e.equals(aVar.e) && this.f.equals(aVar.f) && this.g.equals(aVar.g) && this.h.equals(aVar.h)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.String>] */
    @NotNull
    public final Map<String, String> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1918341370") ? (Map) iSurgeon.surgeon$dispatch("1918341370", new Object[]{this}) : this.e;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<java.lang.String>] */
    @NotNull
    public final List<String> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-278661696") ? (List) iSurgeon.surgeon$dispatch("-278661696", new Object[]{this}) : this.d;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1642818509") ? ((Integer) iSurgeon.surgeon$dispatch("-1642818509", new Object[]{this})).intValue() : this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31)) * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-709379023")) {
            return (String) iSurgeon.surgeon$dispatch("-709379023", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("DeepInsightBarData(aiScene=");
        sb.append(this.a);
        sb.append(", iconUrl=");
        sb.append(this.b);
        sb.append(", horizontalWordsText=");
        sb.append(this.c);
        sb.append(", sortedTerms=");
        sb.append(this.d);
        sb.append(", researchTerms=");
        sb.append(this.e);
        sb.append(", querySearchMap=");
        sb.append(this.f);
        sb.append(", commonUtLogMap=");
        sb.append(this.g);
        sb.append(", queryUtLogMap=");
        return h.c(sb, this.h, ')');
    }
}
