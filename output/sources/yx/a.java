package yx;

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
    @NotNull
    public final String f74960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f74961b;

    public a(@NotNull String str, @Nullable String str2) {
        this.f74960a = str;
        this.f74961b = str2;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1782718651") ? (String) iSurgeon.surgeon$dispatch("1782718651", new Object[]{this}) : this.f74961b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1185640720") ? (String) iSurgeon.surgeon$dispatch("-1185640720", new Object[]{this}) : this.f74960a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1631036507")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1631036507", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f74960a, aVar.f74960a) && i.a(this.f74961b, aVar.f74961b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "285358428")) {
            return ((Integer) iSurgeon.surgeon$dispatch("285358428", new Object[]{this})).intValue();
        }
        int iHashCode = this.f74960a.hashCode() * 31;
        String str = this.f74961b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2089152040")) {
            return (String) iSurgeon.surgeon$dispatch("2089152040", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PreloadItem(productId=");
        sb2.append(this.f74960a);
        sb2.append(", pdpNpi=");
        return z0.b(sb2, this.f74961b, ')');
    }
}
