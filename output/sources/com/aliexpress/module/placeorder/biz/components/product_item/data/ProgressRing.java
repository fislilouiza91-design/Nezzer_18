package com.aliexpress.module.placeorder.biz.components.product_item.data;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ProgressRing implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String ringIcon;

    @Nullable
    public RingProgressStyle ringProgressStyle;
    public boolean showRingProgress;
    public float[] stageProgress;

    public float getStageProgress() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-845565696")) {
            return ((Float) iSurgeon.surgeon$dispatch("-845565696", new Object[]{this})).floatValue();
        }
        float[] fArr = this.stageProgress;
        float f12 = 0.0f;
        if (fArr != null) {
            for (float f13 : fArr) {
                f12 += f13;
            }
        }
        return f12;
    }
}
