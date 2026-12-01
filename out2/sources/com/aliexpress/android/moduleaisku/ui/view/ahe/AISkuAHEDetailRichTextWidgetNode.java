package com.aliexpress.android.moduleaisku.ui.view.ahe;

import ah.s;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.TextView;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.felin.optional.draweetext.DraweeTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaisku.ui.component.b;
import com.aliexpress.android.moduleaisku.util.v;
import com.taobao.tao.log.TLog;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import v7.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuAHEDetailRichTextWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXDETAILRICHTEXT_AUTOSIZE = 1174195049226651996L;
    public static final long DXDETAILRICHTEXT_DETAILRICHTEXT = 2414721069469356428L;
    public static final long DXDETAILRICHTEXT_ISTRUNCATINGTAIL = 935765202093503637L;
    public static final long DXDETAILRICHTEXT_MAXLINES = 4685059187929305417L;
    public static final long DXDETAILRICHTEXT_MAXWIDTH = 4685059378591825230L;
    public static final long DXDETAILRICHTEXT_NEEDIMGOFFSET = -5420675076069552083L;
    public static final long DXDETAILRICHTEXT_TEXT = 38178040921L;
    public static final long DXDETAILRICHTEXT_TEXTCOLOR = 5737767606580872653L;
    public static final long DXDETAILRICHTEXT_TEXTSIZE = 6751005219504497256L;
    private String autoSize;
    private String maxLines;
    private int maxWidth;
    private String text;
    private String textColor;
    private int textSize;
    private String isTruncatingTail = "false";
    private String needImgOffset = "false";

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-180932052") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-180932052", new Object[]{this, obj}) : new AISkuAHEDetailRichTextWidgetNode();
        }
    }

    private boolean isForPromotionBanner() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "97258077")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("97258077", new Object[]{this})).booleanValue();
        }
        return "true".equals(this.autoSize) && this.maxWidth > 0 && !TextUtils.isEmpty(this.maxLines);
    }

    private void makeImageSpan(SpannableStringBuilder spannableStringBuilder, ImageSpan imageSpan, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "702291667")) {
            iSurgeon.surgeon$dispatch("702291667", new Object[]{this, spannableStringBuilder, imageSpan, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            spannableStringBuilder.setSpan(new b(imageSpan.getSource(), i, i2), spannableStringBuilder.getSpanStart(imageSpan), spannableStringBuilder.getSpanEnd(imageSpan), spannableStringBuilder.getSpanFlags(imageSpan));
            spannableStringBuilder.removeSpan(imageSpan);
        }
    }

    private int measureTextViewHeight(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "453396701")) {
            return ((Integer) iSurgeon.surgeon$dispatch("453396701", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        DraweeTextView draweeTextView = new DraweeTextView(getAHERuntimeContext().q());
        try {
            Context contextQ = getAHERuntimeContext().q();
            a.c.getClass();
            if (a.a.c(contextQ) != null) {
                draweeTextView.getPaint().setTypeface(a.a.b(0, getAHERuntimeContext().q()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!TextUtils.isEmpty(this.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(this.text));
            for (ImageSpan imageSpan : (ImageSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ImageSpan.class)) {
                makeImageSpan(spannableStringBuilder, imageSpan, draweeTextView.getLineHeight(), draweeTextView.getLineHeight());
            }
            draweeTextView.setText(v.a.a(spannableStringBuilder));
        }
        try {
            if (!TextUtils.isEmpty(this.maxLines)) {
                draweeTextView.setMaxLines(Integer.parseInt(this.maxLines));
            }
            if ("true".equals(this.isTruncatingTail)) {
                draweeTextView.setEllipsize(TextUtils.TruncateAt.END);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        draweeTextView.setTextSize(1, i);
        draweeTextView.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        return draweeTextView.getMeasuredHeight();
    }

    private int measureTextViewHeightForPromotionScene(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1040789857")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1040789857", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        TextView textView = new TextView(getAHERuntimeContext().q());
        try {
            Context contextQ = getAHERuntimeContext().q();
            a.c.getClass();
            if (a.a.c(contextQ) != null) {
                textView.setTypeface(a.a.c(getAHERuntimeContext().q()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (this.maxWidth > 0 && !TextUtils.isEmpty(this.maxLines)) {
                textView.setWidth(this.maxWidth);
                textView.setMaxLines(Integer.parseInt(this.maxLines));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        textView.setText(Html.fromHtml(this.text));
        textView.setTextSize(1, i);
        textView.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        return textView.getMeasuredHeight();
    }

    private int measureTextViewWidth(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-619784730")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-619784730", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        DraweeTextView draweeTextView = new DraweeTextView(getAHERuntimeContext().q());
        try {
            Context contextQ = getAHERuntimeContext().q();
            a.c.getClass();
            if (a.a.b(0, contextQ) != null) {
                draweeTextView.getPaint().setTypeface(a.a.b(0, getAHERuntimeContext().q()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        int lineHeight = draweeTextView.getLineHeight();
        if ("true".equals(this.needImgOffset)) {
            try {
                Pattern patternCompile = Pattern.compile("width=\"([^\"]+)\"");
                Pattern patternCompile2 = Pattern.compile("height=\"([^\"]+)\"");
                Matcher matcher = patternCompile.matcher(this.text);
                Matcher matcher2 = patternCompile2.matcher(this.text);
                float f = matcher.find() ? Float.parseFloat(matcher.group(1)) : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
                float f2 = matcher2.find() ? Float.parseFloat(matcher2.group(1)) : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
                if (f != CommonSearchBar.STYLE_ALPHA_TRANSPARENT && f2 != CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                    lineHeight = (int) ((draweeTextView.getLineHeight() * f) / f2);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (!TextUtils.isEmpty(this.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(this.text));
            for (ImageSpan imageSpan : (ImageSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ImageSpan.class)) {
                makeImageSpan(spannableStringBuilder, imageSpan, lineHeight, draweeTextView.getLineHeight());
            }
            draweeTextView.setText(v.a.a(spannableStringBuilder));
        }
        try {
            if (!TextUtils.isEmpty(this.maxLines)) {
                draweeTextView.setMaxLines(Integer.parseInt(this.maxLines));
            }
            if ("true".equals(this.isTruncatingTail)) {
                draweeTextView.setEllipsize(TextUtils.TruncateAt.END);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        draweeTextView.setTextSize(1, i);
        draweeTextView.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        return draweeTextView.getMeasuredWidth();
    }

    private int measureTextViewWidthForPromotionScene(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-777177224")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-777177224", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        TextView textView = new TextView(getAHERuntimeContext().q());
        try {
            Context contextQ = getAHERuntimeContext().q();
            a.c.getClass();
            if (a.a.c(contextQ) != null) {
                textView.setTypeface(a.a.c(getAHERuntimeContext().q()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        textView.setText(Html.fromHtml(this.text));
        try {
            if (this.maxWidth > 0 && !TextUtils.isEmpty(this.maxLines)) {
                textView.setWidth(this.maxWidth);
                textView.setMaxLines(Integer.parseInt(this.maxLines));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        textView.setTextSize(1, i);
        textView.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        return textView.getMeasuredWidth();
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "511050389") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("511050389", new Object[]{this, obj}) : new AISkuAHEDetailRichTextWidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1501246263")) {
            iSurgeon.surgeon$dispatch("1501246263", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1027369185")) {
            iSurgeon.surgeon$dispatch("1027369185", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AISkuAHEDetailRichTextWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AISkuAHEDetailRichTextWidgetNode aISkuAHEDetailRichTextWidgetNode = (AISkuAHEDetailRichTextWidgetNode) aHEWidgetNode;
        this.text = aISkuAHEDetailRichTextWidgetNode.text;
        this.textColor = aISkuAHEDetailRichTextWidgetNode.textColor;
        this.textSize = aISkuAHEDetailRichTextWidgetNode.textSize;
        this.autoSize = aISkuAHEDetailRichTextWidgetNode.autoSize;
        this.maxLines = aISkuAHEDetailRichTextWidgetNode.maxLines;
        this.maxWidth = aISkuAHEDetailRichTextWidgetNode.maxWidth;
        this.needImgOffset = aISkuAHEDetailRichTextWidgetNode.needImgOffset;
        this.isTruncatingTail = aISkuAHEDetailRichTextWidgetNode.isTruncatingTail;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1987692193")) {
            return (View) iSurgeon.surgeon$dispatch("1987692193", new Object[]{this, context});
        }
        DraweeTextView draweeTextView = new DraweeTextView(context);
        a.c.getClass();
        if (a.a.c(context) != null) {
            draweeTextView.setTypeface(a.a.c(context));
        }
        return draweeTextView;
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1914479710")) {
            iSurgeon.surgeon$dispatch("-1914479710", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else if (isForPromotionBanner()) {
            setMeasuredDimension(measureTextViewWidthForPromotionScene(this.textSize, AHEWidgetNode.resolveSize(i, i)), measureTextViewHeightForPromotionScene(this.textSize, AHEWidgetNode.resolveSize(i, i)));
        } else {
            setMeasuredDimension(measureTextViewWidth(this.textSize, AHEWidgetNode.resolveSize(i, i)), measureTextViewHeight(this.textSize, AHEWidgetNode.resolveSize(i, i)));
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-823356551")) {
            iSurgeon.surgeon$dispatch("-823356551", new Object[]{this, context, view});
            return;
        }
        try {
            if (view instanceof DraweeTextView) {
                DraweeTextView draweeTextView = (DraweeTextView) view;
                try {
                    a.c.getClass();
                    if (a.a.c(context) != null) {
                        draweeTextView.setTypeface(a.a.c(context));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                draweeTextView.setGravity(16);
                int i = this.textSize;
                if (i > 0) {
                    draweeTextView.setTextSize(1, i);
                }
                if (!TextUtils.isEmpty(this.textColor)) {
                    draweeTextView.setTextColor(Color.parseColor(this.textColor));
                }
                if (!TextUtils.isEmpty(this.text)) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(this.text));
                    for (ImageSpan imageSpan : (ImageSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ImageSpan.class)) {
                        makeImageSpan(spannableStringBuilder, imageSpan, draweeTextView.getLineHeight(), draweeTextView.getLineHeight());
                    }
                    draweeTextView.setMovementMethod(LinkMovementMethod.getInstance());
                    draweeTextView.setText(v.a.a(spannableStringBuilder));
                }
                if (!TextUtils.isEmpty(this.maxLines)) {
                    try {
                        draweeTextView.setMaxLines(Integer.parseInt(this.maxLines));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                if ("true".equals(this.isTruncatingTail)) {
                    draweeTextView.setEllipsize(TextUtils.TruncateAt.END);
                }
                if (!"true".equals(this.autoSize) || Build.VERSION.SDK_INT < 26) {
                    return;
                }
                int i2 = this.textSize;
                if (i2 <= 0) {
                    i2 = 11;
                }
                s.c(draweeTextView, i2);
            }
        } catch (Exception e3) {
            TLog.loge("detail", "AISkuAHEDetailRichTextWidgetNode", e3.toString());
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-926191600")) {
            iSurgeon.surgeon$dispatch("-926191600", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == 6751005219504497256L) {
            this.textSize = i;
        } else if (j == 4685059378591825230L) {
            this.maxWidth = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-142498003")) {
            iSurgeon.surgeon$dispatch("-142498003", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == 38178040921L) {
            this.text = str;
            return;
        }
        if (j == 1174195049226651996L) {
            this.autoSize = str;
            return;
        }
        if (j == 4685059187929305417L) {
            this.maxLines = str;
            return;
        }
        if (j == 5737767606580872653L) {
            this.textColor = str;
            return;
        }
        if (j == 935765202093503637L) {
            this.isTruncatingTail = str;
        } else if (j == -5420675076069552083L) {
            this.needImgOffset = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
