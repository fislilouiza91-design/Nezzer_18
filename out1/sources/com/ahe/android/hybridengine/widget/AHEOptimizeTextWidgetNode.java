package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActivityChooserView;
import com.ahe.android.hybridengine.view.AHENativeTextView;
import com.ahe.android.hybridengine.widget.richtext.AHERichTextWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEOptimizeTextWidgetNode extends AHETextViewWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int UNDEFINED_VALUE = -1;
    private int cacheTextFlag;
    private float cacheTextSize;
    private int cacheTextStyle;
    private AHENativeTextView textView;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1350966217") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1350966217", new Object[]{this, obj}) : new AHEOptimizeTextWidgetNode((Context) obj);
        }
    }

    public AHEOptimizeTextWidgetNode(Context context) {
        super(context);
        this.cacheTextFlag = -1;
        this.cacheTextStyle = -1;
        this.cacheTextSize = -1.0f;
    }

    @Override // com.ahe.android.hybridengine.widget.AHETextViewWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1560094414") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1560094414", new Object[]{this, obj}) : new AHEOptimizeTextWidgetNode((Context) obj);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void layoutWithOptimize(int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-664689697")) {
            iSurgeon.surgeon$dispatch("-664689697", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            this.textView.layout(i10, i11, i12, i13);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void measureWithOptimize(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-556441283")) {
            iSurgeon.surgeon$dispatch("-556441283", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        if (TextUtils.isEmpty(getText()) && getLayoutHeight() == -2) {
            this.textView.measure(i10, View.MeasureSpec.makeMeasureSpec(0, 1073741824));
        } else {
            this.textView.measure(i10, i11);
        }
        setMeasuredDimension(this.textView.getMeasuredWidthAndState(), this.textView.getMeasuredHeightAndState());
    }

    @Override // com.ahe.android.hybridengine.widget.AHETextViewWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "850852478")) {
            return (View) iSurgeon.surgeon$dispatch("850852478", new Object[]{this, context});
        }
        AHENativeTextView aHENativeTextView = new AHENativeTextView(context);
        aHENativeTextView.setTextColor(getTextColor());
        aHENativeTextView.setTextSize(0, getTextSize());
        setNativeMaxLines(aHENativeTextView, getMaxLines());
        setNativeTextGravity(aHENativeTextView, getTextGravity());
        this.textView = aHENativeTextView;
        return aHENativeTextView;
    }

    @Override // com.ahe.android.hybridengine.widget.AHETextViewWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1705649348")) {
            iSurgeon.surgeon$dispatch("-1705649348", new Object[]{this, context, view});
            return;
        }
        int i10 = this.cacheTextFlag;
        if (i10 == -1 || i10 != getTextFlags()) {
            this.cacheTextFlag = getTextFlags();
            setNativeTextFlags(this.textView, getTextFlags());
        }
        int i11 = this.cacheTextStyle;
        if (i11 == -1 || i11 != getTextStyle()) {
            this.cacheTextStyle = getTextStyle();
            setNativeTextStyle(this.textView, getTextStyle());
        }
        if (this.cacheTextSize == -1.0f || this.cacheTextStyle != getTextSize()) {
            this.cacheTextSize = getTextSize();
            this.textView.setTextSize(0, getTextSize());
        }
        setNativeText(this.textView, getText());
        setAutoSizeTextTypeUniformWithConfiguration(this.textView, isAutoSizeMinTextSize(), isAutoSizeMaxTextSize());
    }

    @Override // com.ahe.android.hybridengine.widget.AHETextViewWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-546845075")) {
            iSurgeon.surgeon$dispatch("-546845075", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (5737767606580872653L == j10 || 17177074245540L == j10) {
            setTextColor(i10);
            this.textView.setTextColor(i10);
            return;
        }
        if (AHERichTextWidgetNode.DXRICHTEXT_TEXTGRAVITY == j10 || 5737763104459636409L == j10) {
            setTextGravity(i10);
            this.textView.setGravity(i10);
            return;
        }
        if (-7001976782623288795L == j10) {
            setLineBreakMode(i10 == 1 ? 3 : 0);
            setNativeEllipsize(this.textView, getLineBreakMode());
            return;
        }
        if (4685059187929305417L == j10) {
            if (i10 <= 0) {
                i10 = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
            }
            setMaxLines(i10);
            this.textView.setMaxLines(i10);
            return;
        }
        if (AHERichTextWidgetNode.DXRICHTEXT_MAXWIDTH == j10) {
            if (i10 <= 0) {
                i10 = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
            }
            setMaxWidth(i10);
            this.textView.setMaxWidth(i10);
            return;
        }
        if (AHERichTextWidgetNode.DXRICHTEXT_LINEBREAKMODE != j10) {
            super.onSetIntAttribute(j10, i10);
        } else {
            setLineBreakMode(i10);
            setNativeEllipsize(this.textView, getLineBreakMode());
        }
    }
}
