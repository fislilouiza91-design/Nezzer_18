package gx;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f54081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f54082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f54083c;

    public j(int i12, @Nullable String str, @Nullable String str2) {
        this.f54081a = i12;
        this.f54082b = str;
        this.f54083c = str2;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1137902315") ? (String) iSurgeon.surgeon$dispatch("-1137902315", new Object[]{this}) : this.f54082b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-152060323")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-152060323", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f54081a == jVar.f54081a && kotlin.jvm.internal.i.a(this.f54082b, jVar.f54082b) && kotlin.jvm.internal.i.a(this.f54083c, jVar.f54083c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559628820")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1559628820", new Object[]{this})).intValue();
        }
        int i12 = this.f54081a * 31;
        String str = this.f54082b;
        int iHashCode = (i12 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f54083c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "692773488")) {
            return (String) iSurgeon.surgeon$dispatch("692773488", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("NetworkErrorInfo(code=");
        sb2.append(this.f54081a);
        sb2.append(", message=");
        sb2.append(this.f54082b);
        sb2.append(", exceptionName=");
        return z0.b(sb2, this.f54083c, ')');
    }
}
