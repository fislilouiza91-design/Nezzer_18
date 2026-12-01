package com.aliexpress.android.aeaicart.usecase;

import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.service.eventcenter.EventBean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class h implements com.aliexpress.service.eventcenter.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17207a;

    public /* synthetic */ h(int i12) {
        this.f17207a = i12;
    }

    @Override // com.aliexpress.service.eventcenter.a
    public final void onEventHandler(EventBean eventBean) {
        switch (this.f17207a) {
            case 0:
                CartChoiceBarManager.g(eventBean);
                break;
            default:
                AEGlobalExperimentSDK.g(eventBean);
                break;
        }
    }
}
