package wu;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final h a = new h();

    public static boolean a(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1771266315")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1771266315", new Object[]{a, view, 500L})).booleanValue();
        }
        kotlin.jvm.internal.i.f(view, "view");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object tag = view.getTag(-2116010206);
        Long l = tag instanceof Long ? (Long) tag : null;
        if (jCurrentTimeMillis - (l != null ? l.longValue() : 0L) < 500) {
            return false;
        }
        view.setTag(-2116010206, Long.valueOf(jCurrentTimeMillis));
        return true;
    }
}
