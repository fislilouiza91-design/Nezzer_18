package com.aliexpress.component.ahe.view.ai;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import bc0.l;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import o6.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAIRatingWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_AI_RATING_COUNT = 17177093853678L;
    public static final long AHE_AI_RATING_EMPTY_STYLE_COLOR = -6676229017523215922L;
    public static final long AHE_AI_RATING_EMPTY_STYLE_OPACITY = 8144440260152836522L;
    public static final long AHE_AI_RATING_FILLED_STYLE_COLOR = 2163249086906401296L;
    public static final long AHE_AI_RATING_FILLED_STYLE_OPACITY = 17853017692317676L;
    public static final long AHE_AI_RATING_NODE = 7742209303968555L;
    public static final long AHE_AI_RATING_SIZE = 37893972655L;
    public static final long AHE_AI_RATING_VALUE = 19904500975458L;
    public static final int DEFAULT_COUNT = 5;
    public static final int DEFAULT_EMPTY_COLOR = -2039584;
    public static final int DEFAULT_FILLED_COLOR = -16777216;
    public static final float DEFAULT_OPACITY = 1.0f;
    public static int DEFAULT_STAR_SIZE;
    public static final float DEFAULT_VALUE = 0.0f;
    int count;
    int emptyStyleColor;
    float emptyStyleOpacity;
    int filledStyleColor;
    float filledStyleOpacity;
    int size;
    float value;

    @WidgetNode(id = AHEAIRatingWidgetNode.AHE_AI_RATING_NODE)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1587494509") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1587494509", new Object[]{this, obj}) : new AHEAIRatingWidgetNode();
        }
    }

    public AHEAIRatingWidgetNode() {
        if (DEFAULT_STAR_SIZE == 0 && AHEngine.p() != null) {
            DEFAULT_STAR_SIZE = d.c(AHEngine.p(), 32.0f);
        }
        this.count = 5;
        this.value = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        this.size = DEFAULT_STAR_SIZE;
        this.emptyStyleColor = DEFAULT_EMPTY_COLOR;
        this.emptyStyleOpacity = 1.0f;
        this.filledStyleColor = DEFAULT_FILLED_COLOR;
        this.filledStyleOpacity = 1.0f;
    }

    private int calculateFillPercentage(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "516410903")) {
            return ((Integer) iSurgeon.surgeon$dispatch("516410903", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        float f = this.value - i;
        if (f <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
            return 0;
        }
        if (f >= 1.0f) {
            return 100;
        }
        return Math.round(f * 100.0f);
    }

    private AEIconFontView createIconFontView(Context context, int i, float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2086750406")) {
            return (AEIconFontView) iSurgeon.surgeon$dispatch("-2086750406", new Object[]{this, context, Integer.valueOf(i), Float.valueOf(f)});
        }
        AEIconFontView aEIconFontView = new AEIconFontView(context);
        int i2 = this.size;
        if (i2 <= 0) {
            i2 = DEFAULT_STAR_SIZE;
        }
        aEIconFontView.setLayoutParams(new FrameLayout.LayoutParams(i2, i2));
        aEIconFontView.setIncludeFontPadding(false);
        aEIconFontView.setGravity(17);
        aEIconFontView.setTextColor(i);
        aEIconFontView.setTextSize(0, i2);
        aEIconFontView.setAlpha(f);
        int iC = l.c(context, "icon_icRatingStar");
        if (iC != 0) {
            aEIconFontView.setText(iC);
        }
        return aEIconFontView;
    }

    private View createStarView(Context context, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-519307950")) {
            return (View) iSurgeon.surgeon$dispatch("-519307950", new Object[]{this, context, Integer.valueOf(i)});
        }
        int iCalculateFillPercentage = calculateFillPercentage(i);
        FrameLayout frameLayout = new FrameLayout(context);
        int i2 = this.size;
        if (i2 <= 0) {
            i2 = DEFAULT_STAR_SIZE;
        }
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(i2, i2));
        frameLayout.addView(createIconFontView(context, this.emptyStyleColor, this.emptyStyleOpacity));
        if (iCalculateFillPercentage > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setLayoutParams(new FrameLayout.LayoutParams((iCalculateFillPercentage * i2) / 100, i2));
            frameLayout2.setClipChildren(true);
            frameLayout2.addView(createIconFontView(context, this.filledStyleColor, this.filledStyleOpacity));
            frameLayout.addView(frameLayout2);
        }
        return frameLayout;
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1118494678") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1118494678", new Object[]{this, obj}) : new AHEAIRatingWidgetNode();
    }

    public double getDefaultValueForDoubleAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1974969905")) {
            return ((Double) iSurgeon.surgeon$dispatch("-1974969905", new Object[]{this, Long.valueOf(j)})).doubleValue();
        }
        if (j == AHE_AI_RATING_VALUE) {
            return 0.0d;
        }
        if (j == AHE_AI_RATING_EMPTY_STYLE_OPACITY || j == AHE_AI_RATING_FILLED_STYLE_OPACITY) {
            return 1.0d;
        }
        return super.getDefaultValueForDoubleAttr(j);
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1896411858")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1896411858", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == AHE_AI_RATING_COUNT) {
            return 5;
        }
        if (j == 37893972655L) {
            return DEFAULT_STAR_SIZE;
        }
        if (j == AHE_AI_RATING_EMPTY_STYLE_COLOR) {
            return DEFAULT_EMPTY_COLOR;
        }
        return j == AHE_AI_RATING_FILLED_STYLE_COLOR ? DEFAULT_FILLED_COLOR : super.getDefaultValueForIntAttr(j);
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-322233374")) {
            iSurgeon.surgeon$dispatch("-322233374", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        super.onClone(aHEWidgetNode, z);
        if (aHEWidgetNode instanceof AHEAIRatingWidgetNode) {
            AHEAIRatingWidgetNode aHEAIRatingWidgetNode = (AHEAIRatingWidgetNode) aHEWidgetNode;
            this.count = aHEAIRatingWidgetNode.count;
            this.value = aHEAIRatingWidgetNode.value;
            this.size = aHEAIRatingWidgetNode.size;
            this.emptyStyleColor = aHEAIRatingWidgetNode.emptyStyleColor;
            this.emptyStyleOpacity = aHEAIRatingWidgetNode.emptyStyleOpacity;
            this.filledStyleColor = aHEAIRatingWidgetNode.filledStyleColor;
            this.filledStyleOpacity = aHEAIRatingWidgetNode.filledStyleOpacity;
        }
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "966009378")) {
            return (View) iSurgeon.surgeon$dispatch("966009378", new Object[]{this, context});
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        return linearLayout;
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-807504733")) {
            iSurgeon.surgeon$dispatch("-807504733", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == 1073741824 && mode2 == 1073741824) {
            setMeasuredDimension(i, i2);
            return;
        }
        int size = this.size;
        if (size <= 0) {
            size = DEFAULT_STAR_SIZE;
        }
        int size2 = mode == 1073741824 ? View.MeasureSpec.getSize(i) : this.count * size;
        if (mode2 == 1073741824) {
            size = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size2, size);
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1864214552")) {
            iSurgeon.surgeon$dispatch("1864214552", new Object[]{this, context, view});
            return;
        }
        if (view == null || !(view instanceof LinearLayout)) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) view;
        linearLayout.removeAllViews();
        for (int i = 0; i < this.count; i++) {
            linearLayout.addView(createStarView(context, i));
        }
    }

    public void onSetDoubleAttribute(long j, double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "672054426")) {
            iSurgeon.surgeon$dispatch("672054426", new Object[]{this, Long.valueOf(j), Double.valueOf(d)});
            return;
        }
        if (j == AHE_AI_RATING_VALUE) {
            this.value = (float) d;
            return;
        }
        if (j == AHE_AI_RATING_EMPTY_STYLE_OPACITY) {
            this.emptyStyleOpacity = (float) d;
        } else if (j == AHE_AI_RATING_FILLED_STYLE_OPACITY) {
            this.filledStyleOpacity = (float) d;
        } else {
            super.onSetDoubleAttribute(j, d);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "585234449")) {
            iSurgeon.surgeon$dispatch("585234449", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == AHE_AI_RATING_COUNT) {
            this.count = i;
            return;
        }
        if (j == 37893972655L) {
            this.size = i;
            return;
        }
        if (j == AHE_AI_RATING_EMPTY_STYLE_COLOR) {
            this.emptyStyleColor = i;
        } else if (j == AHE_AI_RATING_FILLED_STYLE_COLOR) {
            this.filledStyleColor = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }
}
