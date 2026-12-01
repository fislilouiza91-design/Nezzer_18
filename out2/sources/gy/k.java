package gy;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final Map<String, String> a;

    @Nullable
    public final Map<String, String> b;

    @Nullable
    public final Map<String, Object> c;

    public k(@Nullable Map<String, String> map, @Nullable Map<String, String> map2, @Nullable Map<String, ? extends Object> map3) {
        this.a = map;
        this.b = map2;
        this.c = map3;
    }

    @Nullable
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-892492571") ? (Map) iSurgeon.surgeon$dispatch("-892492571", new Object[]{this}) : this.b;
    }

    @Nullable
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-592662688") ? (Map) iSurgeon.surgeon$dispatch("-592662688", new Object[]{this}) : this.a;
    }

    @Nullable
    public final Map<String, Object> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1036980368") ? (Map) iSurgeon.surgeon$dispatch("-1036980368", new Object[]{this}) : this.c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1679924227")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1679924227", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.i.a(this.a, kVar.a) && kotlin.jvm.internal.i.a(this.b, kVar.b) && kotlin.jvm.internal.i.a(this.c, kVar.c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2062808506")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2062808506", new Object[]{this})).intValue();
        }
        Map<String, String> map = this.a;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, String> map2 = this.b;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.c;
        return iHashCode2 + (map3 != null ? map3.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1649719690")) {
            return (String) iSurgeon.surgeon$dispatch("1649719690", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("ShadingTrace(exposure=");
        sb.append(this.a);
        sb.append(", click=");
        sb.append(this.b);
        sb.append(", utLogMap=");
        return m.b(sb, this.c, ')');
    }
}
