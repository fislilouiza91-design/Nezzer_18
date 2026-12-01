package com.lazada.msg.ui.component.messageflow.message.ahe.widget.node;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.model.AHELayoutParamAttribute;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.framework.common.NetworkUtil;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.AHEIMRichTextCardView;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.AHEMeasuredIMRichTextCardView;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.AHENativeIMRichTextCardView;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.RichImageMoreLayout;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.RichTextMoreLayout;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.html.HtmlImageView;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.html.HtmlTextView;
import o6.e;
import p4.c;
import te.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AHEAEIMRichTextCardViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEAEIMRICHTEXTCARDVIEW_ALWAYSHIDEMORE = -768586638630472788L;
    public static final long AHEAEIMRICHTEXTCARDVIEW_BTNBACKGROUNDCOLOR = 4154918071656390741L;
    public static final long AHEAEIMRICHTEXTCARDVIEW_BTNCORNERRADIUS = -2984438305612105692L;
    public static final long AHEAEIMRICHTEXTCARDVIEW_BTNHEIGHT = 6972112617715522982L;
    public static final long AHEAEIMRICHTEXTCARDVIEW_BTNPADDINGBOTTOM = -84249888882788736L;
    public static final long AHEAEIMRICHTEXTCARDVIEW_BTNPADDINGTOP = -6767621210627511493L;
    public static final long AHEAEIMRICHTEXTCARDVIEW_BTNTEXT = 4694156044139737584L;
    public static final long AHEAEIMRICHTEXTCARDVIEW_BTNTEXTCOLOR = 7495543514243041268L;
    public static final long AHEAEIMRICHTEXTCARDVIEW_BTNTEXTISBOLD = 9044246299121242931L;
    public static final long AHEAEIMRICHTEXTCARDVIEW_BTNTEXTMAXLINE = 8847893815411123621L;
    public static final long AHEAEIMRICHTEXTCARDVIEW_BTNTEXTSIZE = -2944892577926388593L;
    public static final long AHEAEIMRICHTEXTCARDVIEW_DOWNGRADE = -7403897453598995004L;
    public static final long AHEAEIMRICHTEXTCARDVIEW_DOWNGRADEIMAGEURL = 7816480969145813474L;
    public static final long AHEAEIMRICHTEXTCARDVIEW_HTMLMAXHEIGHT = 914698199047603265L;
    public static final long AHEAEIMRICHTEXTCARDVIEW_HTMLTEXT = 3234380036921181282L;
    public static final long AHEAEIMRICHTEXTCARDVIEW_ONMORETAP = -6542389545972530274L;
    public static final long AHEAEIMRICHTEXTCARDVIEW_TEXTCOLOR = 5737767606580872653L;
    public static final long AHEAEIMRICHTEXTCARDVIEW_TEXTSIZE = 6751005219504497256L;
    public static final long AHE_WIDGET_AEIMRICHTEXTCARDVIEW = 8486006139494065264L;
    private static final boolean DEFAULT_ALWAYS_HIDE_MORE = false;
    private static final int DEFAULT_BTN_BACKGROUND_COLOR = -16777216;
    private static final int DEFAULT_BTN_CORNER_RADIUS = 0;
    private static final int DEFAULT_BTN_HEIGHT = -2;
    private static final int DEFAULT_BTN_PADDING_BOTTOM = 0;
    private static final int DEFAULT_BTN_PADDING_TOP = 0;
    private static final int DEFAULT_BTN_TEXT_COLOR = -1;
    private static final boolean DEFAULT_BTN_TEXT_IS_BOLD = false;
    private static final int DEFAULT_BTN_TEXT_MAX_LINE = 1;
    private static final int DEFAULT_BTN_TEXT_SIZE = 14;
    private static final boolean DEFAULT_DOWNGRADE = false;
    private static final int DEFAULT_HTML_MAX_HEIGHT = -2;
    private static final int DEFAULT_TEXT_COLOR = -16777216;
    private static final int DEFAULT_TEXT_SIZE = 12;
    private static final int NOT_SET = -1;
    private boolean alwaysHideMore;
    private AHELayoutParamAttribute beforeMeasureAttribute;
    private int btnBackgroundColor;
    private int btnCornerRadius;
    private int btnHeight;
    private int btnPaddingBottom;
    private int btnPaddingTop;
    private String btnText;
    private int btnTextColor;
    private boolean btnTextIsBold;
    private int btnTextMaxLine;
    private int btnTextSize;
    private boolean downgrade;
    private String downgradeImageUrl;
    private int htmlMaxHeight;
    private String htmlText;
    private boolean mButtonDirty;
    private boolean mDowngradeUrlDirty;
    private boolean mHtmlTextDirty;
    private boolean mMoreLayoutDirty;
    private boolean mTextViewDirty;

    @Nullable
    private AHEMeasuredIMRichTextCardView measuredView;
    private int textColor;
    private int textSize;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-684820781") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-684820781", new Object[]{this, obj}) : new AHEAEIMRichTextCardViewWidgetNode(null);
        }
    }

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ long a;

        public a(long j) {
            this.a = j;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1342120262")) {
                iSurgeon.surgeon$dispatch("1342120262", new Object[]{this, view});
            } else {
                AHEAEIMRichTextCardViewWidgetNode.this.postEvent(new c(this.a));
            }
        }
    }

    public /* synthetic */ AHEAEIMRichTextCardViewWidgetNode(a aVar) {
        this();
    }

    private void bindRichImageMoreLayout(RichImageMoreLayout richImageMoreLayout, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "408390651")) {
            iSurgeon.surgeon$dispatch("408390651", new Object[]{this, richImageMoreLayout, Boolean.valueOf(z)});
            return;
        }
        HtmlImageView htmlImageView = richImageMoreLayout.getHtmlImageView();
        MaterialButton moreButton = richImageMoreLayout.getMoreButton();
        if (z || this.mMoreLayoutDirty) {
            richImageMoreLayout.setContentMaxHeight(this.htmlMaxHeight);
            richImageMoreLayout.setMoreVisibility(this.alwaysHideMore ? 2 : 1);
        }
        onBindHtmlImageView(htmlImageView, z);
        onBindMoreButton(moreButton, z);
    }

    private void bindRichTextMoreLayout(RichTextMoreLayout richTextMoreLayout, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313734297")) {
            iSurgeon.surgeon$dispatch("1313734297", new Object[]{this, richTextMoreLayout, Boolean.valueOf(z)});
            return;
        }
        HtmlTextView htmlTextView = richTextMoreLayout.getHtmlTextView();
        MaterialButton moreButton = richTextMoreLayout.getMoreButton();
        if (z || this.mMoreLayoutDirty) {
            richTextMoreLayout.setContentMaxHeight(this.htmlMaxHeight);
            richTextMoreLayout.setMoreVisibility(this.alwaysHideMore ? 2 : 0);
        }
        onBindHtmlTextView(htmlTextView, z);
        onBindMoreButton(moreButton, z);
    }

    private void bindView(AHEIMRichTextCardView aHEIMRichTextCardView, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "610819140")) {
            iSurgeon.surgeon$dispatch("610819140", new Object[]{this, aHEIMRichTextCardView, Boolean.valueOf(z)});
        } else if (this.downgrade) {
            aHEIMRichTextCardView.setDowngrade(true);
            bindRichImageMoreLayout(aHEIMRichTextCardView.getRichImageMoreLayout(), z);
        } else {
            aHEIMRichTextCardView.setDowngrade(false);
            bindRichTextMoreLayout(aHEIMRichTextCardView.getRichTextMoreLayout(), z);
        }
    }

    private void onBindHtmlImageView(HtmlImageView htmlImageView, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416159604")) {
            iSurgeon.surgeon$dispatch("1416159604", new Object[]{this, htmlImageView, Boolean.valueOf(z)});
        } else if (z || this.mDowngradeUrlDirty) {
            g.h(htmlImageView.getContext()).q(htmlImageView, RequestParams.p().O0(this.downgradeImageUrl).d0(true));
        }
    }

    private void onBindHtmlTextView(HtmlTextView htmlTextView, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1144452804")) {
            iSurgeon.surgeon$dispatch("-1144452804", new Object[]{this, htmlTextView, Boolean.valueOf(z)});
            return;
        }
        if (z || this.mTextViewDirty) {
            int currentTextColor = htmlTextView.getCurrentTextColor();
            int i = this.textColor;
            if (currentTextColor != i) {
                htmlTextView.setTextColor(i);
            }
            if (this.textSize == -1) {
                htmlTextView.setTextSize(12.0f);
            } else {
                float textSize = htmlTextView.getTextSize();
                int i2 = this.textSize;
                if (textSize != i2) {
                    htmlTextView.setTextSize(0, i2);
                }
            }
            if (z || this.mHtmlTextDirty) {
                htmlTextView.setHtmlText(this.htmlText);
            }
        }
    }

    private void onBindMoreButton(MaterialButton materialButton, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "485417896")) {
            iSurgeon.surgeon$dispatch("485417896", new Object[]{this, materialButton, Boolean.valueOf(z)});
            return;
        }
        if (z || this.mButtonDirty) {
            ViewGroup.LayoutParams layoutParams = materialButton.getLayoutParams();
            int i = layoutParams.height;
            int i2 = this.btnHeight;
            if (i != i2) {
                layoutParams.height = i2;
                materialButton.setLayoutParams(layoutParams);
            }
            int cornerRadius = materialButton.getCornerRadius();
            int i3 = this.btnCornerRadius;
            if (cornerRadius != i3) {
                materialButton.setCornerRadius(i3);
            }
            if (this.btnPaddingTop != materialButton.getPaddingTop() || this.btnPaddingBottom != materialButton.getPaddingBottom()) {
                materialButton.setPadding(materialButton.getPaddingLeft(), this.btnPaddingTop, materialButton.getPaddingRight(), this.btnPaddingBottom);
            }
            materialButton.setBackgroundColor(this.btnBackgroundColor);
            int currentTextColor = materialButton.getCurrentTextColor();
            int i4 = this.btnTextColor;
            if (currentTextColor != i4) {
                materialButton.setTextColor(i4);
            }
            if (this.btnTextSize == -1) {
                materialButton.setTextSize(14.0f);
            } else {
                float textSize = materialButton.getTextSize();
                int i5 = this.btnTextSize;
                if (textSize != i5) {
                    materialButton.setTextSize(0, i5);
                }
            }
            int i6 = this.btnTextMaxLine;
            if (i6 <= 0) {
                materialButton.setMaxLines(NetworkUtil.UNAVAILABLE);
            } else {
                materialButton.setMaxLines(i6);
            }
            materialButton.setTypeface(null, this.btnTextIsBold ? 1 : 0);
            materialButton.setText(this.btnText);
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1775492668") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1775492668", new Object[]{this, obj}) : new AHEAEIMRichTextCardViewWidgetNode();
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1537499860")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1537499860", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_BTNBACKGROUNDCOLOR) {
            return -16777216;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_BTNPADDINGTOP) {
            return 0;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_BTNHEIGHT || j == AHEAEIMRICHTEXTCARDVIEW_HTMLMAXHEIGHT) {
            return -2;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_TEXTCOLOR) {
            return -16777216;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_TEXTSIZE || j == AHEAEIMRICHTEXTCARDVIEW_BTNTEXTCOLOR) {
            return -1;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_BTNTEXTISBOLD || j == AHEAEIMRICHTEXTCARDVIEW_BTNCORNERRADIUS) {
            return 0;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_BTNTEXTMAXLINE) {
            return 1;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_BTNPADDINGBOTTOM) {
            return 0;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_BTNTEXTSIZE) {
            return -1;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_DOWNGRADE || j == AHEAEIMRICHTEXTCARDVIEW_ALWAYSHIDEMORE) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public String getDefaultValueForStringAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "939906553")) {
            return (String) iSurgeon.surgeon$dispatch("939906553", new Object[]{this, Long.valueOf(j)});
        }
        return (j == AHEAEIMRICHTEXTCARDVIEW_DOWNGRADEIMAGEURL || j == AHEAEIMRICHTEXTCARDVIEW_HTMLTEXT || j == AHEAEIMRICHTEXTCARDVIEW_BTNTEXT) ? "" : super.getDefaultValueForStringAttr(j);
    }

    public void onBeforeMeasure(AHEIMRichTextCardView aHEIMRichTextCardView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1559218472")) {
            iSurgeon.surgeon$dispatch("-1559218472", new Object[]{this, aHEIMRichTextCardView});
            return;
        }
        resetMeasuredView(aHEIMRichTextCardView);
        this.beforeMeasureAttribute.widthAttr = getLayoutWidth();
        this.beforeMeasureAttribute.heightAttr = getLayoutHeight();
        this.beforeMeasureAttribute.weightAttr = getWeight();
        int layoutGravity = getLayoutGravity();
        AHELayoutParamAttribute aHELayoutParamAttribute = this.beforeMeasureAttribute;
        if (layoutGravity != aHELayoutParamAttribute.oldGravity) {
            aHELayoutParamAttribute.layoutGravityAttr = e.a(AHEWidgetNode.getAbsoluteGravity(layoutGravity, getDirection()));
            this.beforeMeasureAttribute.oldGravity = layoutGravity;
        }
        AHELayout parentWidget = getParentWidget();
        ViewGroup.LayoutParams layoutParams = aHEIMRichTextCardView.getLayoutParams();
        aHEIMRichTextCardView.setLayoutParams(layoutParams == null ? parentWidget.generateLayoutParams(this.beforeMeasureAttribute) : parentWidget.generateLayoutParams(this.beforeMeasureAttribute, layoutParams));
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "5232816")) {
            iSurgeon.surgeon$dispatch("5232816", new Object[]{this, context, view, Long.valueOf(j)});
            return;
        }
        if (j != AHEAEIMRICHTEXTCARDVIEW_ONMORETAP) {
            super.onBindEvent(context, view, j);
        } else if (view instanceof AHEIMRichTextCardView) {
            AHEIMRichTextCardView aHEIMRichTextCardView = (AHEIMRichTextCardView) view;
            View.OnClickListener aVar = new a(j);
            aHEIMRichTextCardView.getRichTextMoreLayout().getMoreButton().setOnClickListener(aVar);
            aHEIMRichTextCardView.getRichImageMoreLayout().getMoreButton().setOnClickListener(aVar);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2128567096")) {
            iSurgeon.surgeon$dispatch("-2128567096", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEIMRichTextCardViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAEIMRichTextCardViewWidgetNode aHEAEIMRichTextCardViewWidgetNode = (AHEAEIMRichTextCardViewWidgetNode) aHEWidgetNode;
        this.textSize = aHEAEIMRichTextCardViewWidgetNode.textSize;
        this.btnText = aHEAEIMRichTextCardViewWidgetNode.btnText;
        this.btnTextColor = aHEAEIMRichTextCardViewWidgetNode.btnTextColor;
        this.downgradeImageUrl = aHEAEIMRichTextCardViewWidgetNode.downgradeImageUrl;
        this.btnHeight = aHEAEIMRichTextCardViewWidgetNode.btnHeight;
        this.htmlMaxHeight = aHEAEIMRichTextCardViewWidgetNode.htmlMaxHeight;
        this.btnTextSize = aHEAEIMRichTextCardViewWidgetNode.btnTextSize;
        this.downgrade = aHEAEIMRichTextCardViewWidgetNode.downgrade;
        this.textColor = aHEAEIMRichTextCardViewWidgetNode.textColor;
        this.btnTextMaxLine = aHEAEIMRichTextCardViewWidgetNode.btnTextMaxLine;
        this.btnBackgroundColor = aHEAEIMRichTextCardViewWidgetNode.btnBackgroundColor;
        this.btnTextIsBold = aHEAEIMRichTextCardViewWidgetNode.btnTextIsBold;
        this.btnCornerRadius = aHEAEIMRichTextCardViewWidgetNode.btnCornerRadius;
        this.btnPaddingTop = aHEAEIMRichTextCardViewWidgetNode.btnPaddingTop;
        this.htmlText = aHEAEIMRichTextCardViewWidgetNode.htmlText;
        this.btnPaddingBottom = aHEAEIMRichTextCardViewWidgetNode.btnPaddingBottom;
        this.alwaysHideMore = aHEAEIMRichTextCardViewWidgetNode.alwaysHideMore;
        this.mTextViewDirty = true;
        this.mHtmlTextDirty = true;
        this.mMoreLayoutDirty = true;
        this.mButtonDirty = true;
        this.mDowngradeUrlDirty = true;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-970060280") ? (View) iSurgeon.surgeon$dispatch("-970060280", new Object[]{this, context}) : new AHENativeIMRichTextCardView(context);
    }

    @SuppressLint({"WrongCall"})
    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1981522313")) {
            iSurgeon.surgeon$dispatch("1981522313", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == 1073741824) {
            setMeasuredDimension(i, i2);
            return;
        }
        if (this.measuredView == null) {
            this.measuredView = new AHEMeasuredIMRichTextCardView(getAHERuntimeContext().q(), this);
        }
        if (this.beforeMeasureAttribute == null) {
            this.beforeMeasureAttribute = new AHELayoutParamAttribute();
        }
        this.measuredView.suppressLayout(true);
        onBeforeMeasure(this.measuredView);
        this.measuredView.suppressLayout(false);
        this.measuredView.onMeasure(i, i2);
        setMeasuredDimension(this.measuredView.getMeasuredWidthAndState(), this.measuredView.getMeasuredHeightAndState());
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1975597298")) {
            iSurgeon.surgeon$dispatch("1975597298", new Object[]{this, context, view});
        } else if (view instanceof AHEIMRichTextCardView) {
            view.setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
            bindView((AHEIMRichTextCardView) view, true);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "883875575")) {
            iSurgeon.surgeon$dispatch("883875575", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_BTNBACKGROUNDCOLOR) {
            this.btnBackgroundColor = i;
            this.mButtonDirty = true;
            return;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_BTNPADDINGTOP) {
            this.btnPaddingTop = i;
            this.mButtonDirty = true;
            return;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_BTNHEIGHT) {
            this.btnHeight = i;
            this.mButtonDirty = true;
            return;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_HTMLMAXHEIGHT) {
            this.htmlMaxHeight = i;
            this.mMoreLayoutDirty = true;
            return;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_TEXTCOLOR) {
            this.textColor = i;
            this.mTextViewDirty = true;
            return;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_TEXTSIZE) {
            this.textSize = i;
            this.mTextViewDirty = true;
            return;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_BTNTEXTCOLOR) {
            this.btnTextColor = i;
            this.mButtonDirty = true;
            return;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_BTNTEXTISBOLD) {
            this.btnTextIsBold = i != 0;
            this.mButtonDirty = true;
            return;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_BTNCORNERRADIUS) {
            this.btnCornerRadius = i;
            this.mButtonDirty = true;
            return;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_BTNTEXTMAXLINE) {
            this.btnTextMaxLine = i;
            this.mButtonDirty = true;
            return;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_BTNPADDINGBOTTOM) {
            this.btnPaddingBottom = i;
            this.mButtonDirty = true;
            return;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_BTNTEXTSIZE) {
            this.btnTextSize = i;
            this.mButtonDirty = true;
            return;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_ALWAYSHIDEMORE) {
            this.alwaysHideMore = i != 0;
            this.mMoreLayoutDirty = true;
        } else {
            if (j != AHEAEIMRICHTEXTCARDVIEW_DOWNGRADE) {
                super.onSetIntAttribute(j, i);
                return;
            }
            this.downgrade = i != 0;
            this.mDowngradeUrlDirty = true;
            this.mButtonDirty = true;
            this.mMoreLayoutDirty = true;
            this.mTextViewDirty = true;
            this.mHtmlTextDirty = true;
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1419273068")) {
            iSurgeon.surgeon$dispatch("-1419273068", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == AHEAEIMRICHTEXTCARDVIEW_HTMLTEXT) {
            this.htmlText = str;
            this.mHtmlTextDirty = true;
            this.mTextViewDirty = true;
        } else if (j == AHEAEIMRICHTEXTCARDVIEW_BTNTEXT) {
            this.btnText = str;
            this.mButtonDirty = true;
        } else {
            if (j != AHEAEIMRICHTEXTCARDVIEW_DOWNGRADEIMAGEURL) {
                super.onSetStringAttribute(j, str);
                return;
            }
            this.downgradeImageUrl = str;
            this.mDowngradeUrlDirty = true;
            this.mButtonDirty = true;
            this.mMoreLayoutDirty = true;
            this.mTextViewDirty = true;
            this.mHtmlTextDirty = true;
        }
    }

    public void resetMeasuredView(AHEIMRichTextCardView aHEIMRichTextCardView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1055091170")) {
            iSurgeon.surgeon$dispatch("-1055091170", new Object[]{this, aHEIMRichTextCardView});
            return;
        }
        aHEIMRichTextCardView.setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        if (this.mTextViewDirty || this.mHtmlTextDirty || this.mMoreLayoutDirty || this.mButtonDirty || this.mDowngradeUrlDirty) {
            bindView(aHEIMRichTextCardView, false);
            this.mTextViewDirty = false;
            this.mHtmlTextDirty = false;
            this.mMoreLayoutDirty = false;
            this.mButtonDirty = false;
            this.mDowngradeUrlDirty = false;
        }
    }

    private AHEAEIMRichTextCardViewWidgetNode() {
        this.textSize = -1;
        this.textColor = -16777216;
        this.htmlMaxHeight = -2;
        this.htmlText = "";
        this.btnHeight = -2;
        this.btnCornerRadius = 0;
        this.btnPaddingTop = 0;
        this.btnPaddingBottom = 0;
        this.btnBackgroundColor = -16777216;
        this.btnTextColor = -1;
        this.btnTextSize = -1;
        this.btnTextMaxLine = 1;
        this.btnTextIsBold = false;
        this.btnText = "";
        this.downgrade = false;
        this.downgradeImageUrl = "";
        this.alwaysHideMore = false;
        this.mTextViewDirty = false;
        this.mHtmlTextDirty = false;
        this.mMoreLayoutDirty = false;
        this.mButtonDirty = false;
        this.mDowngradeUrlDirty = false;
    }
}
