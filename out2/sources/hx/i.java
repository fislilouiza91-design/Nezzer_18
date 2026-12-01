package hx;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.types.CategoryLoadStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final CategoryLoadStatus a;
    public final boolean b;

    public i() {
        this(0);
    }

    public static i a(i iVar, CategoryLoadStatus categoryLoadStatus, int i) {
        boolean z = (i & 16) != 0 ? iVar.b : true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1118532992")) {
            return (i) iSurgeon.surgeon$dispatch("-1118532992", new Object[]{iVar, false, categoryLoadStatus, false, false, Boolean.valueOf(z)});
        }
        kotlin.jvm.internal.i.f(categoryLoadStatus, "loadStatus");
        return new i(categoryLoadStatus, z);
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
                if (this.a == iVar.a && this.b == iVar.b) {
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
        int iHashCode = this.a.hashCode() * 29791;
        boolean z = this.b;
        return iHashCode + (z ? 1 : z);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1241108059")) {
            return (String) iSurgeon.surgeon$dispatch("1241108059", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryPageState(isLoading=false, loadStatus=");
        sb.append(this.a);
        sb.append(", pageDataArrived=false, recommendArrived=false, isFirstLoadDone=");
        return androidx.recyclerview.widget.c.c(sb, this.b, ')');
    }

    public i(@NotNull CategoryLoadStatus categoryLoadStatus, boolean z) {
        kotlin.jvm.internal.i.f(categoryLoadStatus, "loadStatus");
        this.a = categoryLoadStatus;
        this.b = z;
    }

    public /* synthetic */ i(int i) {
        this(CategoryLoadStatus.LOADING, false);
    }
}
