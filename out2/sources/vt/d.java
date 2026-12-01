package vt;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.sticky.StickyStaggeredLayoutManager;
import java.lang.reflect.Field;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final Field a;

    @Nullable
    public final Field b;

    public d() {
        Object obj;
        try {
            Field declaredField = StaggeredGridLayoutManager.class.getDeclaredField("mPendingScrollPosition");
            this.a = declaredField;
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            Field declaredField2 = StaggeredGridLayoutManager.class.getDeclaredField("mPendingScrollPositionOffset");
            this.b = declaredField2;
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    public final void a(@NotNull StickyStaggeredLayoutManager stickyStaggeredLayoutManager, int i, int i2) {
        Object obj;
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1894506219")) {
            iSurgeon.surgeon$dispatch("-1894506219", new Object[]{this, stickyStaggeredLayoutManager, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        try {
            Field field = this.a;
            if (field != null) {
                field.set(stickyStaggeredLayoutManager, Integer.valueOf(i));
            }
            Field field2 = this.b;
            if (field2 == null) {
                lVar = null;
            } else {
                field2.set(stickyStaggeredLayoutManager, Integer.valueOf(i2));
                lVar = l.a;
            }
            obj = Result.constructor-impl(lVar);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }
}
