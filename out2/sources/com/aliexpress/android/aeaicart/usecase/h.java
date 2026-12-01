package com.aliexpress.android.aeaicart.usecase;

import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.service.eventcenter.EventBean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class h implements com.aliexpress.service.eventcenter.a {
    public final /* synthetic */ int a;

    public final void onEventHandler(EventBean eventBean) {
        switch (this.a) {
            case 0:
                CartChoiceBarManager.g(eventBean);
                break;
            default:
                AEGlobalExperimentSDK.g(eventBean);
                break;
        }
    }
}
