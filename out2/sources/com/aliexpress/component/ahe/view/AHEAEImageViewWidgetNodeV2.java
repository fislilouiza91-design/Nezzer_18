package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEImageViewWidgetNodeV2 extends AHEAEImageViewWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_AE_IMAGE = 13432930274280L;
    public static final long DXAEIMAGEVIEW_AEIMAGEVIEW = 6256647637976761615L;
    public static final long DXAEIMAGEVIEW_IMAGEDIRECTION = -7172086857263659598L;
    public static final int DXAEIMAGEVIEW_IMAGEDIRECTION_LTR = 0;
    public static final int DXAEIMAGEVIEW_IMAGEDIRECTION_RTL = 1;
    private int imageDirection = 0;

    @WidgetNode(id = 6256647637976761615L)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-561503798") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-561503798", new Object[]{this, obj}) : new AHEAEImageViewWidgetNodeV2();
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNode
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1018728397") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1018728397", new Object[]{this, obj}) : new AHEAEImageViewWidgetNodeV2();
    }

    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-655361553")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-655361553", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if ((aHEWidgetNode instanceof AHEAEImageViewWidgetNodeV2) && ((AHEAEImageViewWidgetNodeV2) aHEWidgetNode).imageDirection == this.imageDirection) {
            return super.changed(aHEWidgetNode);
        }
        return true;
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "854138901")) {
            return ((Integer) iSurgeon.surgeon$dispatch("854138901", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == -7172086857263659598L) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2075452159")) {
            iSurgeon.surgeon$dispatch("2075452159", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
        } else {
            if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEImageViewWidgetNodeV2)) {
                return;
            }
            super.onClone(aHEWidgetNode, z);
            this.imageDirection = ((AHEAEImageViewWidgetNodeV2) aHEWidgetNode).imageDirection;
        }
    }

    @Override // com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220036635")) {
            iSurgeon.surgeon$dispatch("220036635", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (this.imageDirection == 1) {
            ((ImageView) view).setScaleX(-1.0f);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1487855662")) {
            iSurgeon.surgeon$dispatch("1487855662", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
        } else if (j == -7172086857263659598L) {
            this.imageDirection = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }
}
