package com.aliexpress.android.placeorder.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.framework.base.detect.WhiteScreenRecorder;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final WhiteScreenRecorder a;

    public f(@Nullable WhiteScreenRecorder whiteScreenRecorder) {
        this.a = whiteScreenRecorder;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1114710539")) {
            iSurgeon.surgeon$dispatch("1114710539", new Object[]{this});
            return;
        }
        WhiteScreenRecorder whiteScreenRecorder = this.a;
        if (whiteScreenRecorder != null) {
            whiteScreenRecorder.e();
        }
        if (whiteScreenRecorder != null) {
            whiteScreenRecorder.k("loadState", "renderFinished");
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-637225915")) {
            iSurgeon.surgeon$dispatch("-637225915", new Object[]{this});
            return;
        }
        WhiteScreenRecorder whiteScreenRecorder = this.a;
        if (whiteScreenRecorder != null) {
            whiteScreenRecorder.g(2, "the shipping of this order is unavailable");
        }
    }

    public final void c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "887246679")) {
            iSurgeon.surgeon$dispatch("887246679", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        WhiteScreenRecorder whiteScreenRecorder = this.a;
        if (whiteScreenRecorder != null) {
            whiteScreenRecorder.k("floorCount", String.valueOf(i));
        }
    }

    public final void d(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972197835")) {
            iSurgeon.surgeon$dispatch("-1972197835", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        String str = z ? "preload" : ManifestProperty.FetchType.DEFAULT;
        WhiteScreenRecorder whiteScreenRecorder = this.a;
        if (whiteScreenRecorder != null) {
            whiteScreenRecorder.k("renderType", str);
        }
    }

    public final void e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "41097497")) {
            iSurgeon.surgeon$dispatch("41097497", new Object[]{this, str});
            return;
        }
        WhiteScreenRecorder whiteScreenRecorder = this.a;
        if (whiteScreenRecorder != null) {
            whiteScreenRecorder.i(WhiteScreenRecorder.RequestStage.STAGE_FAILED);
        }
        if (whiteScreenRecorder != null) {
            whiteScreenRecorder.h(-200, str);
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-192547332")) {
            iSurgeon.surgeon$dispatch("-192547332", new Object[]{this});
            return;
        }
        WhiteScreenRecorder whiteScreenRecorder = this.a;
        if (whiteScreenRecorder != null) {
            whiteScreenRecorder.i(WhiteScreenRecorder.RequestStage.STAGE_START);
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "538109051")) {
            iSurgeon.surgeon$dispatch("538109051", new Object[]{this});
            return;
        }
        WhiteScreenRecorder whiteScreenRecorder = this.a;
        if (whiteScreenRecorder != null) {
            whiteScreenRecorder.i(WhiteScreenRecorder.RequestStage.STAGE_SUCCESS);
        }
    }

    public final void h(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1663904287")) {
            iSurgeon.surgeon$dispatch("1663904287", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        String str = z ? "stream" : CyPrCtPickerV2ResultParams.TYPE_NORMAL;
        WhiteScreenRecorder whiteScreenRecorder = this.a;
        if (whiteScreenRecorder != null) {
            whiteScreenRecorder.k("streamType", str);
        }
    }
}
