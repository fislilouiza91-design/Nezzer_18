package t10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.waterfall.LoadMoreAction;
import com.aliexpress.android.aesearch.srp.module.waterfall.types.LoadMoreState;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: t10.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0203a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoadMoreAction.values().length];
            iArr[LoadMoreAction.HAS_MORE.ordinal()] = 1;
            iArr[LoadMoreAction.NO_MORE.ordinal()] = 2;
            iArr[LoadMoreAction.ERROR.ordinal()] = 3;
            iArr[LoadMoreAction.DISABLED.ordinal()] = 4;
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final LoadMoreState a(@NotNull LoadMoreAction loadMoreAction) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1087988039")) {
            return (LoadMoreState) iSurgeon.surgeon$dispatch("-1087988039", new Object[]{this, loadMoreAction});
        }
        i.f(loadMoreAction, "action");
        int i = C0203a.a[loadMoreAction.ordinal()];
        if (i == 1) {
            return LoadMoreState.IDLE;
        }
        if (i == 2) {
            return LoadMoreState.NO_MORE;
        }
        if (i == 3) {
            return LoadMoreState.ERROR;
        }
        if (i == 4) {
            return LoadMoreState.DISABLED;
        }
        throw new NoWhenBranchMatchedException();
    }
}
