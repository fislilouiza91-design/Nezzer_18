package com.aliexpress.android.aeflash.ability.switcher;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.File;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @NotNull
    public static final File b = new File("/data/local/tmp", "sre-flash-dir");

    public static final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1970486569")) {
            iSurgeon.surgeon$dispatch("-1970486569", new Object[]{a});
            return;
        }
        File file = b;
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-47597311") ? ((Boolean) iSurgeon.surgeon$dispatch("-47597311", new Object[]{this})).booleanValue() : c("sre-debug");
    }

    public final boolean c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1504064690")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1504064690", new Object[]{this, str})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "866285208") ? ((Boolean) iSurgeon2.surgeon$dispatch("866285208", new Object[]{this, InitSecurityBridge.BLANK_STRING, str})).booleanValue() : new File(b, str).exists();
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2091941150") ? ((Boolean) iSurgeon.surgeon$dispatch("2091941150", new Object[]{this})).booleanValue() : c("sre-offline");
    }
}
