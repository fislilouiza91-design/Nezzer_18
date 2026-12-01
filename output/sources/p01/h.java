package p01;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.util.ExceptionType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ExceptionType f65365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f65366b;

    public h(@NotNull ExceptionType exceptionType, @NotNull String errorMsg) {
        kotlin.jvm.internal.i.f(exceptionType, "exceptionType");
        kotlin.jvm.internal.i.f(errorMsg, "errorMsg");
        this.f65365a = exceptionType;
        this.f65366b = errorMsg;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2094515596") ? (String) iSurgeon.surgeon$dispatch("2094515596", new Object[]{this}) : this.f65366b;
    }

    @NotNull
    public final ExceptionType b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1109335400") ? (ExceptionType) iSurgeon.surgeon$dispatch("-1109335400", new Object[]{this}) : this.f65365a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "960942632")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("960942632", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof h) {
                h hVar = (h) obj;
                if (!kotlin.jvm.internal.i.a(this.f65365a, hVar.f65365a) || !kotlin.jvm.internal.i.a(this.f65366b, hVar.f65366b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "466359775")) {
            return ((Integer) iSurgeon.surgeon$dispatch("466359775", new Object[]{this})).intValue();
        }
        ExceptionType exceptionType = this.f65365a;
        int iHashCode = (exceptionType != null ? exceptionType.hashCode() : 0) * 31;
        String str = this.f65366b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "836126725")) {
            return (String) iSurgeon.surgeon$dispatch("836126725", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ExceptionParsedInfo(exceptionType=");
        sb2.append(this.f65365a);
        sb2.append(", errorMsg=");
        return a0.b(sb2, this.f65366b, ")");
    }
}
