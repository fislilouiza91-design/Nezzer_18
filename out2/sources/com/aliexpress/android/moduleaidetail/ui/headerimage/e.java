package com.aliexpress.android.moduleaidetail.ui.headerimage;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.media.video.controller.AEBaseVideoControllerView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements AEBaseVideoControllerView.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ HeaderImagePagerAdapter a;

    public e(HeaderImagePagerAdapter headerImagePagerAdapter) {
        this.a = headerImagePagerAdapter;
    }

    @Override // com.aliexpress.component.media.video.controller.AEBaseVideoControllerView.b
    public final void a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "239421333")) {
            iSurgeon.surgeon$dispatch("239421333", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.a.m.invoke(Boolean.valueOf(z));
        }
    }
}
