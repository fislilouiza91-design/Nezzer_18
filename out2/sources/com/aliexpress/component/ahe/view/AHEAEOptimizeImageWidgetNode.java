package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.widget.AHEOptimizeImageWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEOptimizeImageWidgetNode extends AHEOptimizeImageWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAEIMAGEVIEW_AEIMAGEVIEW = 6256647637976761615L;
    public static final long DXAEIMAGEVIEW_IMAGEDIRECTION = -7172086857263659598L;
    public static final int DXAEIMAGEVIEW_IMAGEDIRECTION_LTR = 0;
    public static final int DXAEIMAGEVIEW_IMAGEDIRECTION_RTL = 1;
    private int imageDirection = 0;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1681860148") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1681860148", new Object[]{this, obj}) : new AHEAEOptimizeImageWidgetNode();
        }
    }

    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1248938549") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1248938549", new Object[]{this, obj}) : new AHEAEOptimizeImageWidgetNode();
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "268646995")) {
            return ((Integer) iSurgeon.surgeon$dispatch("268646995", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == -7172086857263659598L) {
            return 0;
        }
        return super/*com.ahe.android.hybridengine.widget.AHEImageWidgetNode*/.getDefaultValueForIntAttr(j);
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "829917313")) {
            iSurgeon.surgeon$dispatch("829917313", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
        } else {
            if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEOptimizeImageWidgetNode)) {
                return;
            }
            super/*com.ahe.android.hybridengine.widget.AHEImageWidgetNode*/.onClone(aHEWidgetNode, z);
            this.imageDirection = ((AHEAEOptimizeImageWidgetNode) aHEWidgetNode).imageDirection;
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "896440281")) {
            iSurgeon.surgeon$dispatch("896440281", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (this.imageDirection == 1) {
            ((ImageView) view).setScaleX(-1.0f);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "358002608")) {
            iSurgeon.surgeon$dispatch("358002608", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
        } else if (j == -7172086857263659598L) {
            this.imageDirection = i;
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEImageWidgetNode*/.onSetIntAttribute(j, i);
        }
    }
}
