package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.view.AHENativeScrollerIndicator;
import com.ahe.android.hybridengine.widget.AHEScrollerIndicator;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEScrollerIndicatorWidgetNode extends AHEScrollerIndicator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAESCROLLERINDICATOR_AESCROLLERINDICATOR = -6168607978398953348L;

    @WidgetNode(id = AHEAEScrollerIndicatorWidgetNode.DXAESCROLLERINDICATOR_AESCROLLERINDICATOR)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-698121021") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-698121021", new Object[]{this, obj}) : new AHEAEScrollerIndicatorWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "808311852") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("808311852", new Object[]{this, obj}) : new AHEAEScrollerIndicatorWidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1410302784")) {
            iSurgeon.surgeon$dispatch("-1410302784", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onBindEvent(context, view, j);
        }
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1893771256")) {
            return (View) iSurgeon.surgeon$dispatch("1893771256", new Object[]{this, context});
        }
        View viewOnCreateView = super.onCreateView(context);
        return viewOnCreateView instanceof AHENativeScrollerIndicator ? new AEAHENativeScrollerIndicator(context) : viewOnCreateView;
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "418734969")) {
            iSurgeon.surgeon$dispatch("418734969", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "560061698")) {
            iSurgeon.surgeon$dispatch("560061698", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
        }
    }
}
