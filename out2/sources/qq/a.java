package qq;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.Objects;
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

    public a(@NotNull String str, @NotNull String str2) {
        i.f(str, "event");
        i.f(str2, AHEWrapperView.DATA);
        this.a = str;
        this.b = str2;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-774246906") ? (String) iSurgeon.surgeon$dispatch("-774246906", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "950173684") ? (String) iSurgeon.surgeon$dispatch("950173684", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1391421905")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1391421905", new Object[]{this, obj})).booleanValue();
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.a, aVar.a) && i.a(this.b, aVar.b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1250107272") ? ((Integer) iSurgeon.surgeon$dispatch("1250107272", new Object[]{this})).intValue() : Objects.hash(this.a, this.b);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1296082300")) {
            return (String) iSurgeon.surgeon$dispatch("1296082300", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("AdcEventData(event=");
        sb.append(this.a);
        sb.append(", data=");
        return z0.b(sb, this.b, ')');
    }
}
