package com.aliexpress.android.globalhouyiadapter.service.pojo;

import androidx.lifecycle.e0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR*\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/pojo/GlobalHouyiMainPageViewModel;", "Landroidx/lifecycle/v0;", "<init>", "()V", "Landroidx/lifecycle/e0;", InitSecurityBridge.BLANK_STRING, "tabName", "Landroidx/lifecycle/e0;", "getTabName", "()Landroidx/lifecycle/e0;", "setTabName", "(Landroidx/lifecycle/e0;)V", InitSecurityBridge.BLANK_STRING, "screenAnimated", "getScreenAnimated", "setScreenAnimated", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GlobalHouyiMainPageViewModel extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private e0<String> tabName = new e0<>();

    @NotNull
    private e0<Boolean> screenAnimated = new e0<>();

    @NotNull
    public final e0<Boolean> getScreenAnimated() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-147798451") ? (e0) iSurgeon.surgeon$dispatch("-147798451", new Object[]{this}) : this.screenAnimated;
    }

    @NotNull
    public final e0<String> getTabName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-473080256") ? (e0) iSurgeon.surgeon$dispatch("-473080256", new Object[]{this}) : this.tabName;
    }

    public final void setScreenAnimated(@NotNull e0<Boolean> e0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1285571161")) {
            iSurgeon.surgeon$dispatch("1285571161", new Object[]{this, e0Var});
        } else {
            i.f(e0Var, "<set-?>");
            this.screenAnimated = e0Var;
        }
    }

    public final void setTabName(@NotNull e0<String> e0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-545391010")) {
            iSurgeon.surgeon$dispatch("-545391010", new Object[]{this, e0Var});
        } else {
            i.f(e0Var, "<set-?>");
            this.tabName = e0Var;
        }
    }
}
