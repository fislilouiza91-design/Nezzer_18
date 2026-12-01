package oy;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final Map<String, String> b;

    @NotNull
    public final String c;

    /* JADX WARN: Multi-variable type inference failed */
    public j() {
        this((String) null, 7, (Map) (0 == true ? 1 : 0));
    }

    public static j a(j jVar, String str) {
        String str2 = jVar.a;
        Map<String, String> map = jVar.b;
        jVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "666845927")) {
            return (j) iSurgeon.surgeon$dispatch("666845927", new Object[]{jVar, str2, map, str});
        }
        kotlin.jvm.internal.i.f(str2, "spmUrl");
        kotlin.jvm.internal.i.f(map, "extraConfig");
        return new j(str2, map, str);
    }

    @NotNull
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1827985288") ? (Map) iSurgeon.surgeon$dispatch("1827985288", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2086051455") ? (String) iSurgeon.surgeon$dispatch("-2086051455", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "117453242") ? (String) iSurgeon.surgeon$dispatch("117453242", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1907594224")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1907594224", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.i.a(this.a, jVar.a) && kotlin.jvm.internal.i.a(this.b, jVar.b) && kotlin.jvm.internal.i.a(this.c, jVar.c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1993506759") ? ((Integer) iSurgeon.surgeon$dispatch("1993506759", new Object[]{this})).intValue() : this.c.hashCode() + com.alibaba.aliexpresshd.home.ui.j.b(this.a.hashCode() * 31, 31, this.b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2105797405")) {
            return (String) iSurgeon.surgeon$dispatch("2105797405", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CommonRecommendRequestSignals(spmUrl=");
        sb.append(this.a);
        sb.append(", extraConfig=");
        sb.append(this.b);
        sb.append(", jarvisExpInfo=");
        return z0.b(sb, this.c, ')');
    }

    public /* synthetic */ j(String str, int i, Map map) {
        this((i & 1) != 0 ? InitSecurityBridge.BLANK_STRING : str, (Map<String, String>) ((i & 2) != 0 ? i0.e() : map), InitSecurityBridge.BLANK_STRING);
    }

    public j(@NotNull String str, @NotNull Map<String, String> map, @NotNull String str2) {
        kotlin.jvm.internal.i.f(str, "spmUrl");
        kotlin.jvm.internal.i.f(map, "extraConfig");
        this.a = str;
        this.b = map;
        this.c = str2;
    }
}
