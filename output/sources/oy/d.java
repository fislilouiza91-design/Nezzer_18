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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f65251b;

    public d() {
        this(0);
    }

    public static d a(d dVar, Map map) {
        int i12 = dVar.f65250a;
        dVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1581174130") ? (d) iSurgeon.surgeon$dispatch("1581174130", new Object[]{dVar, Integer.valueOf(i12), map}) : new d(i12, map);
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "380018727") ? ((Integer) iSurgeon.surgeon$dispatch("380018727", new Object[]{this})).intValue() : this.f65250a;
    }

    @NotNull
    public final Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1004709465") ? (Map) iSurgeon.surgeon$dispatch("1004709465", new Object[]{this}) : this.f65251b;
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
        return this.f65250a == dVar.f65250a && kotlin.jvm.internal.i.a(this.f65251b, dVar.f65251b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1713568757") ? ((Integer) iSurgeon.surgeon$dispatch("1713568757", new Object[]{this})).intValue() : this.f65251b.hashCode() + (this.f65250a * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "334598319")) {
            return (String) iSurgeon.surgeon$dispatch("334598319", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CommonRecommendPageContext(cardCount=");
        sb2.append(this.f65250a);
        sb2.append(", extInfo=");
        return m.b(sb2, this.f65251b, ')');
    }

    public d(int i12, @NotNull Map<String, String> extInfo) {
        kotlin.jvm.internal.i.f(extInfo, "extInfo");
        this.f65250a = i12;
        this.f65251b = extInfo;
    }

    public /* synthetic */ d(int i12) {
        this(0, i0.e());
    }
}
