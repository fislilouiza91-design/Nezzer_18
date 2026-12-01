package yd1;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IDMComponent a;

    @NotNull
    public final Map<String, String> b;

    public e(@NotNull IDMComponent iDMComponent, @NotNull Map<String, String> map) {
        i.f(iDMComponent, "component");
        this.a = iDMComponent;
        this.b = map;
    }

    @NotNull
    public final IDMComponent a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1069578038") ? (IDMComponent) iSurgeon.surgeon$dispatch("-1069578038", new Object[]{this}) : this.a;
    }

    @NotNull
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-829821706") ? (Map) iSurgeon.surgeon$dispatch("-829821706", new Object[]{this}) : this.b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2020724306")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2020724306", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return i.a(this.a, eVar.a) && i.a(this.b, eVar.b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "786383205") ? ((Integer) iSurgeon.surgeon$dispatch("786383205", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1401235137")) {
            return (String) iSurgeon.surgeon$dispatch("-1401235137", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("RemoveCardInfo(component=");
        sb.append(this.a);
        sb.append(", params=");
        return m.b(sb, this.b, ')');
    }
}
