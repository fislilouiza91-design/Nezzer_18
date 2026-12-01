package com.aliexpress.android.aeflash.monitor.ui;

import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.VideoView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.aeflash.monitor.ui.g
    public final void p(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017589245")) {
            iSurgeon.surgeon$dispatch("-1017589245", new Object[]{this, view});
        } else {
            i.f(view, "view");
            super.p(view);
        }
    }

    @Override // com.aliexpress.android.aeflash.monitor.ui.g
    public final boolean q(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2131770287")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2131770287", new Object[]{this, view})).booleanValue();
        }
        i.f(view, "view");
        String simpleName = view.getClass().getSimpleName();
        return (view instanceof VideoView) || (view instanceof SurfaceView) || (view instanceof TextureView) || simpleName.equals("VideoView") || simpleName.equals("TMCameraPreviewView") || simpleName.equals("MediaTextureView");
    }

    @Override // com.aliexpress.android.aeflash.monitor.ui.g
    @NotNull
    public final f r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-804451355") ? (f) iSurgeon.surgeon$dispatch("-804451355", new Object[]{this}) : this;
    }
}
