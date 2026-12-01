package hx;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.types.CategoryLoadStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CategoryLoadStatus f55415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f55416b;

    public i() {
        this(0);
    }

    public static i a(i iVar, CategoryLoadStatus loadStatus, int i12) {
        boolean z12 = (i12 & 16) != 0 ? iVar.f55416b : true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1118532992")) {
            return (i) iSurgeon.surgeon$dispatch("-1118532992", new Object[]{iVar, false, loadStatus, false, false, Boolean.valueOf(z12)});
        }
        kotlin.jvm.internal.i.f(loadStatus, "loadStatus");
        return new i(loadStatus, z12);
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "974006546")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("974006546", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof i) {
                i iVar = (i) obj;
                iVar.getClass();
                if (this.f55415a == iVar.f55415a && this.f55416b == iVar.f55416b) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-144539447")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-144539447", new Object[]{this})).intValue();
        }
        int iHashCode = this.f55415a.hashCode() * 29791;
        boolean z12 = this.f55416b;
        return iHashCode + (z12 ? 1 : z12);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1241108059")) {
            return (String) iSurgeon.surgeon$dispatch("1241108059", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CategoryPageState(isLoading=false, loadStatus=");
        sb2.append(this.f55415a);
        sb2.append(", pageDataArrived=false, recommendArrived=false, isFirstLoadDone=");
        return androidx.recyclerview.widget.c.c(sb2, this.f55416b, ')');
    }

    public i(@NotNull CategoryLoadStatus loadStatus, boolean z12) {
        kotlin.jvm.internal.i.f(loadStatus, "loadStatus");
        this.f55415a = loadStatus;
        this.f55416b = z12;
    }

    public /* synthetic */ i(int i12) {
        this(CategoryLoadStatus.LOADING, false);
    }
}
