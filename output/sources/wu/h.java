package wu;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final h f72502a = new h();

    public static boolean a(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1771266315")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1771266315", new Object[]{f72502a, view, 500L})).booleanValue();
        }
        kotlin.jvm.internal.i.f(view, "view");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object tag = view.getTag(-2116010206);
        Long l12 = tag instanceof Long ? (Long) tag : null;
        if (jCurrentTimeMillis - (l12 != null ? l12.longValue() : 0L) < 500) {
            return false;
        }
        view.setTag(-2116010206, Long.valueOf(jCurrentTimeMillis));
        return true;
    }
}
