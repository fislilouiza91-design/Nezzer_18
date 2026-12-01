package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.view.AHENativeSwitch;
import com.ahe.android.hybridengine.view.AHEOptimizeNativeSwitch;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEOptimizeSwitchWidget extends AHESwitchWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-506171794") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-506171794", new Object[]{this, obj}) : new AHEOptimizeSwitchWidget();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHESwitchWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1793892567") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1793892567", new Object[]{this, obj}) : new AHEOptimizeSwitchWidget();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void layoutWithOptimize(int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1259894694")) {
            iSurgeon.surgeon$dispatch("-1259894694", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            getNativeView().layout(i10, i11, i12, i13);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void measureWithOptimize(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1779663202")) {
            iSurgeon.surgeon$dispatch("1779663202", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        AHENativeSwitch aHENativeSwitch = (AHENativeSwitch) getNativeView();
        aHENativeSwitch.measure(i10, i11);
        setMeasuredDimension(aHENativeSwitch.getMeasuredWidthAndState(), aHENativeSwitch.getMeasuredHeightAndState());
    }

    @Override // com.ahe.android.hybridengine.widget.AHESwitchWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1673580899")) {
            return (View) iSurgeon.surgeon$dispatch("1673580899", new Object[]{this, context});
        }
        AHEOptimizeNativeSwitch aHEOptimizeNativeSwitch = new AHEOptimizeNativeSwitch(context);
        aHEOptimizeNativeSwitch.setWidgetNode(this);
        return aHEOptimizeNativeSwitch;
    }

    @Override // com.ahe.android.hybridengine.widget.AHESwitchWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1970872073")) {
            iSurgeon.surgeon$dispatch("-1970872073", new Object[]{this, context, view});
            return;
        }
        if (view == null || !(view instanceof AHENativeSwitch)) {
            return;
        }
        AHENativeSwitch aHENativeSwitch = (AHENativeSwitch) view;
        aHENativeSwitch.setClickable(true);
        aHENativeSwitch.setTextOn(CodeInputView.EMPTY_TEXT);
        aHENativeSwitch.setTextOff(CodeInputView.EMPTY_TEXT);
        aHENativeSwitch.setShowText(false);
        aHENativeSwitch.setThumbTextPadding(0);
        aHENativeSwitch.setSplitTrack(false);
        int layoutHeight = getLayoutHeight();
        if (layoutHeight > 0) {
            setBackground(context, aHENativeSwitch, layoutHeight);
        }
        this.isInitSwitchState = true;
        aHENativeSwitch.setChecked(this.switchOn == 1);
        this.isInitSwitchState = false;
    }

    @Override // com.ahe.android.hybridengine.widget.AHESwitchWidgetNode
    public void setBackground(Context context, AHENativeSwitch aHENativeSwitch, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "501930696")) {
            iSurgeon.surgeon$dispatch("501930696", new Object[]{this, context, aHENativeSwitch, Integer.valueOf(i10)});
        } else {
            super.setBackground(context, aHENativeSwitch, i10);
        }
    }
}
