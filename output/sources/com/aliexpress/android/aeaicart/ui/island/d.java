package com.aliexpress.android.aeaicart.ui.island;

import android.content.res.Resources;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.text.s;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final int a(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2027197020") ? ((Integer) iSurgeon.surgeon$dispatch("2027197020", new Object[]{Integer.valueOf(i12)})).intValue() : (int) ((i12 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static final long b(@Nullable String str) {
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1004243708")) {
            return ((Long) iSurgeon.surgeon$dispatch("1004243708", new Object[]{str})).longValue();
        }
        if (str == null || (lI = s.i(str)) == null) {
            return 0L;
        }
        return lI.longValue();
    }
}
