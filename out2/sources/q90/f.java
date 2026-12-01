package q90;

import com.alibaba.arch.Status;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Status.values().length];
            iArr[Status.SUCCESS.ordinal()] = 1;
            iArr[Status.ERROR.ordinal()] = 2;
            iArr[Status.RUNNING.ordinal()] = 3;
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final l90.d a(@Nullable Status status) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298431067")) {
            return (l90.d) iSurgeon.surgeon$dispatch("-298431067", new Object[]{this, status});
        }
        int i = status == null ? -1 : a.a[status.ordinal()];
        if (i == -1) {
            return new l90.d(3);
        }
        if (i == 1) {
            Boolean bool = Boolean.FALSE;
            return new l90.d(bool, bool);
        }
        if (i == 2) {
            return new l90.d(Boolean.TRUE, Boolean.FALSE);
        }
        if (i == 3) {
            return new l90.d(1);
        }
        throw new NoWhenBranchMatchedException();
    }
}
