package com.alibaba.aliexpress.android.search.activate.nav.activate;

import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.alibaba.aliexpress.android.search.activate.bean.ActivateNativeCellBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vm.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final JSONObject f6686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f6687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f6688c = AHEJSConstants.MODULE_NATIVE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public ActivateNativeCellBean f6689d;

    public i(@NotNull JSONObject jSONObject, @NotNull String str) {
        this.f6686a = jSONObject;
        this.f6687b = str;
    }

    @Nullable
    public final ActivateNativeCellBean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-307826305") ? (ActivateNativeCellBean) iSurgeon.surgeon$dispatch("-307826305", new Object[]{this}) : this.f6689d;
    }

    public final void O0(@Nullable ActivateNativeCellBean activateNativeCellBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1996821867")) {
            iSurgeon.surgeon$dispatch("-1996821867", new Object[]{this, activateNativeCellBean});
        } else {
            this.f6689d = activateNativeCellBean;
        }
    }

    @NotNull
    public final Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1290194768")) {
            return iSurgeon.surgeon$dispatch("-1290194768", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "-942496286") ? (JSONObject) iSurgeon2.surgeon$dispatch("-942496286", new Object[]{this}) : this.f6686a;
    }

    @NotNull
    public final String getFloorName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-451258119") ? (String) iSurgeon.surgeon$dispatch("-451258119", new Object[]{this}) : this.f6687b;
    }

    @NotNull
    public final String getFloorType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1432043560") ? (String) iSurgeon.surgeon$dispatch("1432043560", new Object[]{this}) : this.f6688c;
    }

    @NotNull
    public final String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1186476418") ? (String) iSurgeon.surgeon$dispatch("1186476418", new Object[]{this}) : getFloorName();
    }

    public final boolean isFloating() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-613555300")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-613555300", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean isScrollable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1967269861")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1967269861", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean isSnapShot() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2059595006")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2059595006", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean isSticky() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634054425")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1634054425", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
