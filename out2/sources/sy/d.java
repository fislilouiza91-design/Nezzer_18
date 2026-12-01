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

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @NotNull
    public final Map<String, String> e;

    public d() {
        this(null, 31);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-58853602") ? (String) iSurgeon.surgeon$dispatch("-58853602", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1705016854") ? (String) iSurgeon.surgeon$dispatch("-1705016854", new Object[]{this}) : this.d;
    }

    @NotNull
    public final Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1579219943") ? (Map) iSurgeon.surgeon$dispatch("1579219943", new Object[]{this}) : this.e;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1755526374") ? (String) iSurgeon.surgeon$dispatch("1755526374", new Object[]{this}) : this.c;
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
        return i.a(this.a, dVar.a) && i.a(this.b, dVar.b) && i.a(this.c, dVar.c) && i.a(this.d, dVar.d) && i.a(this.e, dVar.e);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1823755924") ? ((Integer) iSurgeon.surgeon$dispatch("1823755924", new Object[]{this})).intValue() : this.e.hashCode() + d1.a(d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1299582992")) {
            return (String) iSurgeon.surgeon$dispatch("-1299582992", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("JarvisRequest(api=");
        sb.append(this.a);
        sb.append(", alias=");
        sb.append(this.b);
        sb.append(", version=");
        sb.append(this.c);
        sb.append(", appId=");
        sb.append(this.d);
        sb.append(", params=");
        return m.b(sb, this.e, ')');
    }

    public d(LinkedHashMap linkedHashMap, int i) {
        Map<String, String> mapE = (i & 16) != 0 ? i0.e() : linkedHashMap;
        this.a = "aeGsearch";
        this.b = "mtop.relationrecommend.aliexpressrecommend.recommend";
        this.c = "1.0";
        this.d = "27294";
        this.e = mapE;
    }
}
