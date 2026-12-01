package sy;

import android.taobao.windvane.extra.uc.m;
import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f68625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f68626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f68627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f68628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f68629e;

    public d() {
        this(null, 31);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-58853602") ? (String) iSurgeon.surgeon$dispatch("-58853602", new Object[]{this}) : this.f68626b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1705016854") ? (String) iSurgeon.surgeon$dispatch("-1705016854", new Object[]{this}) : this.f68628d;
    }

    @NotNull
    public final Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1579219943") ? (Map) iSurgeon.surgeon$dispatch("1579219943", new Object[]{this}) : this.f68629e;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1755526374") ? (String) iSurgeon.surgeon$dispatch("1755526374", new Object[]{this}) : this.f68627c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-354877219")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-354877219", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return i.a(this.f68625a, dVar.f68625a) && i.a(this.f68626b, dVar.f68626b) && i.a(this.f68627c, dVar.f68627c) && i.a(this.f68628d, dVar.f68628d) && i.a(this.f68629e, dVar.f68629e);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1823755924") ? ((Integer) iSurgeon.surgeon$dispatch("1823755924", new Object[]{this})).intValue() : this.f68629e.hashCode() + d1.a(d1.a(d1.a(this.f68625a.hashCode() * 31, 31, this.f68626b), 31, this.f68627c), 31, this.f68628d);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1299582992")) {
            return (String) iSurgeon.surgeon$dispatch("-1299582992", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("JarvisRequest(api=");
        sb2.append(this.f68625a);
        sb2.append(", alias=");
        sb2.append(this.f68626b);
        sb2.append(", version=");
        sb2.append(this.f68627c);
        sb2.append(", appId=");
        sb2.append(this.f68628d);
        sb2.append(", params=");
        return m.b(sb2, this.f68629e, ')');
    }

    public d(LinkedHashMap linkedHashMap, int i12) {
        Map<String, String> mapE = (i12 & 16) != 0 ? i0.e() : linkedHashMap;
        this.f68625a = "aeGsearch";
        this.f68626b = "mtop.relationrecommend.aliexpressrecommend.recommend";
        this.f68627c = "1.0";
        this.f68628d = "27294";
        this.f68629e = mapE;
    }
}
