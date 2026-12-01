package com.aliexpress.module.share.service;

import android.app.Activity;
import android.app.Application;
import com.alibaba.droid.ripper.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.traffic.service.DeepLink;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class IFacebookService extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public abstract DeepLink getFacebookDeepLinkSingleton();

    @Override // com.alibaba.droid.ripper.c
    public void init(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-760733172")) {
            iSurgeon.surgeon$dispatch("-760733172", new Object[]{this, application});
        }
    }

    public abstract void shareLink(Activity activity, String str, String str2, String str3, String str4);

    public abstract void shareLink(Activity activity, String str, String str2, String str3, String str4, IFacebookShareService iFacebookShareService);
}
