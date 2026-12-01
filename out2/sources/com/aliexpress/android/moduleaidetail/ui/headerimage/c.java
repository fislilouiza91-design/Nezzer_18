package com.aliexpress.android.moduleaidetail.ui.headerimage;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.media.video.controller.AEBaseVideoControllerView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements AEBaseVideoControllerView.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ VideoPageView a;

    public c(VideoPageView videoPageView) {
        this.a = videoPageView;
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView.d
    public final void a(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1397611864")) {
            iSurgeon.surgeon$dispatch("1397611864", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        VideoPageView.State stateC = HeaderImagePagerAdapter.u.c(i);
        if (stateC != null) {
            this.a.applyState(stateC, 0);
        }
    }
}
