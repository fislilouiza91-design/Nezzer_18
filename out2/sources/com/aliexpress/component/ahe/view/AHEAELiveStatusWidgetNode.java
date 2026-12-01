package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAELiveStatusWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAELIVESTATUS_AELIVESTATUS = -1609142389155042138L;

    @WidgetNode(id = AHEAELiveStatusWidgetNode.DXAELIVESTATUS_AELIVESTATUS)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1013464450") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1013464450", new Object[]{this, obj}) : new AHEAELiveStatusWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1829569767") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1829569767", new Object[]{this, obj}) : new AHEAELiveStatusWidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-241026395")) {
            iSurgeon.surgeon$dispatch("-241026395", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-423814797") ? (View) iSurgeon.surgeon$dispatch("-423814797", new Object[]{this, context}) : new AHEAELiveStatusView(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1750770036")) {
            iSurgeon.surgeon$dispatch("1750770036", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1729338087")) {
            iSurgeon.surgeon$dispatch("1729338087", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
        }
    }
}
