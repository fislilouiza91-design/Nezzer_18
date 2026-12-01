package com.ahe.android.preview.devtools;

import androidx.annotation.NonNull;
import androidx.p004lifecycle.i;
import androidx.p004lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEDefaultLifecycleObserver implements i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // androidx.p004lifecycle.i
    public final void onCreate(@NonNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1504828677")) {
            iSurgeon.surgeon$dispatch("-1504828677", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p004lifecycle.i
    public void onDestroy(@NonNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1054018357")) {
            iSurgeon.surgeon$dispatch("-1054018357", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p004lifecycle.i
    public void onPause(@NonNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1004040185")) {
            iSurgeon.surgeon$dispatch("-1004040185", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p004lifecycle.i
    public void onResume(@NonNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1880120684")) {
            iSurgeon.surgeon$dispatch("1880120684", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p004lifecycle.i
    public final void onStart(@NonNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943797107")) {
            iSurgeon.surgeon$dispatch("1943797107", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p004lifecycle.i
    public final void onStop(@NonNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1126606015")) {
            iSurgeon.surgeon$dispatch("-1126606015", new Object[]{this, xVar});
        }
    }
}
