package com.aliexpress.component.ahe.view.ai.multitext;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Pair;
import android.view.View;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.AHEAEPopCountdownViewWidgetNode;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class MultiTextNode extends AHELayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_MULTI_TEXT_NODE = 7959488595931566009L;
    public static int DEFAULT_TEXT_SIZE;
    int fontSize;
    int lineHeight;
    private b mTextRender;
    int maxWidth;
    int numberOfLine;
    int textAlign;
    int textFlags;
    int textOverflow;
    int textStyle;
    private String fontFamily = "regular";
    int color = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;

    @WidgetNode(id = MultiTextNode.AHE_MULTI_TEXT_NODE)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1292575684") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1292575684", new Object[]{this, obj}) : new MultiTextNode();
        }
    }

    public MultiTextNode() {
        if (DEFAULT_TEXT_SIZE == 0 && AHEngine.p() != null) {
            DEFAULT_TEXT_SIZE = o6.d.c(AHEngine.p(), 12.0f);
        }
        this.fontSize = DEFAULT_TEXT_SIZE;
        this.textStyle = 0;
        this.textOverflow = 0;
        this.textAlign = 0;
        this.numberOfLine = Integer.MAX_VALUE;
        this.maxWidth = Integer.MAX_VALUE;
    }

    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2134832083") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-2134832083", new Object[]{this, obj}) : new MultiTextNode();
    }

    public int getColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1911285079") ? ((Integer) iSurgeon.surgeon$dispatch("1911285079", new Object[]{this})).intValue() : this.color;
    }

    public int getDecorationLine() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-825724878") ? ((Integer) iSurgeon.surgeon$dispatch("-825724878", new Object[]{this})).intValue() : this.textFlags;
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1068701861")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1068701861", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == 17177074245540L) {
            return AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
        }
        if (j == AHEAEPopCountdownViewWidgetNode.DXAEPOPCOUNTDOWNVIEW_FONTSIZE) {
            return DEFAULT_TEXT_SIZE;
        }
        if (j == 4685059187929305417L) {
            return Integer.MAX_VALUE;
        }
        if (j == -7001976782623288795L || j == -1589356413427545047L || j == -435593654112940591L) {
            return 0;
        }
        return super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.getDefaultValueForIntAttr(j);
    }

    public String getDefaultValueForStringAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2021864104")) {
            return (String) iSurgeon.surgeon$dispatch("2021864104", new Object[]{this, Long.valueOf(j)});
        }
        return j == -1608910353835416797L ? "regular" : super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.getDefaultValueForStringAttr(j);
    }

    public String getFontFamily() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1935961488") ? (String) iSurgeon.surgeon$dispatch("1935961488", new Object[]{this}) : this.fontFamily;
    }

    public int getFontSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "614397702") ? ((Integer) iSurgeon.surgeon$dispatch("614397702", new Object[]{this})).intValue() : this.fontSize;
    }

    public int getLineHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "380223067") ? ((Integer) iSurgeon.surgeon$dispatch("380223067", new Object[]{this})).intValue() : this.lineHeight;
    }

    public int getMaxWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1676908532") ? ((Integer) iSurgeon.surgeon$dispatch("1676908532", new Object[]{this})).intValue() : this.maxWidth;
    }

    public int getNumberOfLine() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1317528418") ? ((Integer) iSurgeon.surgeon$dispatch("1317528418", new Object[]{this})).intValue() : this.numberOfLine;
    }

    public int getTextAlign() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-922909246") ? ((Integer) iSurgeon.surgeon$dispatch("-922909246", new Object[]{this})).intValue() : this.textAlign;
    }

    public int getTextOverflow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "477335623") ? ((Integer) iSurgeon.surgeon$dispatch("477335623", new Object[]{this})).intValue() : this.textOverflow;
    }

    public int getTextStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-644583530") ? ((Integer) iSurgeon.surgeon$dispatch("-644583530", new Object[]{this})).intValue() : this.textStyle;
    }

    public boolean isDisableFlatten() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1657908561")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1657908561", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean isOpenNewFastReturnLogic() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1769250415")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1769250415", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824861575")) {
            iSurgeon.surgeon$dispatch("-824861575", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        super.onClone(aHEWidgetNode, z);
        if (aHEWidgetNode instanceof MultiTextNode) {
            MultiTextNode multiTextNode = (MultiTextNode) aHEWidgetNode;
            this.color = multiTextNode.color;
            this.fontSize = multiTextNode.fontSize;
            this.textStyle = multiTextNode.textStyle;
            this.textFlags = multiTextNode.textFlags;
            this.textAlign = multiTextNode.textAlign;
            this.numberOfLine = multiTextNode.numberOfLine;
            this.textOverflow = multiTextNode.textOverflow;
            this.maxWidth = multiTextNode.maxWidth;
            this.lineHeight = multiTextNode.lineHeight;
            this.mTextRender = multiTextNode.mTextRender;
        }
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "623674937") ? (View) iSurgeon.surgeon$dispatch("623674937", new Object[]{this, context}) : new NativeMultiTextView(context);
    }

    @SuppressLint({"DrawAllocation"})
    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1082450118")) {
            iSurgeon.surgeon$dispatch("-1082450118", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        b bVar = new b(this);
        this.mTextRender = bVar;
        Pair<Integer, Integer> pairH = bVar.h(i, i2);
        if (pairH != null) {
            setMeasuredDimension(((Integer) pairH.first).intValue(), ((Integer) pairH.second).intValue());
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-158218527")) {
            iSurgeon.surgeon$dispatch("-158218527", new Object[]{this, context, view});
            return;
        }
        if (view instanceof NativeMultiTextView) {
            ((NativeMultiTextView) view).setMultiTextRender(this.mTextRender);
            b bVar = this.mTextRender;
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1668146264")) {
            iSurgeon.surgeon$dispatch("-1668146264", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == 17177074245540L) {
            this.color = i;
            return;
        }
        if (j == AHEAEPopCountdownViewWidgetNode.DXAEPOPCOUNTDOWNVIEW_FONTSIZE) {
            this.fontSize = i;
            return;
        }
        if (j == 4685059187929305417L || j == 8300877236746263366L) {
            this.numberOfLine = i;
            return;
        }
        if (j == -7001976782623288795L) {
            this.textOverflow = i;
            return;
        }
        if (-1589356413427545047L == j) {
            int i2 = this.textStyle;
            this.textStyle = i > 0 ? i2 | 1 : i2 & (-2);
            return;
        }
        if (j == -435593654112940591L) {
            if (i == 1) {
                this.textStyle |= 2;
                return;
            } else {
                this.textStyle &= -3;
                return;
            }
        }
        if (j == 6086495633913771275L) {
            this.lineHeight = i;
        } else if (j == 5737763104459636409L) {
            this.textAlign = i;
        } else if (5714370984117152103L == j) {
            this.textFlags = i;
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-753494331")) {
            iSurgeon.surgeon$dispatch("-753494331", new Object[]{this, Long.valueOf(j), str});
        } else if (j == -1608910353835416797L) {
            this.fontFamily = str;
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onSetStringAttribute(j, str);
        }
    }
}
