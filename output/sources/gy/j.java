package gy;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f54116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f54117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f54118c;

    public j(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.f54116a = str;
        this.f54117b = str2;
        this.f54118c = str3;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1161758893") ? (String) iSurgeon.surgeon$dispatch("1161758893", new Object[]{this}) : this.f54116a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1573870675")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1573870675", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.i.a(this.f54116a, jVar.f54116a) && kotlin.jvm.internal.i.a(this.f54117b, jVar.f54117b) && kotlin.jvm.internal.i.a(this.f54118c, jVar.f54118c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-590638748")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-590638748", new Object[]{this})).intValue();
        }
        String str = this.f54116a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f54117b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f54118c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-433674464")) {
            return (String) iSurgeon.surgeon$dispatch("-433674464", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ShadingImage(url=");
        sb2.append(this.f54116a);
        sb2.append(", width=");
        sb2.append(this.f54117b);
        sb2.append(", height=");
        return z0.b(sb2, this.f54118c, ')');
    }
}
