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
    public /* synthetic */ class C0941a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f68716a;

        static {
            int[] iArr = new int[LoadMoreAction.values().length];
            iArr[LoadMoreAction.HAS_MORE.ordinal()] = 1;
            iArr[LoadMoreAction.NO_MORE.ordinal()] = 2;
            iArr[LoadMoreAction.ERROR.ordinal()] = 3;
            iArr[LoadMoreAction.DISABLED.ordinal()] = 4;
            f68716a = iArr;
        }
    }

    @NotNull
    public final LoadMoreState a(@NotNull LoadMoreAction action) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1087988039")) {
            return (LoadMoreState) iSurgeon.surgeon$dispatch("-1087988039", new Object[]{this, action});
        }
        i.f(action, "action");
        int i12 = C0941a.f68716a[action.ordinal()];
        if (i12 == 1) {
            return LoadMoreState.IDLE;
        }
        if (i12 == 2) {
            return LoadMoreState.NO_MORE;
        }
        if (i12 == 3) {
            return LoadMoreState.ERROR;
        }
        if (i12 == 4) {
            return LoadMoreState.DISABLED;
        }
        throw new NoWhenBranchMatchedException();
    }
}
