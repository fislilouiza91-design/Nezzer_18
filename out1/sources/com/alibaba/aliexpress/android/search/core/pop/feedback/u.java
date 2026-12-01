package com.alibaba.aliexpress.android.search.core.pop.feedback;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final u f7153a = new u();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1111427554")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1111427554", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Nullable
    public final UserFeedBackBean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524549576")) {
            return (UserFeedBackBean) iSurgeon.surgeon$dispatch("1524549576", new Object[]{this});
        }
        return null;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1672670508")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1672670508", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-987946634")) {
            iSurgeon.surgeon$dispatch("-987946634", new Object[]{this});
        } else {
            ab0.b.c(com.aidc.immortal.a.f6247a, "UserFeedBackToast").edit().putLong("lastSelectTime", System.currentTimeMillis()).apply();
        }
    }
}
