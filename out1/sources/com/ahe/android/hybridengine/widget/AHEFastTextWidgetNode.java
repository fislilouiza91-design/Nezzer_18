package com.ahe.android.hybridengine.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActivityChooserView;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.view.AHENativeFastText;
import com.ahe.android.hybridengine.widget.richtext.AHERichTextWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHETextSpanWidgetNode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEFastTextWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static int DEFAULT_MAX_LINE = 1;
    public static final int DEFAULT_TEXT_COLOR = -16777216;
    public static int DEFAULT_TEXT_SIZE;
    public static final CharSequence ELLIPSIS_TEXT = "…";
    Layout.Alignment alignment;
    int beforeEllipsizeLineCount;
    TextUtils.TruncateAt ellipsize;
    int lineBreakMode;
    int maxLine;
    int maxWidth;
    int realPaddingBottom;
    int realPaddingTop;
    StaticLayout staticLayout;
    int textFlags;
    int textGravity;
    protected TextPaint textPaint;
    float textSize;
    int textStyle;
    float translateY;
    CharSequence showText = CodeInputView.EMPTY_TEXT;
    private boolean enableTextSizeStrategy = true;
    int lineHeight = -1;
    int lineSpacing = -1;
    CharSequence text = CodeInputView.EMPTY_TEXT;
    int textColor = -16777216;

    @WidgetNode(id = 6637736565700605658L)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1854523848") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1854523848", new Object[]{this, obj}) : new AHEFastTextWidgetNode();
        }
    }

    public AHEFastTextWidgetNode() {
        if (DEFAULT_TEXT_SIZE == 0 && AHEngine.p() != null) {
            DEFAULT_TEXT_SIZE = o6.d.c(AHEngine.p(), 12.0f);
        }
        this.textSize = DEFAULT_TEXT_SIZE;
        this.textStyle = 0;
        this.lineBreakMode = -1;
        this.textGravity = 0;
        this.maxLine = DEFAULT_MAX_LINE;
        this.maxWidth = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
    }

    private void calculateEllipsizeText() {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-281331303")) {
            iSurgeon.surgeon$dispatch("-281331303", new Object[]{this});
            return;
        }
        int lineEnd = this.staticLayout.getLineEnd(this.maxLine - 1);
        try {
            if (lineEnd <= 0) {
                this.showText = CodeInputView.EMPTY_TEXT;
                return;
            }
            if (this.ellipsize != null && this.text.length() != 1) {
                TextPaint textPaint = this.textPaint;
                CharSequence charSequence = ELLIPSIS_TEXT;
                float width = this.staticLayout.getWidth() - textPaint.measureText(charSequence, 0, charSequence.length());
                int lineStart = this.staticLayout.getLineStart(this.maxLine - 1);
                TextUtils.TruncateAt truncateAt = this.ellipsize;
                if (truncateAt == TextUtils.TruncateAt.END) {
                    int i11 = lineEnd - 1;
                    while (i11 >= lineStart) {
                        CharSequence charSequenceSubSequence = this.text.subSequence(lineStart, i11);
                        if (this.textPaint.measureText(charSequenceSubSequence, 0, charSequenceSubSequence.length()) < width) {
                            this.showText = this.text.subSequence(0, i11).toString() + ((Object) ELLIPSIS_TEXT);
                            return;
                        }
                        i11--;
                    }
                    i11 = 0;
                    this.showText = this.text.subSequence(0, i11).toString() + ((Object) ELLIPSIS_TEXT);
                    return;
                }
                if (truncateAt == TextUtils.TruncateAt.START && this.maxLine == 1) {
                    int length = this.text.length();
                    for (int i12 = length - 1; i12 >= 0; i12--) {
                        if (this.textPaint.measureText(this.text, i12, length) > width) {
                            i10 = i12 + 1;
                            this.showText = ((Object) ELLIPSIS_TEXT) + this.text.subSequence(i10, length).toString();
                            return;
                        }
                    }
                    i10 = 0;
                    this.showText = ((Object) ELLIPSIS_TEXT) + this.text.subSequence(i10, length).toString();
                    return;
                }
                if (truncateAt == TextUtils.TruncateAt.MIDDLE && this.maxLine == 1) {
                    int length2 = this.text.length();
                    float f10 = 0.0f;
                    int i13 = length2;
                    float f11 = 0.0f;
                    boolean z10 = true;
                    int i14 = 0;
                    for (int i15 = 0; i15 < length2; i15++) {
                        if (z10) {
                            int i16 = i14 + 1;
                            float fMeasureText = this.textPaint.measureText(this.text, 0, i16);
                            if (fMeasureText + f11 > width) {
                                break;
                            }
                            i14 = i16;
                            f10 = fMeasureText;
                            z10 = false;
                        } else {
                            int i17 = i13 - 1;
                            float fMeasureText2 = this.textPaint.measureText(this.text, i17, length2);
                            if (f10 + fMeasureText2 > width) {
                                break;
                            }
                            i13 = i17;
                            f11 = fMeasureText2;
                            z10 = true;
                        }
                    }
                    this.showText = this.text.subSequence(0, i14).toString() + ((Object) ELLIPSIS_TEXT) + ((Object) this.text.subSequence(i13, length2));
                    return;
                }
                return;
            }
            this.showText = this.text.subSequence(0, lineEnd);
        } catch (Exception e10) {
            this.showText = this.text.subSequence(0, lineEnd);
            if (getAHERuntimeContext() == null || TextUtils.isEmpty(getAHERuntimeContext().m())) {
                com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("AHE");
                hVar.f5156c.add(new com.ahe.android.hybridengine.h.a("Pipeline_Detail", "Pipeline_Detail_PerformMeasure", 80005));
                AHEAppMonitor.h(hVar);
            } else {
                com.ahe.android.hybridengine.h hVarF = getAHERuntimeContext().f();
                hVarF.f5155b = getAHERuntimeContext().k();
                hVarF.f5156c.add(new com.ahe.android.hybridengine.h.a("Pipeline_Detail", "Pipeline_Detail_PerformMeasure", 80005));
            }
            if (AHEngine.y()) {
                e10.printStackTrace();
            }
        }
    }

    private StaticLayout makeNewLayout(int i10, CharSequence charSequence) {
        boolean z10;
        boolean z11 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1732481725")) {
            return (StaticLayout) iSurgeon.surgeon$dispatch("1732481725", new Object[]{this, Integer.valueOf(i10), charSequence});
        }
        boolean z12 = this.lineSpacing >= 0;
        float textSize = getTextSize();
        float fDescent = this.textPaint.descent() - this.textPaint.ascent();
        boolean z13 = ((float) this.lineHeight) >= fDescent;
        this.realPaddingTop = getPaddingTop();
        this.realPaddingBottom = getPaddingBottom();
        float fMax = 0.0f;
        if (z12 && !z13) {
            fMax = Math.max(this.lineSpacing - (fDescent - textSize), 0.0f);
            z11 = false;
        }
        if (z13) {
            float f10 = fDescent - textSize;
            int i11 = this.lineHeight;
            int i12 = (int) (((i11 - fDescent) - f10) / 2.0f);
            int i13 = (int) (((i11 - fDescent) + f10) / 2.0f);
            int iMax = Math.max(i12, 0);
            int iMax2 = Math.max(i13, 0);
            this.realPaddingTop = getPaddingTop() + iMax;
            this.realPaddingBottom = getPaddingBottom() + iMax2;
            if (z12) {
                iMax += iMax2;
                iMax2 = this.lineSpacing;
            }
            fMax = iMax + iMax2;
            z10 = false;
        } else {
            z10 = z11;
        }
        return new StaticLayout(charSequence, this.textPaint, i10, this.alignment, 1.0f, fMax, z10);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "431486513") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("431486513", new Object[]{this, obj}) : new AHEFastTextWidgetNode();
    }

    public float calculateTranslateY(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1905085785")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1905085785", new Object[]{this, Integer.valueOf(i10)})).floatValue();
        }
        int height = this.staticLayout.getHeight();
        int measuredHeight = (getMeasuredHeight() - this.realPaddingTop) - this.realPaddingBottom;
        if (height >= measuredHeight || i10 != 1073741824) {
            return 0.0f;
        }
        return (measuredHeight - height) >> 1;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762312625")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("762312625", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (!(aHEWidgetNode instanceof AHEFastTextWidgetNode)) {
            return true;
        }
        AHEFastTextWidgetNode aHEFastTextWidgetNode = (AHEFastTextWidgetNode) aHEWidgetNode;
        return (!basePropertyChanged(aHEWidgetNode) && isSameText(aHEFastTextWidgetNode.text, this.text) && aHEFastTextWidgetNode.textStyle == this.textStyle && aHEFastTextWidgetNode.textSize == this.textSize && aHEFastTextWidgetNode.textColor == this.textColor && aHEFastTextWidgetNode.maxLine == this.maxLine && aHEFastTextWidgetNode.lineBreakMode == this.lineBreakMode && aHEFastTextWidgetNode.textGravity == this.textGravity && aHEFastTextWidgetNode.textFlags == this.textFlags) ? false : true;
    }

    public Layout.Alignment getAlignment(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1386806391")) {
            return (Layout.Alignment) iSurgeon.surgeon$dispatch("-1386806391", new Object[]{this, Integer.valueOf(i10)});
        }
        if (getDirection() == 1) {
            if (i10 == 0) {
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            if (i10 != 1) {
                return i10 != 2 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
            }
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (i10 == 0) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        if (i10 != 1) {
            return i10 != 2 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    public int getBeforeEllipsizeLineCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-251978611") ? ((Integer) iSurgeon.surgeon$dispatch("-251978611", new Object[]{this})).intValue() : this.beforeEllipsizeLineCount;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "826320343")) {
            return ((Integer) iSurgeon.surgeon$dispatch("826320343", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (j10 == 5737767606580872653L || j10 == 17177074245540L) {
            return -16777216;
        }
        if (j10 == 6751005219504497256L || j10 == 2639694846181456986L) {
            return DEFAULT_TEXT_SIZE;
        }
        if (j10 == 4685059187929305417L) {
            return DEFAULT_MAX_LINE;
        }
        if (j10 == AHERichTextWidgetNode.DXRICHTEXT_LINESPACING || j10 == AHERichTextWidgetNode.DXRICHTEXT_LINEHEIGHT) {
            return -1;
        }
        if (j10 == 4822617398935994384L) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j10);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public String getDefaultValueForStringAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1841112284")) {
            return (String) iSurgeon.surgeon$dispatch("-1841112284", new Object[]{this, Long.valueOf(j10)});
        }
        return j10 == AHETextSpanWidgetNode.DXTEXTSPAN_TEXT ? CodeInputView.EMPTY_TEXT : super.getDefaultValueForStringAttr(j10);
    }

    public TextUtils.TruncateAt getEllipsize(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1000201859")) {
            return (TextUtils.TruncateAt) iSurgeon.surgeon$dispatch("1000201859", new Object[]{this, Integer.valueOf(i10)});
        }
        if (i10 == 1) {
            return TextUtils.TruncateAt.START;
        }
        if (i10 == 2) {
            return TextUtils.TruncateAt.MIDDLE;
        }
        if (i10 != 3) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    public int getLineBreakMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1227656536") ? ((Integer) iSurgeon.surgeon$dispatch("-1227656536", new Object[]{this})).intValue() : this.lineBreakMode;
    }

    public int getMaxLines() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-21538529") ? ((Integer) iSurgeon.surgeon$dispatch("-21538529", new Object[]{this})).intValue() : this.maxLine;
    }

    public int getMaxWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1696739576") ? ((Integer) iSurgeon.surgeon$dispatch("1696739576", new Object[]{this})).intValue() : this.maxWidth;
    }

    public StaticLayout getStaticLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2099387814") ? (StaticLayout) iSurgeon.surgeon$dispatch("2099387814", new Object[]{this}) : this.staticLayout;
    }

    public CharSequence getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1397249728") ? (CharSequence) iSurgeon.surgeon$dispatch("1397249728", new Object[]{this}) : this.text;
    }

    public int getTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1638412320") ? ((Integer) iSurgeon.surgeon$dispatch("1638412320", new Object[]{this})).intValue() : this.textColor;
    }

    public int getTextGravity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "384151189") ? ((Integer) iSurgeon.surgeon$dispatch("384151189", new Object[]{this})).intValue() : this.textGravity;
    }

    public float getTextSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1977794199") ? ((Float) iSurgeon.surgeon$dispatch("-1977794199", new Object[]{this})).floatValue() : this.textSize;
    }

    public int getTextStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-29821166") ? ((Integer) iSurgeon.surgeon$dispatch("-29821166", new Object[]{this})).intValue() : this.textStyle;
    }

    public Typeface getTypeface(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1838626857")) {
            return (Typeface) iSurgeon.surgeon$dispatch("1838626857", new Object[]{this, Integer.valueOf(i10)});
        }
        if (i10 == 0) {
            return Typeface.defaultFromStyle(0);
        }
        if (i10 == 1) {
            return Typeface.defaultFromStyle(1);
        }
        if (i10 != 2) {
            return i10 != 3 ? Typeface.defaultFromStyle(0) : Typeface.defaultFromStyle(3);
        }
        return Typeface.defaultFromStyle(2);
    }

    public void initText() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "736382000")) {
            iSurgeon.surgeon$dispatch("736382000", new Object[]{this});
            return;
        }
        if (this.textPaint == null) {
            this.textPaint = new TextPaint();
        }
        this.textPaint.setAntiAlias(true);
        this.textPaint.setTextSize(this.textSize);
        this.textPaint.setColor(tryFetchDarkModeColor("textColor", 0, this.textColor));
        this.textPaint.setTypeface(getTypeface(this.textStyle));
        int i10 = this.textFlags;
        if (i10 > 0) {
            this.textPaint.setFlags(i10);
        }
        this.ellipsize = getEllipsize(this.lineBreakMode);
        this.alignment = getAlignment(this.textGravity);
        if (this.accessibilityText == null) {
            setAccessibilityText(this.text.toString());
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1221288579")) {
            iSurgeon.surgeon$dispatch("-1221288579", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        if (aHEWidgetNode instanceof AHEFastTextWidgetNode) {
            AHEFastTextWidgetNode aHEFastTextWidgetNode = (AHEFastTextWidgetNode) aHEWidgetNode;
            this.textStyle = aHEFastTextWidgetNode.textStyle;
            this.textGravity = aHEFastTextWidgetNode.textGravity;
            this.maxLine = aHEFastTextWidgetNode.maxLine;
            this.lineBreakMode = aHEFastTextWidgetNode.lineBreakMode;
            this.maxWidth = aHEFastTextWidgetNode.maxWidth;
            this.text = aHEFastTextWidgetNode.text;
            this.textColor = aHEFastTextWidgetNode.textColor;
            this.textSize = aHEFastTextWidgetNode.textSize;
            this.textFlags = aHEFastTextWidgetNode.textFlags;
            this.showText = aHEFastTextWidgetNode.showText;
            this.textPaint = aHEFastTextWidgetNode.textPaint;
            this.staticLayout = aHEFastTextWidgetNode.staticLayout;
            this.ellipsize = aHEFastTextWidgetNode.ellipsize;
            this.translateY = aHEFastTextWidgetNode.translateY;
            this.alignment = aHEFastTextWidgetNode.alignment;
            this.lineHeight = aHEFastTextWidgetNode.lineHeight;
            this.lineSpacing = aHEFastTextWidgetNode.lineSpacing;
            this.realPaddingTop = aHEFastTextWidgetNode.realPaddingTop;
            this.realPaddingBottom = aHEFastTextWidgetNode.realPaddingBottom;
            this.beforeEllipsizeLineCount = aHEFastTextWidgetNode.beforeEllipsizeLineCount;
            this.enableTextSizeStrategy = aHEFastTextWidgetNode.enableTextSizeStrategy;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "404531517") ? (View) iSurgeon.surgeon$dispatch("404531517", new Object[]{this, context}) : new AHENativeFastText(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onEndParser() {
        AHERuntimeContext aHERuntimeContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1415713954")) {
            iSurgeon.surgeon$dispatch("1415713954", new Object[]{this});
        } else if (this.enableTextSizeStrategy && (aHERuntimeContext = this.AHERuntimeContext) != null && aHERuntimeContext.v().d().v()) {
            this.textSize = com.ahe.android.hybridengine.e.a(this.AHERuntimeContext, this.textSize);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    @SuppressLint({"WrongCall"})
    public void onMeasure(int i10, int i11) {
        int iMin;
        int iMin2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1062619074")) {
            iSurgeon.surgeon$dispatch("-1062619074", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        this.showText = this.text;
        initText();
        if (View.MeasureSpec.getMode(i10) == 1073741824) {
            iMin = View.MeasureSpec.getSize(i10);
            this.staticLayout = makeNewLayout((iMin - getPaddingLeft()) - getPaddingRight(), this.showText);
        } else {
            iMin = Math.min(Math.min(getPaddingRight() + getPaddingLeft() + ((int) this.textPaint.measureText(this.text.toString())), View.MeasureSpec.getSize(i10)), this.maxWidth);
            this.staticLayout = makeNewLayout((iMin - getPaddingLeft()) - getPaddingRight(), this.text);
        }
        int i12 = this.maxLine;
        if (i12 <= 0 || i12 >= this.staticLayout.getLineCount()) {
            this.showText = this.text;
        } else {
            this.beforeEllipsizeLineCount = this.staticLayout.getLineCount();
            calculateEllipsizeText();
            this.staticLayout = makeNewLayout((iMin - getPaddingLeft()) - getPaddingRight(), this.showText);
        }
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 1073741824) {
            iMin2 = size;
        } else if (!TextUtils.isEmpty(this.text) || this.layoutHeight != -2) {
            int height = this.staticLayout.getHeight() + this.realPaddingBottom + this.realPaddingTop;
            int i13 = this.maxLine;
            if (i13 > 0 && i13 < this.staticLayout.getLineCount()) {
                height = this.staticLayout.getLineTop(this.maxLine);
            }
            iMin2 = Math.min(height, size);
        }
        setMeasuredDimension(iMin, iMin2);
        this.translateY = calculateTranslateY(mode);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1638270045")) {
            iSurgeon.surgeon$dispatch("1638270045", new Object[]{this, context, view});
            return;
        }
        if (view == null || !(view instanceof AHENativeFastText)) {
            return;
        }
        AHENativeFastText aHENativeFastText = (AHENativeFastText) view;
        StaticLayout staticLayout = this.staticLayout;
        if (staticLayout != null) {
            aHENativeFastText.setStaticLayout(staticLayout);
        }
        aHENativeFastText.setTranslateY(this.translateY + this.realPaddingTop);
        aHENativeFastText.setTranslateX(getPaddingLeft());
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-953585492")) {
            iSurgeon.surgeon$dispatch("-953585492", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (5737767606580872653L == j10) {
            this.textColor = i10;
            return;
        }
        if (AHERichTextWidgetNode.DXRICHTEXT_TEXTGRAVITY == j10) {
            this.textGravity = i10;
            return;
        }
        if (4685059187929305417L == j10) {
            if (i10 > 0) {
                this.maxLine = i10;
                return;
            } else {
                this.maxLine = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
                return;
            }
        }
        if (AHERichTextWidgetNode.DXRICHTEXT_MAXWIDTH == j10) {
            if (i10 > 0) {
                this.maxWidth = i10;
                return;
            } else {
                this.maxWidth = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
                return;
            }
        }
        if (AHERichTextWidgetNode.DXRICHTEXT_LINEBREAKMODE == j10) {
            this.lineBreakMode = i10;
            return;
        }
        if (6751005219504497256L == j10) {
            if (i10 > 0) {
                this.textSize = i10;
                return;
            } else {
                this.textSize = DEFAULT_TEXT_SIZE;
                return;
            }
        }
        if (9423384817756195L == j10) {
            int i11 = this.textStyle;
            this.textStyle = i10 > 0 ? i11 | 1 : i11 & (-2);
            return;
        }
        if (3527554185889034042L == j10) {
            int i12 = this.textStyle;
            this.textStyle = i10 > 0 ? i12 | 2 : i12 & (-3);
            return;
        }
        if (-1740854880214056386L == j10) {
            int i13 = this.textFlags;
            this.textFlags = i10 > 0 ? i13 | 17 : i13 & (-18);
            return;
        }
        if (-8089424158689439347L == j10) {
            int i14 = this.textFlags;
            this.textFlags = i10 > 0 ? i14 | 9 : i14 & (-10);
        } else {
            if (AHERichTextWidgetNode.DXRICHTEXT_LINEHEIGHT == j10) {
                this.lineHeight = i10;
                return;
            }
            if (AHERichTextWidgetNode.DXRICHTEXT_LINESPACING == j10) {
                this.lineSpacing = i10;
            } else if (4822617398935994384L == j10) {
                this.enableTextSizeStrategy = i10 != 0;
            } else {
                super.onSetIntAttribute(j10, i10);
            }
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-938130999")) {
            iSurgeon.surgeon$dispatch("-938130999", new Object[]{this, Long.valueOf(j10), str});
        } else if (AHETextSpanWidgetNode.DXTEXTSPAN_TEXT == j10) {
            this.text = str;
        } else {
            super.onSetStringAttribute(j10, str);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void setAccessibility(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "424388369")) {
            iSurgeon.surgeon$dispatch("424388369", new Object[]{this, view});
            return;
        }
        String str = this.accessibilityText;
        if (str != null) {
            view.setContentDescription(str);
        }
        int i10 = this.accessibility;
        if (i10 == 3) {
            return;
        }
        if (i10 == 1 || i10 == -1) {
            view.setImportantForAccessibility(1);
            view.setFocusable(true);
        } else if (i10 == 2) {
            view.setImportantForAccessibility(4);
        } else {
            view.setImportantForAccessibility(2);
        }
    }

    public void setLineBreakMode(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-13540510")) {
            iSurgeon.surgeon$dispatch("-13540510", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.lineBreakMode = i10;
        }
    }

    public void setMaxLines(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "243087971")) {
            iSurgeon.surgeon$dispatch("243087971", new Object[]{this, Integer.valueOf(i10)});
        } else if (i10 > 0) {
            this.maxLine = i10;
        } else {
            this.maxLine = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }
    }

    public void setMaxWidth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1970101674")) {
            iSurgeon.surgeon$dispatch("1970101674", new Object[]{this, Integer.valueOf(i10)});
        } else if (i10 > 0) {
            this.maxWidth = i10;
        } else {
            this.maxWidth = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }
    }

    public void setText(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1457244114")) {
            iSurgeon.surgeon$dispatch("1457244114", new Object[]{this, charSequence});
        } else {
            this.text = charSequence;
        }
    }

    public void setTextColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1714728682")) {
            iSurgeon.surgeon$dispatch("1714728682", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.textColor = i10;
        }
    }

    public void setTextGravity(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-56151531")) {
            iSurgeon.surgeon$dispatch("-56151531", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.textGravity = i10;
        }
    }

    public void setTextSize(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-271298445")) {
            iSurgeon.surgeon$dispatch("-271298445", new Object[]{this, Float.valueOf(f10)});
        } else if (f10 > 0.0f) {
            this.textSize = f10;
        } else {
            this.textSize = DEFAULT_TEXT_SIZE;
        }
    }

    public void setTextStyle(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1539098168")) {
            iSurgeon.surgeon$dispatch("1539098168", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.textStyle = i10;
        }
    }
}
