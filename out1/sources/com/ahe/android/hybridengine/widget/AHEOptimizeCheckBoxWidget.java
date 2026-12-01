package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.ahe.android.hybridengine.view.AHEOptimizeCheckBox;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEOptimizeCheckBoxWidget extends AHECheckBoxWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-141811427") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-141811427", new Object[]{this, obj}) : new AHEOptimizeCheckBoxWidget();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHECheckBoxWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1757580666") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1757580666", new Object[]{this, obj}) : new AHEOptimizeCheckBoxWidget();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void layoutWithOptimize(int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1011010805")) {
            iSurgeon.surgeon$dispatch("-1011010805", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            ((AppCompatCheckBox) getNativeView()).layout(i10, i11, i12, i13);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void measureWithOptimize(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "125123729")) {
            iSurgeon.surgeon$dispatch("125123729", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) getNativeView();
        appCompatCheckBox.measure(i10, i11);
        setMeasuredDimension(appCompatCheckBox.getMeasuredWidthAndState(), appCompatCheckBox.getMeasuredHeightAndState());
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeginSetConstAttribute(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1226568481")) {
            iSurgeon.surgeon$dispatch("1226568481", new Object[]{this, context});
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHECheckBoxWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1631649582")) {
            return (View) iSurgeon.surgeon$dispatch("-1631649582", new Object[]{this, context});
        }
        AHEOptimizeCheckBox aHEOptimizeCheckBox = this.disableDefaultStyle ? new AHEOptimizeCheckBox(context, null, -1) : new AHEOptimizeCheckBox(context);
        aHEOptimizeCheckBox.setWidgetNode(this);
        return aHEOptimizeCheckBox;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onEndSetConstAttribute(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1317637329")) {
            iSurgeon.surgeon$dispatch("-1317637329", new Object[]{this, context});
        } else {
            createNativeView(context);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHECheckBoxWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1353801880")) {
            iSurgeon.surgeon$dispatch("-1353801880", new Object[]{this, context, view});
            return;
        }
        if (view instanceof AppCompatCheckBox) {
            AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) view;
            appCompatCheckBox.setClickable(true);
            int layoutWidth = getLayoutWidth();
            int layoutHeight = getLayoutHeight();
            if (layoutWidth > 0 && layoutHeight > 0) {
                setCheckDrawable(appCompatCheckBox, layoutWidth, layoutHeight);
            }
            setChecked(appCompatCheckBox, getChecked() == 1);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHECheckBoxWidgetNode
    public void setCheckDrawable(AppCompatCheckBox appCompatCheckBox, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1469839584")) {
            iSurgeon.surgeon$dispatch("-1469839584", new Object[]{this, appCompatCheckBox, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            super.setCheckDrawable(appCompatCheckBox, i10, i11);
        }
    }
}
