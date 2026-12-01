package com.aliexpress.common.env;

import androidx.annotation.NonNull;
import androidx.p004lifecycle.i;
import androidx.p004lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class RuntimeManager$1 implements i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // androidx.p004lifecycle.i
    public final /* synthetic */ void onCreate(x xVar) {
    }

    @Override // androidx.p004lifecycle.i
    public final /* synthetic */ void onDestroy(x xVar) {
    }

    @Override // androidx.p004lifecycle.i
    public final /* synthetic */ void onPause(x xVar) {
    }

    @Override // androidx.p004lifecycle.i
    public final /* synthetic */ void onResume(x xVar) {
    }

    @Override // androidx.p004lifecycle.i
    public final void onStart(@NonNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659781773")) {
            iSurgeon.surgeon$dispatch("-659781773", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p004lifecycle.i
    public final void onStop(@NonNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1764781759")) {
            iSurgeon.surgeon$dispatch("-1764781759", new Object[]{this, xVar});
        }
    }
}
