package com.aliexpress.android.moduleaisku.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final s a = new s();

    @NotNull
    public final String a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1546238856")) {
            return (String) iSurgeon.surgeon$dispatch("1546238856", new Object[]{this, Boolean.valueOf(z)});
        }
        if (!z) {
            return InitSecurityBridge.BLANK_STRING;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1915732046")) {
            return (String) iSurgeon2.surgeon$dispatch("-1915732046", new Object[]{this});
        }
        String string = com.aidc.immortal.a.a.getString(2131891196);
        kotlin.jvm.internal.i.e(string, "getContext().getString(R.string.string_lot)");
        return string;
    }
}
