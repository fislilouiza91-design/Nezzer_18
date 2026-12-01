package com.aliexpress.android.aeflash.monitor.ui;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class g extends f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void p(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1740504917")) {
            iSurgeon.surgeon$dispatch("-1740504917", new Object[]{this, view});
        } else {
            i.f(view, "view");
            n(f() + 1);
        }
    }

    public boolean q(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1196220935")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1196220935", new Object[]{this, view})).booleanValue();
        }
        i.f(view, "view");
        return view.getVisibility() == 0;
    }

    @NotNull
    public abstract f r();
}
