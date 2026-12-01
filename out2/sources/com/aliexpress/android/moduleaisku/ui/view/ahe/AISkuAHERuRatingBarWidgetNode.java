package com.aliexpress.android.moduleaisku.ui.view.ahe;

import android.content.Context;
import android.view.View;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuAHERuRatingBarWidgetNode extends AHEWidgetNode {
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
            return InstrumentAPI.support(iSurgeon, "2141306351") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("2141306351", new Object[]{this, obj}) : new AISkuAHERuRatingBarWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-375520936") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-375520936", new Object[]{this, obj}) : new AISkuAHERuRatingBarWidgetNode();
    }

    public String getDefaultValueForStringAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "789828701")) {
            return (String) iSurgeon.surgeon$dispatch("789828701", new Object[]{this, Long.valueOf(j)});
        }
        if (j == 5286125886821536383L) {
            return "5.0";
        }
        return j == 38200462374L ? "small" : super.getDefaultValueForStringAttr(j);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1573792276")) {
            iSurgeon.surgeon$dispatch("1573792276", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1877092580")) {
            iSurgeon.surgeon$dispatch("1877092580", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AISkuAHERuRatingBarWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AISkuAHERuRatingBarWidgetNode aISkuAHERuRatingBarWidgetNode = (AISkuAHERuRatingBarWidgetNode) aHEWidgetNode;
        this.ratings = aISkuAHERuRatingBarWidgetNode.ratings;
        this.type = aISkuAHERuRatingBarWidgetNode.type;
        this.progressColor = aISkuAHERuRatingBarWidgetNode.progressColor;
        this.starScale = aISkuAHERuRatingBarWidgetNode.starScale;
        this.useFrStyle = aISkuAHERuRatingBarWidgetNode.useFrStyle;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1196556252") ? (View) iSurgeon.surgeon$dispatch("-1196556252", new Object[]{this, context}) : new AISkuRuDXRatingBarView(context, this.ratings, this.type, this.progressColor, this.starScale, this.useFrStyle);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-430420571")) {
            iSurgeon.surgeon$dispatch("-430420571", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-750810538")) {
            iSurgeon.surgeon$dispatch("-750810538", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
        }
    }

    public void onSetDoubleAttribute(long j, double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "545689176")) {
            iSurgeon.surgeon$dispatch("545689176", new Object[]{this, Long.valueOf(j), Double.valueOf(d)});
        } else if (j == -7438783241378491989L) {
            this.starScale = d;
        } else {
            super.onSetDoubleAttribute(j, d);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-621039853")) {
            iSurgeon.surgeon$dispatch("-621039853", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
        } else if (j == -4091866526736759776L) {
            this.useFrStyle = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-605600080")) {
            iSurgeon.surgeon$dispatch("-605600080", new Object[]{this, Long.valueOf(j), str});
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
