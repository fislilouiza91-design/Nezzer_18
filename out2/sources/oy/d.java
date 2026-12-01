package oy;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

    @NotNull
    public final Map<String, String> b;

    public d() {
        this(0);
    }

    public static d a(d dVar, Map map) {
        int i = dVar.a;
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1581174130") ? (d) iSurgeon.surgeon$dispatch("1581174130", new Object[]{dVar, Integer.valueOf(i), map}) : new d(i, map);
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "380018727") ? ((Integer) iSurgeon.surgeon$dispatch("380018727", new Object[]{this})).intValue() : this.a;
    }

    @NotNull
    public final Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1004709465") ? (Map) iSurgeon.surgeon$dispatch("1004709465", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549087682")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1549087682", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && kotlin.jvm.internal.i.a(this.b, dVar.b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1713568757") ? ((Integer) iSurgeon.surgeon$dispatch("1713568757", new Object[]{this})).intValue() : this.b.hashCode() + (this.a * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "334598319")) {
            return (String) iSurgeon.surgeon$dispatch("334598319", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CommonRecommendPageContext(cardCount=");
        sb.append(this.a);
        sb.append(", extInfo=");
        return m.b(sb, this.b, ')');
    }

    public d(int i, @NotNull Map<String, String> map) {
        kotlin.jvm.internal.i.f(map, "extInfo");
        this.a = i;
        this.b = map;
    }

    public /* synthetic */ d(int i) {
        this(0, i0.e());
    }
}
