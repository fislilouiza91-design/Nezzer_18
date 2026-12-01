package com.aliexpress.android.moduleaidetail.ahe.widget;

import android.content.Context;
import android.view.View;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEDetailCollectCardLoadingViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAEDETAILCOLLECTCARDLOADINGVIEW_AEDETAILCOLLECTCARDLOADINGVIEW = 4910907667779866768L;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "587862066") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("587862066", new Object[]{this, obj}) : new AHEAEDetailCollectCardLoadingViewWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "556943003") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("556943003", new Object[]{this, obj}) : new AHEAEDetailCollectCardLoadingViewWidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "30739057")) {
            iSurgeon.surgeon$dispatch("30739057", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "139141159") ? (View) iSurgeon.surgeon$dispatch("139141159", new Object[]{this, context}) : new DXLoadingView(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2041964072")) {
            iSurgeon.surgeon$dispatch("2041964072", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2001103539")) {
            iSurgeon.surgeon$dispatch("2001103539", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
        }
    }
}
