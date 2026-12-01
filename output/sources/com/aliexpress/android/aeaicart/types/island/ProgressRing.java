package com.aliexpress.android.aeaicart.types.island;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ProgressRing implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public float[] lastStageProgress;

    @Nullable
    public String ringIcon;

    @Nullable
    public RingProgressStyle ringProgressStyle;
    public boolean showRingProgress;
    public float[] stageProgress;

    public float getLastStageProgress() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "654330696")) {
            return ((Float) iSurgeon.surgeon$dispatch("654330696", new Object[]{this})).floatValue();
        }
        float[] fArr = this.lastStageProgress;
        float f12 = 0.0f;
        if (fArr != null) {
            for (float f13 : fArr) {
                f12 += f13;
            }
        }
        return f12;
    }

    public float getStageProgress() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156533394")) {
            return ((Float) iSurgeon.surgeon$dispatch("1156533394", new Object[]{this})).floatValue();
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
