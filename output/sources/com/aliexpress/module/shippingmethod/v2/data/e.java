package com.aliexpress.module.shippingmethod.v2.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final HashMap<String, String> f37097a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public String f37098b;

    @NotNull
    public final HashMap<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1389449490") ? (HashMap) iSurgeon.surgeon$dispatch("1389449490", new Object[]{this}) : this.f37097a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "49774087") ? (String) iSurgeon.surgeon$dispatch("49774087", new Object[]{this}) : this.f37098b;
    }

    public final void c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "371201975")) {
            iSurgeon.surgeon$dispatch("371201975", new Object[]{this, str});
        } else {
            this.f37098b = str;
        }
    }
}
