package be0;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

    @NotNull
    public final String b;

    public a(int i, @NotNull String str) {
        i.f(str, "extraStreamId");
        this.a = i;
        this.b = str;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1214246070")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1214246070", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && i.a(this.b, aVar.b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1487401875") ? ((Integer) iSurgeon.surgeon$dispatch("-1487401875", new Object[]{this})).intValue() : this.b.hashCode() + (this.a * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "98598711")) {
            return (String) iSurgeon.surgeon$dispatch("98598711", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("DetailStreamIDItem(activityHashCode=");
        sb.append(this.a);
        sb.append(", extraStreamId=");
        return z0.b(sb, this.b, ')');
    }
}
