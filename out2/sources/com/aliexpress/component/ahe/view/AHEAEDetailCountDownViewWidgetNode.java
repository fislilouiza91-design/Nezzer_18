package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEDetailCountDownViewWidgetNode extends AHEAECountDownViewWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAEDETAILCOUNTDOWNVIEW_AEDETAILCOUNTDOWNVIEW = -6522122645333390038L;
    public static final long DXAEDETAILCOUNTDOWNVIEW_BEHAVIORTYPE = -703881359744414210L;
    private int behaviorType;

    @WidgetNode(id = AHEAEDetailCountDownViewWidgetNode.DXAEDETAILCOUNTDOWNVIEW_AEDETAILCOUNTDOWNVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1525414867") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1525414867", new Object[]{this, obj}) : new AHEAEDetailCountDownViewWidgetNode();
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAECountDownViewWidgetNode
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1847172292") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1847172292", new Object[]{this, obj}) : new AHEAEDetailCountDownViewWidgetNode();
    }

    @Override // com.aliexpress.component.ahe.view.AHEAECountDownViewWidgetNode
    public int getNewBehaviorType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "806264063")) {
            return ((Integer) iSurgeon.surgeon$dispatch("806264063", new Object[]{this})).intValue();
        }
        return 6;
    }

    @Override // com.aliexpress.component.ahe.view.AHEAECountDownViewWidgetNode
    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1536248912")) {
            iSurgeon.surgeon$dispatch("-1536248912", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAECountDownViewWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1674570184")) {
            iSurgeon.surgeon$dispatch("1674570184", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
        } else {
            if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEDetailCountDownViewWidgetNode)) {
                return;
            }
            super.onClone(aHEWidgetNode, z);
            this.behaviorType = ((AHEAEDetailCountDownViewWidgetNode) aHEWidgetNode).behaviorType;
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAECountDownViewWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "88593160") ? (View) iSurgeon.surgeon$dispatch("88593160", new Object[]{this, context}) : super.onCreateView(context);
    }

    @Override // com.aliexpress.component.ahe.view.AHEAECountDownViewWidgetNode
    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "810083977")) {
            iSurgeon.surgeon$dispatch("810083977", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAECountDownViewWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "434115570")) {
            iSurgeon.surgeon$dispatch("434115570", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAECountDownViewWidgetNode
    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-473488393")) {
            iSurgeon.surgeon$dispatch("-473488393", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
        } else if (j == DXAEDETAILCOUNTDOWNVIEW_BEHAVIORTYPE) {
            this.behaviorType = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }
}
