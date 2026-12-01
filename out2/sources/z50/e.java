package z50;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.types.bottombar.ButtonType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a(null, false, false, null, null, null, null, null, null, null, ButtonType.Hidden, null, null, null, false, null, 516089);

    @NotNull
    public static final a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-353019982") ? (a) iSurgeon.surgeon$dispatch("-353019982", new Object[0]) : a;
    }
}
