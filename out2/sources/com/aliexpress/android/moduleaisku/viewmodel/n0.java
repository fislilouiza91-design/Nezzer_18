package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n0 extends androidx.lifecycle.v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONObject N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1792486616")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1792486616", new Object[]{this});
        }
        return null;
    }

    public final void O0(@Nullable GalaxySKUPropertyValue[] galaxySKUPropertyValueArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "440549890")) {
            iSurgeon.surgeon$dispatch("440549890", new Object[]{this, galaxySKUPropertyValueArr});
        }
    }

    public final void P0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "871445425")) {
            iSurgeon.surgeon$dispatch("871445425", new Object[]{this, str});
        }
    }

    public final void S0(@Nullable GalaxySKUInfo galaxySKUInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227496004")) {
            iSurgeon.surgeon$dispatch("-1227496004", new Object[]{this, galaxySKUInfo});
        }
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-28765568")) {
            iSurgeon.surgeon$dispatch("-28765568", new Object[]{this});
        } else {
            super.onCleared();
        }
    }
}
