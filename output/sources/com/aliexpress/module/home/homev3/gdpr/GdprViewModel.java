package com.aliexpress.module.home.homev3.gdpr;

import androidx.p004lifecycle.i;
import androidx.p004lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/module/home/homev3/gdpr/GdprViewModel;", "Landroidx/lifecycle/i;", "biz-home_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GdprViewModel implements i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // androidx.p004lifecycle.i
    public final void onCreate(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1331445744")) {
            iSurgeon.surgeon$dispatch("-1331445744", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p004lifecycle.i
    public final void onDestroy(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "25885270")) {
            iSurgeon.surgeon$dispatch("25885270", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p004lifecycle.i
    public final void onPause(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "248478802")) {
            iSurgeon.surgeon$dispatch("248478802", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p004lifecycle.i
    public final void onResume(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2053503617")) {
            iSurgeon.surgeon$dispatch("2053503617", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p004lifecycle.i
    public final void onStart(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1098651202")) {
            iSurgeon.surgeon$dispatch("-1098651202", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p004lifecycle.i
    public final void onStop(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1823291798")) {
            iSurgeon.surgeon$dispatch("1823291798", new Object[]{this, xVar});
        }
    }
}
