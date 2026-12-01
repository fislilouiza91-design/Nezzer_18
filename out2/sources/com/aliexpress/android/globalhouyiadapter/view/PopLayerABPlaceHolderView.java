package com.aliexpress.android.globalhouyiadapter.view;

import android.content.Context;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.factory.PLViewInfo;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@PLViewInfo(type = "placeholder")
public class PopLayerABPlaceHolderView extends AEBasePopLayerView<View, com.aliexpress.android.globalhouyi.trigger.k> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String u;
    public String v;

    public PopLayerABPlaceHolderView(Context context) {
        super(context);
        this.u = getLogTag();
    }

    public String getLogTag() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1319242676") ? (String) iSurgeon.surgeon$dispatch("-1319242676", new Object[]{this}) : "PopLayerPlaceHolder";
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView, com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView.a
    public void onPopLayerViewDisplayed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1762960675")) {
            iSurgeon.surgeon$dispatch("1762960675", new Object[]{this});
            return;
        }
        super.onPopLayerViewDisplayed();
        LogUtil.d(this.u, "onPopLayerViewDisplayed, trackUuid: " + this.v, new Object[0]);
        b40.f.f(this.mPopRequest, "AEPLDisplay", null);
    }

    @Override // com.aliexpress.android.globalhouyiadapter.view.AEBasePopLayerView, com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView.a
    public void onPopLayerViewRemoved() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-666229500")) {
            iSurgeon.surgeon$dispatch("-666229500", new Object[]{this});
            return;
        }
        super.onPopLayerViewRemoved();
        LogUtil.d(this.u, "onPopLayerViewRemoved, trackUuid: " + this.v, new Object[0]);
        b40.f.f(this.mPopRequest, "AEPLDontDisplay", null);
    }

    @Override // com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView
    public void init(Context context, com.aliexpress.android.globalhouyi.trigger.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-831295926")) {
            iSurgeon.surgeon$dispatch("-831295926", new Object[]{this, context, kVar});
            return;
        }
        super.init(context, kVar);
        this.v = com.aliexpress.android.globalhouyi.trigger.k.D(kVar);
        setPopRequest(kVar);
        b40.f.f(kVar, "AEPLShouldDisplay", null);
        displayMe();
        increaseReadTimes();
        Request request = this.mPopRequest;
        b40.b.c(request != 0 ? ((com.aliexpress.android.globalhouyi.trigger.k) request).w() : null, "PopLayerABPlaceHolderView#init");
        close();
        b40.f.f(this.mPopRequest, TrackConst.EVENT_POPLAYER_CLOSE_CLICK, null);
    }
}
