package wp0;

import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f72294a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Rect f72295b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Rect a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1000891407") ? (Rect) iSurgeon.surgeon$dispatch("-1000891407", new Object[]{this}) : b.f72295b;
        }

        public final boolean b(@Nullable View view, @Nullable Rect rect) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1981591155")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1981591155", new Object[]{this, view, rect, ""})).booleanValue();
            }
            if (rect == null || rect.isEmpty() || view == null || !view.isShown()) {
                return false;
            }
            Rect rect2 = new Rect();
            view.getGlobalVisibleRect(rect2);
            rect2.bottom -= c.b();
            return rect2.intersect(rect);
        }
    }

    static {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        f72295b = new Rect(0, (int) (displayMetrics.density * 64), displayMetrics.widthPixels, displayMetrics.heightPixels);
        DisplayMetrics displayMetrics2 = Resources.getSystem().getDisplayMetrics();
        new Rect(0, 0, displayMetrics2.widthPixels, displayMetrics2.heightPixels);
        DisplayMetrics displayMetrics3 = Resources.getSystem().getDisplayMetrics();
        new Rect(0, 0, displayMetrics3.widthPixels, displayMetrics3.heightPixels - c.a());
    }
}
