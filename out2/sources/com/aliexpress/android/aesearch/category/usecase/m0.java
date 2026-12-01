package com.aliexpress.android.aesearch.category.usecase;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final void a(@Nullable FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "105378276")) {
            iSurgeon.surgeon$dispatch("105378276", new Object[]{fragmentActivity});
            return;
        }
        if (fragmentActivity == null || !fragmentActivity.isFinishing()) {
            if (fragmentActivity == null || !fragmentActivity.isDestroyed()) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-765855473")) {
                    iSurgeon2.surgeon$dispatch("-765855473", new Object[]{"Page_Category", InitSecurityBridge.BLANK_STRING});
                } else {
                    CategoryPreRequestManager.h.a().c();
                }
            }
        }
    }
}
