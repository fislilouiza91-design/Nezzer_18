package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHEngine;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEAnimatedViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long AHEANIMATEDVIEW_ASPECTRATIO = 7594222789952419722L;
    private static final long AHEANIMATEDVIEW_GIFURL = 9274838684923695L;
    private static final long AHEANIMATEDVIEW_SCALETYPE = 1015096712691932083L;
    private static final int AHEANIMATEDVIEW_SCALETYPE_CENTERCROP = 2;
    private static final int AHEANIMATEDVIEW_SCALETYPE_FITCENTER = 0;
    private static final int AHEANIMATEDVIEW_SCALETYPE_FITXY = 1;
    public static final long AHE_WIDGET_ANIMATEDVIEW = -2149351516928899638L;
    private static final String TAG = "AHEAnimatedViewWidgetNode";
    private double aspectRatio = 1.0d;
    private String gifUrl;
    private int scaleType;

    @WidgetNode(id = AHEAnimatedViewWidgetNode.AHE_WIDGET_ANIMATEDVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1079356679") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1079356679", new Object[]{this, obj}) : new AHEAnimatedViewWidgetNode();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1834911856") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1834911856", new Object[]{this, obj}) : new AHEAnimatedViewWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public double getDefaultValueForDoubleAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903511703")) {
            return ((Double) iSurgeon.surgeon$dispatch("-903511703", new Object[]{this, Long.valueOf(j10)})).doubleValue();
        }
        if (j10 == AHEANIMATEDVIEW_ASPECTRATIO) {
            return 1.0d;
        }
        return super.getDefaultValueForDoubleAttr(j10);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-697140740")) {
            iSurgeon.surgeon$dispatch("-697140740", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        if (aHEWidgetNode instanceof AHEAnimatedViewWidgetNode) {
            AHEAnimatedViewWidgetNode aHEAnimatedViewWidgetNode = (AHEAnimatedViewWidgetNode) aHEWidgetNode;
            this.aspectRatio = aHEAnimatedViewWidgetNode.aspectRatio;
            this.gifUrl = aHEAnimatedViewWidgetNode.gifUrl;
            this.scaleType = aHEAnimatedViewWidgetNode.scaleType;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "58891580")) {
            return (View) iSurgeon.surgeon$dispatch("58891580", new Object[]{this, context});
        }
        y yVarF = com.ahe.android.hybridengine.j.f(getAHERuntimeContext());
        return yVarF == null ? new ImageView(context) : yVarF.b(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        int size;
        int iMax;
        int iB;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-509071683")) {
            iSurgeon.surgeon$dispatch("-509071683", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int iA = AHEWidgetNode.AHEMeasureSpec.a(i10);
        int iA2 = AHEWidgetNode.AHEMeasureSpec.a(i11);
        boolean z10 = iA != 1073741824;
        boolean z11 = iA2 != 1073741824;
        if (z10 || z11) {
            double d10 = this.aspectRatio;
            if (d10 <= 0.0d) {
                if (AHEngine.y()) {
                    new IllegalArgumentException("非定高顶宽场景下需要设置aspectRatio");
                }
                b5.b.a(TAG + n4.a.a(new IllegalArgumentException("aspectRatio 非定高顶宽场景下需要设置aspectRatio")));
            }
            if (z10 && !z11) {
                size = View.MeasureSpec.getSize(i11);
                if (d10 > 0.0d) {
                    i12 = (int) (((double) size) * d10);
                }
            } else if (z10 || !z11) {
                size = 0;
            } else {
                int size2 = View.MeasureSpec.getSize(i10);
                if (d10 > 0.0d) {
                    i12 = size2;
                    size = (int) (((double) size2) / d10);
                } else {
                    i12 = size2;
                    size = 0;
                }
            }
            int iMax2 = Math.max(i12, getSuggestedMinimumWidth());
            iMax = Math.max(size, getSuggestedMinimumHeight());
            iB = iMax2;
        } else {
            iB = AHEWidgetNode.AHEMeasureSpec.b(i10);
            iMax = AHEWidgetNode.AHEMeasureSpec.b(i11);
        }
        setMeasuredDimension(AHEWidgetNode.resolveSize(iB, i10), AHEWidgetNode.resolveSize(iMax, i11));
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-486633410")) {
            iSurgeon.surgeon$dispatch("-486633410", new Object[]{this, context, view});
            return;
        }
        ImageView imageView = (ImageView) view;
        AHEImageWidgetNode.e eVar = new AHEImageWidgetNode.e();
        eVar.f5544f = true;
        setImageScaleType(imageView, this.scaleType);
        if (TextUtils.isEmpty(this.gifUrl)) {
            imageView.setImageDrawable(null);
        }
        y yVarF = com.ahe.android.hybridengine.j.f(getAHERuntimeContext());
        if (yVarF == null) {
            return;
        }
        yVarF.a(imageView, this.gifUrl, eVar);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetDoubleAttribute(long j10, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "685215296")) {
            iSurgeon.surgeon$dispatch("685215296", new Object[]{this, Long.valueOf(j10), Double.valueOf(d10)});
        } else if (j10 == AHEANIMATEDVIEW_ASPECTRATIO) {
            this.aspectRatio = d10;
        } else {
            super.onSetDoubleAttribute(j10, d10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "591722539")) {
            iSurgeon.surgeon$dispatch("591722539", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
        } else if (j10 == AHEANIMATEDVIEW_SCALETYPE) {
            this.scaleType = i10;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-234286136")) {
            iSurgeon.surgeon$dispatch("-234286136", new Object[]{this, Long.valueOf(j10), str});
        } else if (j10 == AHEANIMATEDVIEW_GIFURL) {
            this.gifUrl = str;
        } else {
            super.onSetStringAttribute(j10, str);
        }
    }

    public void setImageScaleType(ImageView imageView, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "180531160")) {
            iSurgeon.surgeon$dispatch("180531160", new Object[]{this, imageView, Integer.valueOf(i10)});
            return;
        }
        if (i10 == 1) {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        } else if (i10 != 2) {
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
    }
}
