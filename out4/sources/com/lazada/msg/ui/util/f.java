package com.lazada.msg.ui.util;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final boolean a(@NotNull FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2136625988")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2136625988", new Object[]{fragmentActivity})).booleanValue();
        }
        return (fragmentActivity.getResources().getConfiguration().uiMode & 48) == 32;
    }
}
