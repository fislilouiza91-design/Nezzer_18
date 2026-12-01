package wp0;

import android.graphics.Rect;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f72296a = c1.c.a(40.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f72297b = c1.c.a(54.0f);

    public static final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1059173630") ? ((Integer) iSurgeon.surgeon$dispatch("-1059173630", new Object[0])).intValue() : f72297b;
    }

    public static final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-590454315") ? ((Integer) iSurgeon.surgeon$dispatch("-590454315", new Object[0])).intValue() : f72296a;
    }

    public static final boolean c(@Nullable View view, @Nullable Rect rect, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-472221268")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-472221268", new Object[]{view, rect, str})).booleanValue();
        }
        if (rect == null || rect.isEmpty() || view == null || !view.isShown()) {
            return false;
        }
        Rect rect2 = new Rect();
        view.getGlobalVisibleRect(rect2);
        rect2.bottom -= b();
        return rect2.intersect(rect);
    }
}
