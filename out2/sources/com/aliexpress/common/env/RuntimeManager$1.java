package com.aliexpress.common.env;

import androidx.annotation.NonNull;
import androidx.lifecycle.i;
import androidx.lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class RuntimeManager$1 implements i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final /* synthetic */ void onCreate(x xVar) {
    }

    public final /* synthetic */ void onDestroy(x xVar) {
    }

    public final /* synthetic */ void onPause(x xVar) {
    }

    public final /* synthetic */ void onResume(x xVar) {
    }

    public final void onStart(@NonNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659781773")) {
            iSurgeon.surgeon$dispatch("-659781773", new Object[]{this, xVar});
        }
    }

    public final void onStop(@NonNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1764781759")) {
            iSurgeon.surgeon$dispatch("-1764781759", new Object[]{this, xVar});
        }
    }
}
