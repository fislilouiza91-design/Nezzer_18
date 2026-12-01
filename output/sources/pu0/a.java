package pu0;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends ViewOutlineProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(@NotNull View view, @NotNull Outline outline) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "636282557")) {
            iSurgeon.surgeon$dispatch("636282557", new Object[]{this, view, outline});
            return;
        }
        i.f(view, "view");
        i.f(outline, "outline");
        int iMin = Math.min(view.getWidth(), view.getHeight());
        outline.setOval(0, 0, iMin, iMin);
    }
}
