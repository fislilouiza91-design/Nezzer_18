package com.aliexpress.android.aehome.modules.gdpr.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import androidx.lifecycle.i;
import androidx.lifecycle.x;
import aw.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aehome/modules/gdpr/viewmodel/GdprViewModel;", "Landroidx/lifecycle/i;", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GdprViewModel implements i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0 a;

    public GdprViewModel(@NotNull a aVar) {
        this.a = aVar.a();
    }

    @NotNull
    public final LiveData<Boolean> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1458261231") ? (LiveData) iSurgeon.surgeon$dispatch("-1458261231", new Object[]{this}) : this.a;
    }

    public final void onCreate(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1966457516")) {
            iSurgeon.surgeon$dispatch("-1966457516", new Object[]{this, xVar});
        }
    }

    public final void onDestroy(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1815356818")) {
            iSurgeon.surgeon$dispatch("1815356818", new Object[]{this, xVar});
        }
    }

    public final void onPause(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1157478770")) {
            iSurgeon.surgeon$dispatch("-1157478770", new Object[]{this, xVar});
        }
    }

    public final void onResume(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1418491845")) {
            iSurgeon.surgeon$dispatch("1418491845", new Object[]{this, xVar});
        }
    }

    public final void onStart(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1790358522")) {
            iSurgeon.surgeon$dispatch("1790358522", new Object[]{this, xVar});
        }
    }

    public final void onStop(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-300271654")) {
            iSurgeon.surgeon$dispatch("-300271654", new Object[]{this, xVar});
        }
    }
}
