package tv;

import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    @NotNull
    public static final Rect b;

    static {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        b = new Rect(0, (int) (displayMetrics.density * 64), displayMetrics.widthPixels, displayMetrics.heightPixels);
        DisplayMetrics displayMetrics2 = Resources.getSystem().getDisplayMetrics();
        new Rect(0, 0, displayMetrics2.widthPixels, displayMetrics2.heightPixels);
    }

    @NotNull
    public final Rect a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-618417372") ? (Rect) iSurgeon.surgeon$dispatch("-618417372", new Object[]{this}) : b;
    }

    public final boolean b(@Nullable View view, @Nullable Rect rect) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1157642182")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1157642182", new Object[]{this, view, rect, InitSecurityBridge.BLANK_STRING})).booleanValue();
        }
        if (rect == null || rect.isEmpty() || view == null || !view.isShown()) {
            return false;
        }
        Rect rect2 = new Rect();
        view.getGlobalVisibleRect(rect2);
        rect2.bottom -= g.a();
        return rect2.intersect(rect);
    }
}
