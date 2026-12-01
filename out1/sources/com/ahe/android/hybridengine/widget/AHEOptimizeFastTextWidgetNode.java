package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.view.AHEOptimizeFastText;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEOptimizeFastTextWidgetNode extends AHEFastTextWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1285992507") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1285992507", new Object[]{this, obj}) : new AHEOptimizeFastTextWidgetNode();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEFastTextWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1121437998") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1121437998", new Object[]{this, obj}) : new AHEOptimizeFastTextWidgetNode();
    }

    public float getFastTranslateX() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "191428462") ? ((Float) iSurgeon.surgeon$dispatch("191428462", new Object[]{this})).floatValue() : getPaddingLeft();
    }

    public float getFastTranslateY() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "191458253") ? ((Float) iSurgeon.surgeon$dispatch("191458253", new Object[]{this})).floatValue() : this.translateY + this.realPaddingTop;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void layoutWithOptimize(int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1688841571")) {
            iSurgeon.surgeon$dispatch("1688841571", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            getNativeView().layout(i10, i11, i12, i13);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void measureWithOptimize(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "73668409")) {
            iSurgeon.surgeon$dispatch("73668409", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else if (getNativeView() != null) {
            getNativeView().measure(i10, i11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEFastTextWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-239783558")) {
            return (View) iSurgeon.surgeon$dispatch("-239783558", new Object[]{this, context});
        }
        AHEOptimizeFastText aHEOptimizeFastText = new AHEOptimizeFastText(context);
        aHEOptimizeFastText.setFastTextWidgetNode(this);
        return aHEOptimizeFastText;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEFastTextWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-843241477")) {
            iSurgeon.surgeon$dispatch("-843241477", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            super.onMeasure(i10, i11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEFastTextWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1155628096")) {
            iSurgeon.surgeon$dispatch("-1155628096", new Object[]{this, context, view});
        } else {
            view.requestLayout();
            view.invalidate();
        }
    }
}
