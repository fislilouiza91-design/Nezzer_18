package s10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.waterfall.types.LoadMoreState;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LoadMoreState a;

    public a() {
        this(0);
    }

    @NotNull
    public final a a(@NotNull LoadMoreState loadMoreState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1500578235")) {
            return (a) iSurgeon.surgeon$dispatch("1500578235", new Object[]{this, loadMoreState});
        }
        i.f(loadMoreState, "loadMoreState");
        return new a(loadMoreState);
    }

    @NotNull
    public final LoadMoreState b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-228093735") ? (LoadMoreState) iSurgeon.surgeon$dispatch("-228093735", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1903079323")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1903079323", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.a == ((a) obj).a;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1135920814") ? ((Integer) iSurgeon.surgeon$dispatch("-1135920814", new Object[]{this})).intValue() : this.a.hashCode();
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-22406926")) {
            return (String) iSurgeon.surgeon$dispatch("-22406926", new Object[]{this});
        }
        return "ItemListUiState(loadMoreState=" + this.a + ')';
    }

    public a(@NotNull LoadMoreState loadMoreState) {
        i.f(loadMoreState, "loadMoreState");
        this.a = loadMoreState;
    }

    public /* synthetic */ a(int i) {
        this(LoadMoreState.IDLE);
    }
}
