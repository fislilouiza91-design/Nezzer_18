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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f5857b;

    public a(int i12, @NotNull String extraStreamId) {
        i.f(extraStreamId, "extraStreamId");
        this.f5856a = i12;
        this.f5857b = extraStreamId;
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
        return this.f5856a == aVar.f5856a && i.a(this.f5857b, aVar.f5857b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1487401875") ? ((Integer) iSurgeon.surgeon$dispatch("-1487401875", new Object[]{this})).intValue() : this.f5857b.hashCode() + (this.f5856a * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "98598711")) {
            return (String) iSurgeon.surgeon$dispatch("98598711", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("DetailStreamIDItem(activityHashCode=");
        sb2.append(this.f5856a);
        sb2.append(", extraStreamId=");
        return z0.b(sb2, this.f5857b, ')');
    }
}
