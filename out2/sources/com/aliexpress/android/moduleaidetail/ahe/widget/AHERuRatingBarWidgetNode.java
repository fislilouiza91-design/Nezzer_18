package com.aliexpress.android.moduleaidetail.ahe.widget;

import android.content.Context;
import android.view.View;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHERuRatingBarWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXRURATINGBAR_PROGRESSCOLOR = -8545652221886607999L;
    public static final long DXRURATINGBAR_RATINGS = 5286125886821536383L;
    public static final long DXRURATINGBAR_RURATINGBAR = 4567828913854676044L;
    public static final long DXRURATINGBAR_STARSCALE = -7438783241378491989L;
    public static final long DXRURATINGBAR_TYPE = 38200462374L;
    public static final long DXRURATINGBAR_USEFRSTYLE = -4091866526736759776L;
    private String progressColor;
    private double starScale;
    private String ratings = "5.0";
    private String type = "small";
    private boolean useFrStyle = false;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1211822357") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1211822357", new Object[]{this, obj}) : new AHERuRatingBarWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1422913964") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1422913964", new Object[]{this, obj}) : new AHERuRatingBarWidgetNode();
    }

    public String getDefaultValueForStringAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-994994975")) {
            return (String) iSurgeon.surgeon$dispatch("-994994975", new Object[]{this, Long.valueOf(j)});
        }
        if (j == 5286125886821536383L) {
            return "5.0";
        }
        return j == 38200462374L ? "small" : super.getDefaultValueForStringAttr(j);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1624762984")) {
            iSurgeon.surgeon$dispatch("-1624762984", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1861770976")) {
            iSurgeon.surgeon$dispatch("1861770976", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHERuRatingBarWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHERuRatingBarWidgetNode aHERuRatingBarWidgetNode = (AHERuRatingBarWidgetNode) aHEWidgetNode;
        this.ratings = aHERuRatingBarWidgetNode.ratings;
        this.type = aHERuRatingBarWidgetNode.type;
        this.progressColor = aHERuRatingBarWidgetNode.progressColor;
        this.starScale = aHERuRatingBarWidgetNode.starScale;
        this.useFrStyle = aHERuRatingBarWidgetNode.useFrStyle;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "778474528") ? (View) iSurgeon.surgeon$dispatch("778474528", new Object[]{this, context}) : new RuDXRatingBarView(context, this.ratings, this.type, this.progressColor, this.starScale, this.useFrStyle);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "378071969")) {
            iSurgeon.surgeon$dispatch("378071969", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "345601498")) {
            iSurgeon.surgeon$dispatch("345601498", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
        }
    }

    public void onSetDoubleAttribute(long j, double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2007014108")) {
            iSurgeon.surgeon$dispatch("2007014108", new Object[]{this, Long.valueOf(j), Double.valueOf(d)});
        } else if (j == -7438783241378491989L) {
            this.starScale = d;
        } else {
            super.onSetDoubleAttribute(j, d);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-962817777")) {
            iSurgeon.surgeon$dispatch("-962817777", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
        } else if (j == -4091866526736759776L) {
            this.useFrStyle = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1914744148")) {
            iSurgeon.surgeon$dispatch("-1914744148", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == 5286125886821536383L) {
            this.ratings = str;
            return;
        }
        if (j == 38200462374L) {
            this.type = str;
        } else if (j == -8545652221886607999L) {
            this.progressColor = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
