package com.aliexpress.android.global.experiment;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.service.app.BaseApplication;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements BaseApplication.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-45237123")) {
            iSurgeon.surgeon$dispatch("-45237123", new Object[0]);
        } else {
            AEGlobalExperimentSDK.a.t("appForeground");
        }
    }

    public final void onApplicationEnterBackground(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-574712309")) {
            iSurgeon.surgeon$dispatch("-574712309", new Object[]{this, application});
        }
    }

    public final void onApplicationEnterForeground(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-589928288")) {
            iSurgeon.surgeon$dispatch("-589928288", new Object[]{this, application});
        } else {
            if (System.currentTimeMillis() - AEGlobalExperimentSDK.l < AEGlobalExperimentSDK.i(AEGlobalExperimentSDK.a) * SecExceptionCode.SEC_ERROR_ATLAS_ENC) {
                return;
            }
            AEGlobalExperimentSDK.i.postDelayed(new d(), 2000L);
        }
    }
}
