package com.aliexpress.android.moduleaidetail.ui.overlay;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/overlay/c;", "Landroidx/lifecycle/v0;", "<init>", "()V", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class c extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<b60.c> a = new e0<>();

    @NotNull
    public final d0 b = u0.b(S0(), new b());

    @NotNull
    public final e0<com.alibaba.arch.lifecycle.b<l>> c = new e0<>();

    public static String N0(b60.c cVar) {
        String strE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1425297805")) {
            return (String) iSurgeon.surgeon$dispatch("-1425297805", new Object[]{cVar});
        }
        return (cVar == null || (strE = cVar.e()) == null) ? InitSecurityBridge.BLANK_STRING : strE;
    }

    public final void O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "865627195")) {
            iSurgeon.surgeon$dispatch("865627195", new Object[]{this});
        } else {
            this.c.m(new com.alibaba.arch.lifecycle.b(l.a));
        }
    }

    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<l>> P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1514467272") ? (LiveData) iSurgeon.surgeon$dispatch("-1514467272", new Object[]{this}) : this.c;
    }

    @NotNull
    public final LiveData<b60.c> S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1698193520") ? (LiveData) iSurgeon.surgeon$dispatch("-1698193520", new Object[]{this}) : this.a;
    }

    @NotNull
    public final LiveData<String> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-367247400") ? (LiveData) iSurgeon.surgeon$dispatch("-367247400", new Object[]{this}) : this.b;
    }

    public final void U0(@Nullable b60.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "430046349")) {
            iSurgeon.surgeon$dispatch("430046349", new Object[]{this, cVar});
        } else {
            this.a.m(cVar);
        }
    }
}
