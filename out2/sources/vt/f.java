package vt;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewTreeObserver;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.sticky.StickyHeaderHandler;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements ViewTreeObserver.OnGlobalLayoutListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public Map<Integer, ? extends View> a;
    public final /* synthetic */ StickyHeaderHandler b;

    public f(StickyHeaderHandler stickyHeaderHandler) {
        this.b = stickyHeaderHandler;
    }

    public final void a(@Nullable Map<Integer, ? extends View> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-221979712")) {
            iSurgeon.surgeon$dispatch("-221979712", new Object[]{this, map});
        } else {
            this.a = map;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    @SuppressLint({"ObsoleteSdkInt"})
    public final void onGlobalLayout() {
        StickyHeaderHandler stickyHeaderHandler;
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "566979683")) {
            iSurgeon.surgeon$dispatch("566979683", new Object[]{this});
            return;
        }
        if (this.a == null || (view = (stickyHeaderHandler = this.b).g) == null) {
            return;
        }
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (stickyHeaderHandler.g == null) {
            return;
        }
        stickyHeaderHandler.p().requestLayout();
        Map<Integer, ? extends View> map = this.a;
        i.c(map);
        stickyHeaderHandler.h(map);
    }
}
