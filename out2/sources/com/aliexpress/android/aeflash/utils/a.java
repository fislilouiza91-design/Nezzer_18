package com.aliexpress.android.aeflash.utils;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import com.aliexpress.service.utils.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1593401971")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1593401971", new Object[]{this, Float.valueOf(50.0f)})).intValue();
        }
        Application applicationD = AESreFlash.f.a().d();
        if (applicationD == null) {
            return 0;
        }
        return (int) ((50.0f * applicationD.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final boolean b(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1697436388")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1697436388", new Object[]{this, application})).booleanValue();
        }
        if (application == null) {
            return false;
        }
        return u.a(application);
    }
}
