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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f66335a = new f();

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66336a;

        static {
            int[] iArr = new int[Status.values().length];
            iArr[Status.SUCCESS.ordinal()] = 1;
            iArr[Status.ERROR.ordinal()] = 2;
            iArr[Status.RUNNING.ordinal()] = 3;
            f66336a = iArr;
        }
    }

    @NotNull
    public final l90.d a(@Nullable Status status) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298431067")) {
            return (l90.d) iSurgeon.surgeon$dispatch("-298431067", new Object[]{this, status});
        }
        int i12 = status == null ? -1 : a.f66336a[status.ordinal()];
        if (i12 == -1) {
            return new l90.d(3);
        }
        if (i12 == 1) {
            Boolean bool = Boolean.FALSE;
            return new l90.d(bool, bool);
        }
        if (i12 == 2) {
            return new l90.d(Boolean.TRUE, Boolean.FALSE);
        }
        if (i12 == 3) {
            return new l90.d(1);
        }
        throw new NoWhenBranchMatchedException();
    }
}
