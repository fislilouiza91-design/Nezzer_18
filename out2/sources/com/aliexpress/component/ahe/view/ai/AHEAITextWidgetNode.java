package com.aliexpress.component.ahe.view.ai;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bc0.j;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.model.AHELayoutParamAttribute;
import com.ahe.android.hybridengine.view.AHEMeasuredTextView;
import com.ahe.android.hybridengine.view.AHENativeTextView;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.p;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.AHEAEPopCountdownViewWidgetNode;
import com.aliexpress.htmlspannable.HtmlSpannable;
import com.aliexpress.htmlspannable.parser.href.HRefTagHandler;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;
import o6.d;
import o6.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAITextWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_AI_TEXT_HTML_TEXT = 3234380036921181282L;
    public static final long AHE_AI_TEXT_NODE = 28943862329L;
    public static int DEFAULT_FLAGS = 0;
    public static final int DEFAULT_NUMBER_OF_LINE = 1;
    public static int DEFAULT_TEXT_SIZE;
    private static ThreadLocal<AHELayoutParamAttribute> attributeThreadLocal = new ThreadLocal<>();
    private static ThreadLocal<HashMap<Class, AHEMeasuredTextView>> measuredTextViewHashMapThreadLocal = new ThreadLocal<>();
    private AHELayoutParamAttribute beforeMeasureAttribute;
    float fontSize;
    String html;
    int lineHeight;
    int maxWidth;
    int numberOfLine;
    int textAlign;
    int textFlags;
    int textOverflow;
    int textStyle;
    private AHEMeasuredTextView textViewUtilForMeasure;
    String textFontFamily = "regular";
    CharSequence text = InitSecurityBridge.BLANK_STRING;
    int color = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;

    @WidgetNode(id = AHEAITextWidgetNode.AHE_AI_TEXT_NODE)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "974349373") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("974349373", new Object[]{this, obj}) : new AHEAITextWidgetNode();
        }
    }

    public static class ClickSpan extends URLSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private final int color;
        private final String url;

        public ClickSpan(String str, int i) {
            super(str);
            this.color = i;
            this.url = str;
        }

        @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1589478619")) {
                iSurgeon.surgeon$dispatch("1589478619", new Object[]{this, view});
                return;
            }
            Context context = view.getContext();
            if (context != null) {
                Nav.d(context).z(this.url);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint textPaint) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-661610308")) {
                iSurgeon.surgeon$dispatch("-661610308", new Object[]{this, textPaint});
            } else {
                textPaint.setUnderlineText(false);
                textPaint.setColor(this.color);
            }
        }
    }

    public static class a implements View.OnTouchListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public URLSpan a;

        @Nullable
        public static URLSpan a(TextView textView, MotionEvent motionEvent) {
            int i;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1620241089")) {
                return (URLSpan) iSurgeon.surgeon$dispatch("-1620241089", new Object[]{textView, motionEvent});
            }
            CharSequence text = textView.getText();
            Layout layout = textView.getLayout();
            URLSpan uRLSpan = null;
            if (layout != null && (text instanceof Spanned)) {
                Spanned spanned = (Spanned) text;
                float x = (motionEvent.getX() - textView.getTotalPaddingLeft()) + textView.getScrollX();
                float y = (motionEvent.getY() - textView.getTotalPaddingTop()) + textView.getScrollY();
                if (y >= CommonSearchBar.STYLE_ALPHA_TRANSPARENT && y <= layout.getHeight()) {
                    int lineForVertical = layout.getLineForVertical((int) y);
                    if (x >= layout.getLineLeft(lineForVertical) && x <= layout.getLineRight(lineForVertical)) {
                        int lineStart = layout.getLineStart(lineForVertical);
                        int lineEnd = layout.getLineEnd(lineForVertical);
                        if (layout.getEllipsisCount(lineForVertical) > 0) {
                            lineEnd = layout.getEllipsisStart(lineForVertical) + lineStart;
                        }
                        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, x);
                        for (int i2 = offsetForHorizontal - 1; i2 <= offsetForHorizontal; i2++) {
                            if (i2 >= lineStart && i2 < lineEnd) {
                                float primaryHorizontal = layout.getPrimaryHorizontal(i2);
                                int i3 = i2 + 1;
                                float primaryHorizontal2 = layout.getPrimaryHorizontal(i3);
                                if (x >= Math.min(primaryHorizontal, primaryHorizontal2) && x < Math.max(primaryHorizontal, primaryHorizontal2)) {
                                    ISurgeon iSurgeon2 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon2, "-2010629672")) {
                                        return (URLSpan) iSurgeon2.surgeon$dispatch("-2010629672", new Object[]{spanned, Integer.valueOf(i2)});
                                    }
                                    int i4 = Integer.MAX_VALUE;
                                    for (URLSpan uRLSpan2 : (URLSpan[]) spanned.getSpans(i2, i3, URLSpan.class)) {
                                        int spanStart = spanned.getSpanStart(uRLSpan2);
                                        int spanEnd = spanned.getSpanEnd(uRLSpan2);
                                        if (i2 >= spanStart && i2 < spanEnd && (i = spanEnd - spanStart) < i4) {
                                            uRLSpan = uRLSpan2;
                                            i4 = i;
                                        }
                                    }
                                    return uRLSpan;
                                }
                            }
                        }
                    }
                }
            }
            return null;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-429312257")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-429312257", new Object[]{this, view, motionEvent})).booleanValue();
            }
            if (!(view instanceof TextView)) {
                return false;
            }
            TextView textView = (TextView) view;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.a = a(textView, motionEvent);
            } else if (actionMasked == 1) {
                URLSpan uRLSpan = this.a;
                this.a = null;
                if (uRLSpan != null) {
                    if (uRLSpan == a(textView, motionEvent)) {
                        String url = uRLSpan.getURL();
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "268024277")) {
                            iSurgeon2.surgeon$dispatch("268024277", new Object[]{textView, url});
                        } else {
                            Context context = textView.getContext();
                            if (context != null && !TextUtils.isEmpty(url)) {
                                Nav.d(context).z(url);
                            }
                        }
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
                this.a = null;
            }
            return this.a != null;
        }
    }

    public AHEAITextWidgetNode(Context context) {
        if (DEFAULT_TEXT_SIZE == 0 && AHEngine.p() != null) {
            DEFAULT_TEXT_SIZE = d.c(AHEngine.p(), 12.0f);
        }
        this.fontSize = DEFAULT_TEXT_SIZE;
        this.textStyle = 0;
        this.textOverflow = 0;
        this.textAlign = 0;
        this.numberOfLine = 1;
        this.maxWidth = -1;
    }

    private static boolean hasAnchor(Spanned spanned) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1989529003")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1989529003", new Object[]{spanned})).booleanValue();
        }
        return ((HRefTagHandler.NoUnderlineSpan[]) spanned.getSpans(0, spanned.length(), HRefTagHandler.NoUnderlineSpan.class)).length > 0;
    }

    private void onBeforeMeasure(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "991868882")) {
            iSurgeon.surgeon$dispatch("991868882", new Object[]{this, textView});
            return;
        }
        syncPropertyToView(textView, true);
        this.beforeMeasureAttribute.widthAttr = getLayoutWidth();
        this.beforeMeasureAttribute.heightAttr = getLayoutHeight();
        this.beforeMeasureAttribute.weightAttr = getWeight();
        int layoutGravity = getLayoutGravity();
        AHELayoutParamAttribute aHELayoutParamAttribute = this.beforeMeasureAttribute;
        if (layoutGravity != aHELayoutParamAttribute.oldGravity) {
            aHELayoutParamAttribute.layoutGravityAttr = e.a(AHEWidgetNode.getAbsoluteGravity(getLayoutGravity(), getDirection()));
            this.beforeMeasureAttribute.oldGravity = getLayoutGravity();
        }
        AHELayout parentWidget = getParentWidget();
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        textView.setLayoutParams(layoutParams == null ? parentWidget.generateLayoutParams(this.beforeMeasureAttribute) : parentWidget.generateLayoutParams(this.beforeMeasureAttribute, layoutParams));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void replaceAnchorSpan(SpannableStringBuilder spannableStringBuilder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "263426228")) {
            iSurgeon.surgeon$dispatch("263426228", new Object[]{this, spannableStringBuilder});
            return;
        }
        Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), HRefTagHandler.NoUnderlineSpan.class);
        if (spans == null || spans.length <= 0) {
            return;
        }
        for (Object obj : spans) {
            try {
                HRefTagHandler.NoUnderlineSpan noUnderlineSpan = (HRefTagHandler.NoUnderlineSpan) obj;
                int spanStart = spannableStringBuilder.getSpanStart(noUnderlineSpan);
                int spanEnd = spannableStringBuilder.getSpanEnd(noUnderlineSpan);
                int spanFlags = spannableStringBuilder.getSpanFlags(noUnderlineSpan);
                ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder.getSpans(spanStart, spanEnd, ForegroundColorSpan.class);
                ClickSpan clickSpan = new ClickSpan(noUnderlineSpan.getURL(), foregroundColorSpanArr.length != 0 ? foregroundColorSpanArr[0].getForegroundColor() : -16776961);
                spannableStringBuilder.removeSpan(noUnderlineSpan);
                spannableStringBuilder.setSpan(clickSpan, spanStart, spanEnd, spanFlags);
            } catch (Throwable unused) {
            }
        }
    }

    private static int toHorizontalGravity(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "357909651")) {
            return ((Integer) iSurgeon.surgeon$dispatch("357909651", new Object[]{Integer.valueOf(i)})).intValue();
        }
        if (i != 1) {
            return i != 2 ? 8388611 : 8388613;
        }
        return 1;
    }

    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1505110618") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1505110618", new Object[]{this, obj}) : new AHEAITextWidgetNode();
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2041325822")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2041325822", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == 17177074245540L) {
            return AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
        }
        if (j == AHEAEPopCountdownViewWidgetNode.DXAEPOPCOUNTDOWNVIEW_FONTSIZE) {
            return DEFAULT_TEXT_SIZE;
        }
        if (j == 4685059187929305417L || j == 8300877236746263366L) {
            return 1;
        }
        if (j == 6086495633913771275L || j == -1564827143683948874L || j == -7001976782623288795L || j == -1589356413427545047L || j == -435593654112940591L) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public String getDefaultValueForStringAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "75811023")) {
            return (String) iSurgeon.surgeon$dispatch("75811023", new Object[]{this, Long.valueOf(j)});
        }
        return j == -1608910353835416797L ? "regular" : super.getDefaultValueForStringAttr(j);
    }

    public boolean isOpenNewFastReturnLogic() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-604943402")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-604943402", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-379486798")) {
            iSurgeon.surgeon$dispatch("-379486798", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        super.onClone(aHEWidgetNode, z);
        if (aHEWidgetNode instanceof AHEAITextWidgetNode) {
            AHEAITextWidgetNode aHEAITextWidgetNode = (AHEAITextWidgetNode) aHEWidgetNode;
            this.textFontFamily = aHEAITextWidgetNode.textFontFamily;
            this.text = aHEAITextWidgetNode.text;
            this.color = aHEAITextWidgetNode.color;
            this.fontSize = aHEAITextWidgetNode.fontSize;
            this.textStyle = aHEAITextWidgetNode.textStyle;
            this.textFlags = aHEAITextWidgetNode.textFlags;
            this.textAlign = aHEAITextWidgetNode.textAlign;
            this.numberOfLine = aHEAITextWidgetNode.numberOfLine;
            this.textOverflow = aHEAITextWidgetNode.textOverflow;
            this.maxWidth = aHEAITextWidgetNode.maxWidth;
            this.lineHeight = aHEAITextWidgetNode.lineHeight;
            this.html = aHEAITextWidgetNode.html;
        }
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-909906958")) {
            return (View) iSurgeon.surgeon$dispatch("-909906958", new Object[]{this, context});
        }
        AHENativeTextView aHENativeTextView = new AHENativeTextView(context);
        aHENativeTextView.setOnTouchListener(new a());
        return aHENativeTextView;
    }

    @SuppressLint({"WrongCall"})
    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-158484877")) {
            iSurgeon.surgeon$dispatch("-158484877", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == 1073741824) {
            setMeasuredDimension(i, i2);
            return;
        }
        AHEMeasuredTextView aHEMeasuredTextView = this.textViewUtilForMeasure;
        if (aHEMeasuredTextView == null || aHEMeasuredTextView.getInitThreadId() != Thread.currentThread().getId()) {
            HashMap<Class, AHEMeasuredTextView> map = measuredTextViewHashMapThreadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                measuredTextViewHashMapThreadLocal.set(map);
            }
            AHEMeasuredTextView aHEMeasuredTextView2 = map.get(getClass());
            this.textViewUtilForMeasure = aHEMeasuredTextView2;
            if (aHEMeasuredTextView2 == null) {
                AHEMeasuredTextView aHEMeasuredTextView3 = new AHEMeasuredTextView(AHEngine.p());
                this.textViewUtilForMeasure = aHEMeasuredTextView3;
                DEFAULT_FLAGS = aHEMeasuredTextView3.getPaintFlags();
                map.put(getClass(), this.textViewUtilForMeasure);
            }
        }
        onBeforeMeasure(this.textViewUtilForMeasure);
        this.textViewUtilForMeasure.onMeasure(i, i2);
        if (TextUtils.isEmpty(this.text) && TextUtils.isEmpty(this.html) && getLayoutHeight() == -2) {
            setMeasuredDimension(this.textViewUtilForMeasure.getMeasuredWidthAndState(), 0);
        } else {
            setMeasuredDimension(this.textViewUtilForMeasure.getMeasuredWidthAndState(), this.textViewUtilForMeasure.getMeasuredHeightAndState());
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-454617016")) {
            iSurgeon.surgeon$dispatch("-454617016", new Object[]{this, context, view});
        } else {
            if (view == null || !(view instanceof TextView)) {
                return;
            }
            TextView textView = (TextView) view;
            textView.setTextColor(tryFetchDarkModeColor("textColor", 0, this.color));
            syncPropertyToView(textView, false);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "39479777")) {
            iSurgeon.surgeon$dispatch("39479777", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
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
        if (j == 6086495633913771275L) {
            this.lineHeight = i;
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
        if (j == -1564827143683948874L) {
            this.textAlign = i;
            return;
        }
        if (5714370984117152103L == j) {
            if (i == 2) {
                this.textFlags |= 17;
            } else if (i == 1) {
                this.textFlags |= 9;
            } else {
                this.textFlags &= -26;
            }
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-306540930")) {
            iSurgeon.surgeon$dispatch("-306540930", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == -1608910353835416797L) {
            this.textFontFamily = str;
            return;
        }
        if (38178040921L == j) {
            this.text = str;
        } else if (3234380036921181282L == j) {
            this.html = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    public void setNativeTextStyleAndFontFamily(TextView textView, int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-997323716")) {
            iSurgeon.surgeon$dispatch("-997323716", new Object[]{this, textView, Integer.valueOf(i), str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "regular";
        }
        textView.setTypeface(j.a.a(textView.getContext(), i, str));
    }

    public void syncPropertyToView(TextView textView, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1929713016")) {
            iSurgeon.surgeon$dispatch("1929713016", new Object[]{this, textView, Boolean.valueOf(z)});
            return;
        }
        if (textView.getIncludeFontPadding()) {
            textView.setIncludeFontPadding(false);
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.html);
        CharSequence charSequence = InitSecurityBridge.BLANK_STRING;
        if (zIsEmpty) {
            if (!TextUtils.isEmpty(this.text)) {
                charSequence = this.text;
            }
            textView.setText(charSequence);
        } else {
            try {
                CharSequence charSequenceD = HtmlSpannable.a.d(textView, this.html);
                if (!z && (charSequenceD instanceof Spanned) && hasAnchor((Spanned) charSequenceD)) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequenceD);
                    replaceAnchorSpan(spannableStringBuilder);
                    charSequenceD = spannableStringBuilder;
                }
                textView.setText(charSequenceD);
            } catch (Throwable unused) {
                textView.setText(InitSecurityBridge.BLANK_STRING);
            }
        }
        float textSize = textView.getTextSize();
        float f = this.fontSize;
        if (textSize != f) {
            textView.setTextSize(0, f);
        }
        int i = this.numberOfLine;
        if (i <= 0) {
            i = Integer.MAX_VALUE;
        }
        if (textView.getMaxLines() != i) {
            textView.setMaxLines(i);
        }
        int i2 = this.maxWidth;
        int i3 = i2 > 0 ? i2 : Integer.MAX_VALUE;
        if (textView.getMaxWidth() != i3) {
            textView.setMaxWidth(i3);
        }
        textView.setEllipsize(this.textOverflow == 0 ? null : TextUtils.TruncateAt.END);
        textView.setGravity(toHorizontalGravity(this.textAlign) | 48);
        if (this.textFlags != textView.getPaintFlags()) {
            int i4 = this.textFlags;
            if (i4 == 0) {
                i4 = DEFAULT_FLAGS;
            }
            textView.getPaint().setFlags(i4);
        }
        int i5 = this.lineHeight;
        if (i5 <= 0) {
            textView.setLineSpacing(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1.0f);
        } else if (Build.VERSION.SDK_INT >= 28) {
            p.a(textView, i5);
        } else {
            Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
            textView.setLineSpacing(Math.max(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, this.lineHeight - (fontMetrics.descent - fontMetrics.ascent)), 1.0f);
        }
        setNativeTextStyleAndFontFamily(textView, this.textStyle, this.textFontFamily);
    }

    public AHEAITextWidgetNode() {
        if (DEFAULT_TEXT_SIZE == 0 && AHEngine.p() != null) {
            DEFAULT_TEXT_SIZE = d.c(AHEngine.p(), 12.0f);
        }
        HashMap<Class, AHEMeasuredTextView> map = measuredTextViewHashMapThreadLocal.get();
        if (map == null) {
            map = new HashMap<>();
            measuredTextViewHashMapThreadLocal.set(map);
        }
        AHEMeasuredTextView aHEMeasuredTextView = map.get(getClass());
        this.textViewUtilForMeasure = aHEMeasuredTextView;
        if (aHEMeasuredTextView == null) {
            AHEMeasuredTextView aHEMeasuredTextView2 = new AHEMeasuredTextView(AHEngine.p());
            this.textViewUtilForMeasure = aHEMeasuredTextView2;
            DEFAULT_FLAGS = aHEMeasuredTextView2.getPaintFlags();
            map.put(getClass(), this.textViewUtilForMeasure);
        }
        AHELayoutParamAttribute aHELayoutParamAttribute = attributeThreadLocal.get();
        this.beforeMeasureAttribute = aHELayoutParamAttribute;
        if (aHELayoutParamAttribute == null) {
            AHELayoutParamAttribute aHELayoutParamAttribute2 = new AHELayoutParamAttribute();
            this.beforeMeasureAttribute = aHELayoutParamAttribute2;
            attributeThreadLocal.set(aHELayoutParamAttribute2);
        }
        this.fontSize = DEFAULT_TEXT_SIZE;
        this.textStyle = 0;
        this.textOverflow = 0;
        this.textAlign = 0;
        this.numberOfLine = 1;
        this.maxWidth = -1;
    }
}
