package com.ahe.android.hybridengine.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.core.widget.TextViewCompat;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.model.AHELayoutParamAttribute;
import com.ahe.android.hybridengine.view.AHEMeasuredTextView;
import com.ahe.android.hybridengine.view.AHENativeTextView;
import com.ahe.android.hybridengine.widget.richtext.AHERichTextWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHETextSpanWidgetNode;
import com.alibaba.felin.core.recycler.ExtendedRecyclerView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHETextViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    static final int CUSTOM = 2;
    static final int DEFAULT_FROM_STYLE = 0;
    public static int DEFAULT_MAX_LINE = 1;
    public static final int DEFAULT_TEXT_COLOR = -16777216;
    public static int DEFAULT_TEXT_SIZE = 0;
    static final int TYPEFACE_FINAL = 1;
    private AHELayoutParamAttribute beforeMeasureAttribute;
    boolean hasDeepCloneTextUnCommonUseProperty;
    int lineBreakMode;
    int maxLine;
    int maxWidth;
    CharSequence text = CodeInputView.EMPTY_TEXT;
    int textColor = -16777216;
    int textFlags;
    int textGravity;
    float textSize;
    int textStyle;
    a textViewUnCommonUseProperty;
    private AHEMeasuredTextView textViewUtilForMeasure;
    private static ThreadLocal<AHELayoutParamAttribute> attributeThreadLocal = new ThreadLocal<>();
    private static ThreadLocal<HashMap<Class, AHEMeasuredTextView>> measuredTextViewHashMapThreadLocal = new ThreadLocal<>();
    private static int DEFAULT_FLAGS = 0;

    @WidgetNode(id = -2672364288628517304L)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1548234641") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1548234641", new Object[]{this, obj}) : new AHETextViewWidgetNode();
        }
    }

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f5647a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f5648b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5649c = ExtendedRecyclerView.ITEM_POSITION_MASK;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f5650d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f5651e = true;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f5652f = CodeInputView.EMPTY_TEXT;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f5653g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public double f5654h = 0.0d;

        public a() {
        }

        public final a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2130536619")) {
                return (a) iSurgeon.surgeon$dispatch("-2130536619", new Object[]{this});
            }
            a aVar = AHETextViewWidgetNode.this.new a();
            aVar.f5647a = this.f5647a;
            aVar.f5648b = this.f5648b;
            aVar.f5649c = this.f5649c;
            aVar.f5651e = this.f5651e;
            aVar.f5650d = this.f5650d;
            aVar.f5653g = this.f5653g;
            aVar.f5652f = this.f5652f;
            aVar.f5654h = this.f5654h;
            return aVar;
        }
    }

    public AHETextViewWidgetNode(Context context) {
        int iC = o6.d.c(context, 12.0f);
        DEFAULT_TEXT_SIZE = iC;
        this.textSize = iC;
        this.textStyle = 0;
        this.lineBreakMode = -1;
        this.textGravity = 0;
        this.maxLine = 1;
        this.maxWidth = -1;
    }

    public static void clearStaticField() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1484424763")) {
            iSurgeon.surgeon$dispatch("-1484424763", new Object[0]);
        } else {
            measuredTextViewHashMapThreadLocal = new ThreadLocal<>();
            DEFAULT_TEXT_SIZE = 0;
        }
    }

    private Typeface getFont(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-519274952")) {
            return (Typeface) iSurgeon.surgeon$dispatch("-519274952", new Object[]{this, Integer.valueOf(i10)});
        }
        Typeface typeface = Typeface.DEFAULT;
        if (i10 != 0) {
            if (i10 == 1) {
                return Typeface.DEFAULT_BOLD;
            }
            if (i10 == 2) {
                return Typeface.defaultFromStyle(2);
            }
            if (i10 == 3) {
                return Typeface.defaultFromStyle(3);
            }
        }
        return typeface;
    }

    private int getFontStyle(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "894892318")) {
            return ((Integer) iSurgeon.surgeon$dispatch("894892318", new Object[]{this, Integer.valueOf(i10)})).intValue();
        }
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 2) {
            return i10 != 3 ? 0 : 3;
        }
        return 2;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1143393030") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1143393030", new Object[]{this, obj}) : new AHETextViewWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1827921912")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1827921912", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        return true;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1331959250")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1331959250", new Object[]{this, Long.valueOf(j10)})).intValue();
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
        if (j10 == 4822617398935994384L) {
            return 1;
        }
        if (j10 == 1174195049226651996L) {
            return 0;
        }
        if (j10 == -7175398628172498739L) {
            return ExtendedRecyclerView.ITEM_POSITION_MASK;
        }
        if (j10 == 5734523154528465099L) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j10);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public String getDefaultValueForStringAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1085305349")) {
            return (String) iSurgeon.surgeon$dispatch("-1085305349", new Object[]{this, Long.valueOf(j10)});
        }
        return j10 == AHETextSpanWidgetNode.DXTEXTSPAN_TEXT ? CodeInputView.EMPTY_TEXT : super.getDefaultValueForStringAttr(j10);
    }

    public int getLineBreakMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1607407681") ? ((Integer) iSurgeon.surgeon$dispatch("-1607407681", new Object[]{this})).intValue() : this.lineBreakMode;
    }

    public int getLineHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2110807896")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2110807896", new Object[]{this})).intValue();
        }
        a aVar = this.textViewUnCommonUseProperty;
        if (aVar == null) {
            return 0;
        }
        return aVar.f5653g;
    }

    public double getLineSpacing() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1867011751")) {
            return ((Double) iSurgeon.surgeon$dispatch("-1867011751", new Object[]{this})).doubleValue();
        }
        a aVar = this.textViewUnCommonUseProperty;
        if (aVar == null) {
            return 0.0d;
        }
        return aVar.f5654h;
    }

    public int getMaxLines() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1775030696") ? ((Integer) iSurgeon.surgeon$dispatch("1775030696", new Object[]{this})).intValue() : this.maxLine;
    }

    public int getMaxWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-801658495") ? ((Integer) iSurgeon.surgeon$dispatch("-801658495", new Object[]{this})).intValue() : this.maxWidth;
    }

    public CharSequence getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1881905047") ? (CharSequence) iSurgeon.surgeon$dispatch("1881905047", new Object[]{this}) : this.text;
    }

    public int getTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1497483447") ? ((Integer) iSurgeon.surgeon$dispatch("1497483447", new Object[]{this})).intValue() : this.textColor;
    }

    public int getTextFlags() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-553842925") ? ((Integer) iSurgeon.surgeon$dispatch("-553842925", new Object[]{this})).intValue() : this.textFlags;
    }

    public int getTextGravity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1904509588") ? ((Integer) iSurgeon.surgeon$dispatch("-1904509588", new Object[]{this})).intValue() : this.textGravity;
    }

    public float getTextSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-181224974") ? ((Float) iSurgeon.surgeon$dispatch("-181224974", new Object[]{this})).floatValue() : this.textSize;
    }

    public int getTextStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-170750039") ? ((Integer) iSurgeon.surgeon$dispatch("-170750039", new Object[]{this})).intValue() : this.textStyle;
    }

    public boolean isAutoSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-998737874")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-998737874", new Object[]{this})).booleanValue();
        }
        a aVar = this.textViewUnCommonUseProperty;
        if (aVar == null) {
            return false;
        }
        return aVar.f5648b;
    }

    public int isAutoSizeMaxTextSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1331273249")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1331273249", new Object[]{this})).intValue();
        }
        a aVar = this.textViewUnCommonUseProperty;
        return aVar == null ? ExtendedRecyclerView.ITEM_POSITION_MASK : aVar.f5649c;
    }

    public int isAutoSizeMinTextSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1988189299")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1988189299", new Object[]{this})).intValue();
        }
        a aVar = this.textViewUnCommonUseProperty;
        if (aVar == null) {
            return 1;
        }
        return aVar.f5650d;
    }

    public boolean isEnableTextSizeStrategy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1356355270")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1356355270", new Object[]{this})).booleanValue();
        }
        a aVar = this.textViewUnCommonUseProperty;
        if (aVar == null) {
            return true;
        }
        return aVar.f5651e;
    }

    public boolean isIncludeFontPadding_Android() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1402782988")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1402782988", new Object[]{this})).booleanValue();
        }
        a aVar = this.textViewUnCommonUseProperty;
        if (aVar == null) {
            return true;
        }
        return aVar.f5647a;
    }

    public boolean normalTextChanged(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1174043380")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1174043380", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (!(aHEWidgetNode instanceof AHETextViewWidgetNode)) {
            return true;
        }
        AHETextViewWidgetNode aHETextViewWidgetNode = (AHETextViewWidgetNode) aHEWidgetNode;
        return (isSameText(aHETextViewWidgetNode.text, this.text) && !basePropertyChanged(aHEWidgetNode) && aHETextViewWidgetNode.textStyle == this.textStyle && aHETextViewWidgetNode.textSize == this.textSize && aHETextViewWidgetNode.textColor == this.textColor && aHETextViewWidgetNode.maxLine == this.maxLine && aHETextViewWidgetNode.lineBreakMode == this.lineBreakMode && aHETextViewWidgetNode.textGravity == this.textGravity && aHETextViewWidgetNode.textFlags == this.textFlags) ? false : true;
    }

    public void onBeforeMeasure(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2113942018")) {
            iSurgeon.surgeon$dispatch("-2113942018", new Object[]{this, textView});
            return;
        }
        resetMeasuredView(textView);
        AHELayoutParamAttribute aHELayoutParamAttribute = this.beforeMeasureAttribute;
        aHELayoutParamAttribute.widthAttr = this.layoutWidth;
        aHELayoutParamAttribute.heightAttr = this.layoutHeight;
        aHELayoutParamAttribute.weightAttr = getWeight();
        int i10 = this.layoutGravity;
        AHELayoutParamAttribute aHELayoutParamAttribute2 = this.beforeMeasureAttribute;
        if (i10 != aHELayoutParamAttribute2.oldGravity) {
            aHELayoutParamAttribute2.layoutGravityAttr = o6.e.a(AHEWidgetNode.getAbsoluteGravity(i10, getDirection()));
            this.beforeMeasureAttribute.oldGravity = this.layoutGravity;
        }
        AHELayout aHELayout = (AHELayout) this.parentWidget;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        textView.setLayoutParams(layoutParams == null ? aHELayout.generateLayoutParams(this.beforeMeasureAttribute) : aHELayout.generateLayoutParams(this.beforeMeasureAttribute, layoutParams));
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "85819398")) {
            iSurgeon.surgeon$dispatch("85819398", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        if (aHEWidgetNode instanceof AHETextViewWidgetNode) {
            AHETextViewWidgetNode aHETextViewWidgetNode = (AHETextViewWidgetNode) aHEWidgetNode;
            this.textStyle = aHETextViewWidgetNode.textStyle;
            this.textGravity = aHETextViewWidgetNode.textGravity;
            this.maxLine = aHETextViewWidgetNode.maxLine;
            this.lineBreakMode = aHETextViewWidgetNode.lineBreakMode;
            this.maxWidth = aHETextViewWidgetNode.maxWidth;
            this.text = aHETextViewWidgetNode.text;
            this.textColor = aHETextViewWidgetNode.textColor;
            this.textSize = aHETextViewWidgetNode.textSize;
            this.textFlags = aHETextViewWidgetNode.textFlags;
            this.textViewUnCommonUseProperty = aHETextViewWidgetNode.textViewUnCommonUseProperty;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "317077574") ? (View) iSurgeon.surgeon$dispatch("317077574", new Object[]{this, context}) : new AHENativeTextView(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onEndParser() {
        AHERuntimeContext aHERuntimeContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1082684117")) {
            iSurgeon.surgeon$dispatch("-1082684117", new Object[]{this});
        } else if (isEnableTextSizeStrategy() && (aHERuntimeContext = this.AHERuntimeContext) != null && aHERuntimeContext.v().d().v()) {
            this.textSize = com.ahe.android.hybridengine.e.a(this.AHERuntimeContext, this.textSize);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    @SuppressLint({"WrongCall"})
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "733950151")) {
            iSurgeon.surgeon$dispatch("733950151", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        if (View.MeasureSpec.getMode(i10) == 1073741824 && View.MeasureSpec.getMode(i11) == 1073741824) {
            setMeasuredDimension(i10, i11);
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
        this.textViewUtilForMeasure.onMeasure(i10, i11);
        if (TextUtils.isEmpty(this.text) && this.layoutHeight == -2) {
            setMeasuredDimension(this.textViewUtilForMeasure.getMeasuredWidthAndState(), 0);
        } else {
            setMeasuredDimension(this.textViewUtilForMeasure.getMeasuredWidthAndState(), this.textViewUtilForMeasure.getMeasuredHeightAndState());
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1072802188")) {
            iSurgeon.surgeon$dispatch("-1072802188", new Object[]{this, context, view});
            return;
        }
        if (view == null || !(view instanceof TextView)) {
            return;
        }
        TextView textView = (TextView) view;
        setNativeText(textView, this.text);
        textView.setTextColor(tryFetchDarkModeColor("textColor", 0, this.textColor));
        textView.setTextSize(0, this.textSize);
        if (TextUtils.isEmpty(getFont())) {
            int i10 = this.textStyle;
            if (i10 != -1) {
                setNativeTextStyle(textView, i10);
            }
        } else {
            setNativeTextFont(textView, getFont(), this.textStyle);
        }
        setNativeMaxLines(textView, this.maxLine);
        setNativeTextLineHeight(textView, getLineHeight(), getLineSpacing());
        setNativeTextGravity(textView, this.textGravity);
        int i11 = this.lineBreakMode;
        if (i11 != -1) {
            setNativeEllipsize(textView, i11);
        }
        int i12 = this.maxWidth;
        if (i12 != -1) {
            setNativeMaxWidth(textView, i12);
        }
        setNativeTextFlags(textView, this.textFlags);
        setAutoSizeTextTypeUniformWithConfiguration(textView, isAutoSizeMinTextSize(), isAutoSizeMaxTextSize());
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetDoubleAttribute(long j10, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "714850806")) {
            iSurgeon.surgeon$dispatch("714850806", new Object[]{this, Long.valueOf(j10), Double.valueOf(d10)});
        } else if (j10 == AHERichTextWidgetNode.DXRICHTEXT_LINEHEIGHT) {
            setLineSpacing(d10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1176088523")) {
            iSurgeon.surgeon$dispatch("-1176088523", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (5737767606580872653L == j10 || 17177074245540L == j10) {
            this.textColor = i10;
            return;
        }
        if (AHERichTextWidgetNode.DXRICHTEXT_TEXTGRAVITY == j10 || 5737763104459636409L == j10) {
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
        if (-7001976782623288795L == j10) {
            this.lineBreakMode = i10 == 1 ? 3 : 0;
            return;
        }
        if (6751005219504497256L == j10 || 2639694846181456986L == j10) {
            if (i10 > 0) {
                this.textSize = i10;
                return;
            } else {
                this.textSize = DEFAULT_TEXT_SIZE;
                return;
            }
        }
        if (9423384817756195L == j10 || -1589356413427545047L == j10) {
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
            return;
        }
        if (5714370984117152103L == j10) {
            if (i10 == 2) {
                this.textFlags |= 17;
                return;
            } else if (i10 == 1) {
                this.textFlags |= 9;
                return;
            } else {
                this.textFlags &= -26;
                return;
            }
        }
        if (-435593654112940591L == j10) {
            if (i10 == 1) {
                this.textStyle |= 2;
                return;
            } else {
                this.textStyle &= -3;
                return;
            }
        }
        if (4822617398935994384L == j10) {
            setEnableTextSizeStrategy(i10 != 0);
            return;
        }
        if (1174195049226651996L == j10) {
            setAutoSize(i10 != 0);
            return;
        }
        if (AHERichTextWidgetNode.DXRICHTEXT_LINEHEIGHT == j10) {
            setLineHeight(i10);
            return;
        }
        if (-7175398628172498739L == j10) {
            if (i10 > 0) {
                setAutoSizeMaxTextSize(i10);
                return;
            } else {
                setAutoSizeMaxTextSize(ExtendedRecyclerView.ITEM_POSITION_MASK);
                return;
            }
        }
        if (5734523154528465099L != j10) {
            super.onSetIntAttribute(j10, i10);
        } else if (i10 > 0) {
            setAutoSizeMinTextSize(i10);
        } else {
            setAutoSizeMinTextSize(1);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "8913618")) {
            iSurgeon.surgeon$dispatch("8913618", new Object[]{this, Long.valueOf(j10), str});
            return;
        }
        if (AHETextSpanWidgetNode.DXTEXTSPAN_TEXT == j10) {
            this.text = str;
        } else if (j10 == 34149272427L) {
            setFont(str);
        } else {
            super.onSetStringAttribute(j10, str);
        }
    }

    public void resetMeasuredView(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1203287176")) {
            iSurgeon.surgeon$dispatch("-1203287176", new Object[]{this, textView});
            return;
        }
        setNativeText(textView, this.text);
        float textSize = textView.getTextSize();
        float f10 = this.textSize;
        if (textSize != f10) {
            textView.setTextSize(0, f10);
        }
        if (TextUtils.isEmpty(getFont())) {
            setNativeTextStyle(textView, this.textStyle);
        } else {
            setNativeTextFont(textView, getFont(), this.textStyle);
        }
        setNativeMaxLines(textView, this.maxLine);
        setNativeEllipsize(textView, this.lineBreakMode);
        setNativeMaxWidth(textView, this.maxWidth);
        setNativeTextFlags(textView, this.textFlags);
        setNativeTextLineHeight(textView, getLineHeight(), getLineSpacing());
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void setAccessibility(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "928142490")) {
            iSurgeon.surgeon$dispatch("928142490", new Object[]{this, view});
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

    public void setAutoSize(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-317838688")) {
            iSurgeon.surgeon$dispatch("-317838688", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            setTextPropertyBeforeCheck();
            this.textViewUnCommonUseProperty.f5648b = z10;
        }
    }

    public void setAutoSizeMaxTextSize(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1293484575")) {
            iSurgeon.surgeon$dispatch("1293484575", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setTextPropertyBeforeCheck();
            this.textViewUnCommonUseProperty.f5649c = i10;
        }
    }

    public void setAutoSizeMinTextSize(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "183045645")) {
            iSurgeon.surgeon$dispatch("183045645", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setTextPropertyBeforeCheck();
            this.textViewUnCommonUseProperty.f5650d = i10;
        }
    }

    public void setAutoSizeTextTypeUniformWithConfiguration(TextView textView, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2097253645")) {
            iSurgeon.surgeon$dispatch("-2097253645", new Object[]{this, textView, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        if (!isAutoSize() || i11 <= 0 || i10 <= 0) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, 1, 0);
            } else {
                TextViewCompat.b(textView, i10, i11, 0);
            }
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    public void setDefaultFromStyleNativeTextStyle(TextView textView, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "208869310")) {
            iSurgeon.surgeon$dispatch("208869310", new Object[]{this, textView, Integer.valueOf(i10)});
        } else {
            textView.setTag(2131362122, 0);
            textView.setTypeface(Typeface.defaultFromStyle(getFontStyle(i10)));
        }
    }

    public void setEnableTextSizeStrategy(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1122051220")) {
            iSurgeon.surgeon$dispatch("1122051220", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            setTextPropertyBeforeCheck();
            this.textViewUnCommonUseProperty.f5651e = z10;
        }
    }

    public void setFont(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "778124895")) {
            iSurgeon.surgeon$dispatch("778124895", new Object[]{this, str});
        } else {
            setTextPropertyBeforeCheck();
            this.textViewUnCommonUseProperty.f5652f = str;
        }
    }

    public void setIncludeFontPadding_Android(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2055815398")) {
            iSurgeon.surgeon$dispatch("-2055815398", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            setTextPropertyBeforeCheck();
            this.textViewUnCommonUseProperty.f5647a = z10;
        }
    }

    public void setLineBreakMode(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1099075883")) {
            iSurgeon.surgeon$dispatch("1099075883", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.lineBreakMode = i10;
        }
    }

    public void setLineHeight(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1950658310")) {
            iSurgeon.surgeon$dispatch("-1950658310", new Object[]{this, Integer.valueOf(i10)});
        } else {
            setTextPropertyBeforeCheck();
            this.textViewUnCommonUseProperty.f5653g = i10;
        }
    }

    public void setLineSpacing(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1122730585")) {
            iSurgeon.surgeon$dispatch("-1122730585", new Object[]{this, Double.valueOf(d10)});
        } else {
            setTextPropertyBeforeCheck();
            this.textViewUnCommonUseProperty.f5654h = d10;
        }
    }

    public void setMaxLines(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "102159098")) {
            iSurgeon.surgeon$dispatch("102159098", new Object[]{this, Integer.valueOf(i10)});
        } else if (i10 > 0) {
            this.maxLine = i10;
        } else {
            this.maxLine = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }
    }

    public void setMaxWidth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1829172801")) {
            iSurgeon.surgeon$dispatch("1829172801", new Object[]{this, Integer.valueOf(i10)});
        } else if (i10 > 0) {
            this.maxWidth = i10;
        } else {
            this.maxWidth = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }
    }

    public void setNativeEllipsize(TextView textView, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1085841841")) {
            iSurgeon.surgeon$dispatch("-1085841841", new Object[]{this, textView, Integer.valueOf(i10)});
            return;
        }
        if (i10 == 0) {
            textView.setEllipsize(null);
            return;
        }
        if (i10 == 1) {
            textView.setEllipsize(TextUtils.TruncateAt.START);
        } else if (i10 == 2) {
            textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        } else {
            if (i10 != 3) {
                return;
            }
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    public void setNativeMaxLines(TextView textView, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1258142703")) {
            iSurgeon.surgeon$dispatch("-1258142703", new Object[]{this, textView, Integer.valueOf(i10)});
        } else if (i10 > 0) {
            textView.setMaxLines(i10);
        } else {
            textView.setMaxLines(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
        }
    }

    public void setNativeMaxWidth(TextView textView, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "901090986")) {
            iSurgeon.surgeon$dispatch("901090986", new Object[]{this, textView, Integer.valueOf(i10)});
        } else if (i10 > 0) {
            textView.setMaxWidth(i10);
        } else {
            textView.setMaxWidth(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
        }
    }

    public void setNativeText(TextView textView, CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-391405560")) {
            iSurgeon.surgeon$dispatch("-391405560", new Object[]{this, textView, charSequence});
        } else if (TextUtils.isEmpty(charSequence)) {
            textView.setText(CodeInputView.EMPTY_TEXT);
        } else {
            textView.setText(charSequence);
        }
    }

    public void setNativeTextFlags(TextView textView, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1973757278")) {
            iSurgeon.surgeon$dispatch("-1973757278", new Object[]{this, textView, Integer.valueOf(i10)});
        } else if (i10 != textView.getPaintFlags()) {
            if (i10 == 0) {
                i10 = DEFAULT_FLAGS;
            }
            textView.getPaint().setFlags(i10);
        }
    }

    public void setNativeTextFont(TextView textView, String str, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1533314362")) {
            iSurgeon.surgeon$dispatch("-1533314362", new Object[]{this, textView, str, Integer.valueOf(i10)});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (AHEngine.p() == null) {
                setNativeTextStyle(textView, i10);
                return;
            }
            Typeface typefaceA = u5.g.b().a(getFontStyle(i10), str);
            if (typefaceA == null) {
                setNativeTextStyle(textView, i10);
            } else {
                textView.setTypeface(typefaceA);
                textView.setTag(2131362122, 2);
            }
        } catch (Throwable th2) {
            setNativeTextStyle(textView, i10);
            n4.a.b(th2);
        }
    }

    public void setNativeTextGravity(TextView textView, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1676680955")) {
            iSurgeon.surgeon$dispatch("1676680955", new Object[]{this, textView, Integer.valueOf(i10)});
            return;
        }
        if (getDirection() == 1) {
            if (i10 == 0) {
                textView.setGravity(21);
                return;
            }
            if (i10 == 1) {
                textView.setGravity(17);
                return;
            } else if (i10 == 2) {
                textView.setGravity(19);
                return;
            } else {
                textView.setGravity(16);
                return;
            }
        }
        if (i10 == 0) {
            textView.setGravity(19);
            return;
        }
        if (i10 == 1) {
            textView.setGravity(17);
        } else if (i10 == 2) {
            textView.setGravity(21);
        } else {
            textView.setGravity(16);
        }
    }

    public void setNativeTextLineHeight(TextView textView, int i10, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2026127654")) {
            iSurgeon.surgeon$dispatch("-2026127654", new Object[]{this, textView, Integer.valueOf(i10), Double.valueOf(d10)});
            return;
        }
        if (d10 > 0.0d) {
            textView.setLineSpacing(0.0f, (float) d10);
            return;
        }
        if (i10 > 0) {
            if (Build.VERSION.SDK_INT >= 28) {
                textView.setLineHeight(i10);
            } else {
                Paint.FontMetrics fontMetrics = textView.getPaint().getFontMetrics();
                textView.setLineSpacing(Math.max(0.0f, i10 - (fontMetrics.descent - fontMetrics.ascent)), 1.0f);
            }
        }
    }

    public void setNativeTextStyle(TextView textView, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1219087432")) {
            iSurgeon.surgeon$dispatch("-1219087432", new Object[]{this, textView, Integer.valueOf(i10)});
        } else {
            setDefaultFromStyleNativeTextStyle(textView, i10);
        }
    }

    public void setText(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-698310181")) {
            iSurgeon.surgeon$dispatch("-698310181", new Object[]{this, charSequence});
        } else {
            this.text = charSequence;
        }
    }

    public void setTextColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1640900915")) {
            iSurgeon.surgeon$dispatch("1640900915", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.textColor = i10;
        }
    }

    public void setTextGravity(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2009808414")) {
            iSurgeon.surgeon$dispatch("2009808414", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.textGravity = i10;
        }
    }

    public void setTextPropertyBeforeCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1983116961")) {
            iSurgeon.surgeon$dispatch("-1983116961", new Object[]{this});
            return;
        }
        a aVar = this.textViewUnCommonUseProperty;
        if (aVar == null) {
            this.textViewUnCommonUseProperty = new a();
            this.hasDeepCloneTextUnCommonUseProperty = true;
        } else {
            if (this.hasDeepCloneTextUnCommonUseProperty) {
                return;
            }
            this.textViewUnCommonUseProperty = aVar.a();
            this.hasDeepCloneTextUnCommonUseProperty = true;
        }
    }

    public void setTextSize(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-412227318")) {
            iSurgeon.surgeon$dispatch("-412227318", new Object[]{this, Float.valueOf(f10)});
        } else if (f10 > 0.0f) {
            this.textSize = f10;
        } else {
            this.textSize = DEFAULT_TEXT_SIZE;
        }
    }

    public void setTextStyle(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1465270401")) {
            iSurgeon.surgeon$dispatch("1465270401", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.textStyle = i10;
        }
    }

    public void setTypefaceFinalNativeTextStyle(TextView textView, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "272298869")) {
            iSurgeon.surgeon$dispatch("272298869", new Object[]{this, textView, Integer.valueOf(i10)});
        } else {
            textView.setTag(2131362122, 1);
            textView.setTypeface(getFont(i10));
        }
    }

    public String getFont() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1281470559")) {
            return (String) iSurgeon.surgeon$dispatch("1281470559", new Object[]{this});
        }
        a aVar = this.textViewUnCommonUseProperty;
        if (aVar == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        return aVar.f5652f;
    }

    public AHETextViewWidgetNode() {
        if (DEFAULT_TEXT_SIZE == 0 && AHEngine.p() != null) {
            DEFAULT_TEXT_SIZE = o6.d.c(AHEngine.p(), 12.0f);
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
        this.textSize = DEFAULT_TEXT_SIZE;
        this.textStyle = 0;
        this.lineBreakMode = -1;
        this.textGravity = 0;
        this.maxLine = 1;
        this.maxWidth = -1;
    }
}
