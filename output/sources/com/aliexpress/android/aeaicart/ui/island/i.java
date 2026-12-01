package com.aliexpress.android.aeaicart.ui.island;

import android.graphics.Color;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final int a(@Nullable String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-704034859")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-704034859", new Object[]{str, str2})).intValue();
        }
        if (str == null) {
            str = str2;
        }
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return Color.parseColor(str2);
        }
    }
}
