package com.alibaba.aliexpress.android.search.recommend.service;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import dt.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CommonRecommendService f7519a;

    public a(CommonRecommendService commonRecommendService) {
        this.f7519a = commonRecommendService;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1444035828")) {
            iSurgeon.surgeon$dispatch("1444035828", new Object[]{this});
            return;
        }
        CommonRecommendService commonRecommendService = this.f7519a;
        pt.b<IAncItemModel> bVar = commonRecommendService.f7510b;
        if (bVar != null) {
            bVar.A(true);
        }
        com.alibaba.aliexpress.android.search.core.loadmore.b bVarW = commonRecommendService.h().w();
        if (bVarW != null) {
            bVarW.b(LoadMoreState.STATE_COMPLETE, CodeInputView.EMPTY_TEXT);
        }
    }
}
