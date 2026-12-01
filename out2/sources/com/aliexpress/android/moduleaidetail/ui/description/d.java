package com.aliexpress.android.moduleaidetail.ui.description;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.text.w;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final boolean a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1009635130")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1009635130", new Object[]{str})).booleanValue();
        }
        return !(str == null || w.E(str));
    }

    public static final boolean b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1040417262")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1040417262", new Object[]{str})).booleanValue();
        }
        return !(str == null || w.E(str));
    }
}
