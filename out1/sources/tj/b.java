package tj;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @NotNull
    public static final d a(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1945272061")) {
            return (d) iSurgeon.surgeon$dispatch("-1945272061", new Object[]{activity});
        }
        kotlin.jvm.internal.i.f(activity, "activity");
        return new d(activity);
    }
}
