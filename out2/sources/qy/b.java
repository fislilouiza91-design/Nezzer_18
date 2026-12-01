package qy;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.fallback.FallbackPagerFloorHolder;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements View.OnAttachStateChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ FallbackPagerFloorHolder a;

    public b(FallbackPagerFloorHolder fallbackPagerFloorHolder) {
        this.a = fallbackPagerFloorHolder;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1413561469")) {
            iSurgeon.surgeon$dispatch("-1413561469", new Object[]{this, view});
            return;
        }
        i.f(view, "v");
        view.removeOnAttachStateChangeListener(this);
        int i = FallbackPagerFloorHolder.g;
        this.a.S();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1099402432")) {
            iSurgeon.surgeon$dispatch("-1099402432", new Object[]{this, view});
        } else {
            i.f(view, "v");
        }
    }
}
