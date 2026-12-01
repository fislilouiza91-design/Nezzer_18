package g01;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.form.component.utils.CompErrorType;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CompErrorType f53282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ArrayList f53283b;

    public f(@NotNull CompErrorType errorType, @NotNull ArrayList arrayList) {
        kotlin.jvm.internal.i.f(errorType, "errorType");
        this.f53282a = errorType;
        this.f53283b = arrayList;
    }

    @NotNull
    public final List<b> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1900556439") ? (List) iSurgeon.surgeon$dispatch("1900556439", new Object[]{this}) : this.f53283b;
    }

    @NotNull
    public final CompErrorType b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1387531274") ? (CompErrorType) iSurgeon.surgeon$dispatch("-1387531274", new Object[]{this}) : this.f53282a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-783888089")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-783888089", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof f) {
                f fVar = (f) obj;
                if (!kotlin.jvm.internal.i.a(this.f53282a, fVar.f53282a) || !this.f53283b.equals(fVar.f53283b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-976227618")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-976227618", new Object[]{this})).intValue();
        }
        CompErrorType compErrorType = this.f53282a;
        return this.f53283b.hashCode() + ((compErrorType != null ? compErrorType.hashCode() : 0) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1714018074")) {
            return (String) iSurgeon.surgeon$dispatch("-1714018074", new Object[]{this});
        }
        return "FormResult(errorType=" + this.f53282a + ", compFillInfoList=" + this.f53283b + ")";
    }
}
