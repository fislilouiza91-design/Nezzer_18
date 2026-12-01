package com.aliexpress.component.ahe.view.ai;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAICountDownWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_COUNT_DOWN_CURRENT_TIMESTAMP = -6055769930774188089L;
    public static final long AHE_COUNT_DOWN_END_TEXT = 4804791587174250339L;
    public static final long AHE_COUNT_DOWN_FORMAT = 9203678323266895L;
    public static final long AHE_COUNT_DOWN_PREFIX_TEXT = 1675538150673624637L;
    public static final long AHE_COUNT_DOWN_SPLIT_DAYS = 8681854674686178502L;
    public static final long AHE_COUNT_DOWN_TIMESTAMP = 8063841218935155677L;
    public static final long AHE_COUNT_DOWN_WIDGET_NODE = 6402244037248630474L;
    public static final long AHE_END_STYLE_BACKGROUND = 4492592620409958618L;
    public static final long AHE_END_STYLE_BACKGROUND_COLOR = -5859405351347090210L;
    public static final long AHE_END_STYLE_BORDER_BOTTOM_LEFT_RADIUS = -3485447043577087060L;
    public static final long AHE_END_STYLE_BORDER_BOTTOM_RIGHT_RADIUS = 8602586128317962304L;
    public static final long AHE_END_STYLE_BORDER_COLOR = 9115414540182461752L;
    public static final long AHE_END_STYLE_BORDER_RADIUS = -8045135340637987678L;
    public static final long AHE_END_STYLE_BORDER_STYLE = 9116636950799713098L;
    public static final long AHE_END_STYLE_BORDER_TOP_LEFT_RADIUS = 5604410403067896935L;
    public static final long AHE_END_STYLE_BORDER_TOP_RIGHT_RADIUS = -3115527951440835365L;
    public static final long AHE_END_STYLE_BORDER_WIDTH = 9116722836519505977L;
    public static final long AHE_END_STYLE_COLOR = 472899016093189588L;
    public static final long AHE_END_STYLE_FONT_FAMILY = -3377777416710668589L;
    public static final long AHE_END_STYLE_FONT_SIZE = -6246965919447214070L;
    public static final long AHE_END_STYLE_FONT_WEIGHT = 6624091717438279641L;
    public static final long AHE_END_STYLE_HEIGHT = 423943133111514927L;
    public static final long AHE_END_STYLE_MARGIN_BOTTOM = 7325474180704964015L;
    public static final long AHE_END_STYLE_MARGIN_LEFT = -1069895403234013757L;
    public static final long AHE_END_STYLE_MARGIN_RIGHT = 2180356589074956087L;
    public static final long AHE_END_STYLE_MARGIN_TOP = -350165903609264534L;
    public static final long AHE_END_STYLE_PADDING_BOTTOM = 6842452580761552137L;
    public static final long AHE_END_STYLE_PADDING_LEFT = -7749440015787929827L;
    public static final long AHE_END_STYLE_PADDING_RIGHT = -7096064994472256623L;
    public static final long AHE_END_STYLE_PADDING_TOP = 2536044462464478404L;
    public static final long AHE_END_STYLE_TEXT_DECORATION_LINE = -7306740109378905833L;
    public static final long AHE_END_STYLE_WIDTH = 474326920234547413L;
    public static final long AHE_ITEM_STYLE_BACKGROUND = -1260493320041420717L;
    public static final long AHE_ITEM_STYLE_BACKGROUND_COLOR = -5134672691257645481L;
    public static final long AHE_ITEM_STYLE_BORDER_BOTTOM_LEFT_RADIUS = -2792830253565651382L;
    public static final long AHE_ITEM_STYLE_BORDER_BOTTOM_RIGHT_RADIUS = -5316263801950043957L;
    public static final long AHE_ITEM_STYLE_BORDER_COLOR = -2532348449544270159L;
    public static final long AHE_ITEM_STYLE_BORDER_RADIUS = 1700821709485033499L;
    public static final long AHE_ITEM_STYLE_BORDER_STYLE = -2385788372680215357L;
    public static final long AHE_ITEM_STYLE_BORDER_TOP_LEFT_RADIUS = 4068344810519061984L;
    public static final long AHE_ITEM_STYLE_BORDER_TOP_RIGHT_RADIUS = -6807560933190317996L;
    public static final long AHE_ITEM_STYLE_BORDER_WIDTH = -2349587787123703374L;
    public static final long AHE_ITEM_STYLE_COLOR = 4494489835637365581L;
    public static final long AHE_ITEM_STYLE_FONT_FAMILY = 4783844658046416460L;
    public static final long AHE_ITEM_STYLE_FONT_SIZE = 7046903734721092483L;
    public static final long AHE_ITEM_STYLE_FONT_WEIGHT = 5093303896946116434L;
    public static final long AHE_ITEM_STYLE_HEIGHT = 7272611690783344296L;
    public static final long AHE_ITEM_STYLE_MARGIN_BOTTOM = -2473531212490933976L;
    public static final long AHE_ITEM_STYLE_MARGIN_LEFT = -5478745451915393732L;
    public static final long AHE_ITEM_STYLE_MARGIN_RIGHT = -8506599396839509840L;
    public static final long AHE_ITEM_STYLE_MARGIN_TOP = -2004489300518632477L;
    public static final long AHE_ITEM_STYLE_PADDING_BOTTOM = -6867197563036194174L;
    public static final long AHE_ITEM_STYLE_PADDING_LEFT = 5598776792446451862L;
    public static final long AHE_ITEM_STYLE_PADDING_RIGHT = 7309522411178788618L;
    public static final long AHE_ITEM_STYLE_PADDING_TOP = 1967772891495048253L;
    public static final long AHE_ITEM_STYLE_TEXT_DECORATION_LINE = 1403212619655471248L;
    public static final long AHE_ITEM_STYLE_WIDTH = 4497345556773047886L;
    public static final long AHE_SPLIT_STYLE_BACKGROUND = 6873203688470509265L;
    public static final long AHE_SPLIT_STYLE_BACKGROUND_COLOR = -3948192539953811499L;
    public static final long AHE_SPLIT_STYLE_BORDER_BOTTOM_LEFT_RADIUS = 6509129671196035305L;
    public static final long AHE_SPLIT_STYLE_BORDER_BOTTOM_RIGHT_RADIUS = 7477229191630156659L;
    public static final long AHE_SPLIT_STYLE_BORDER_COLOR = -1797382884601013201L;
    public static final long AHE_SPLIT_STYLE_BORDER_RADIUS = 9181272414531261593L;
    public static final long AHE_SPLIT_STYLE_BORDER_STYLE = -1504262800758160831L;
    public static final long AHE_SPLIT_STYLE_BORDER_TOP_LEFT_RADIUS = -2380981524576261282L;
    public static final long AHE_SPLIT_STYLE_BORDER_TOP_RIGHT_RADIUS = -2248533960284762926L;
    public static final long AHE_SPLIT_STYLE_BORDER_WIDTH = -1431861646906912976L;
    public static final long AHE_SPLIT_STYLE_COLOR = -1998596232724173109L;
    public static final long AHE_SPLIT_STYLE_FONT_FAMILY = -213648361296460598L;
    public static final long AHE_SPLIT_STYLE_FONT_SIZE = 8699443647255702529L;
    public static final long AHE_SPLIT_STYLE_FONT_WEIGHT = 441298635578725840L;
    public static final long AHE_SPLIT_STYLE_HEIGHT = 7913260126606678310L;
    public static final long AHE_SPLIT_STYLE_MARGIN_BOTTOM = 660510970652444070L;
    public static final long AHE_SPLIT_STYLE_MARGIN_LEFT = 3948541133467849658L;
    public static final long AHE_SPLIT_STYLE_MARGIN_RIGHT = -7213566181477024210L;
    public static final long AHE_SPLIT_STYLE_MARGIN_TOP = -2716205062204730527L;
    public static final long AHE_SPLIT_STYLE_PADDING_BOTTOM = -6269750830479837696L;
    public static final long AHE_SPLIT_STYLE_PADDING_LEFT = 7676734393702878740L;
    public static final long AHE_SPLIT_STYLE_PADDING_RIGHT = -8928603629524659320L;
    public static final long AHE_SPLIT_STYLE_PADDING_TOP = -3102303091427937605L;
    public static final long AHE_SPLIT_STYLE_TEXT_DECORATION_LINE = 608052883171550990L;
    public static final long AHE_SPLIT_STYLE_WIDTH = -1998514463033400884L;
    private AHEWidgetNode.d endStyleBackground;
    private int endStyleBackgroundColor;
    private int endStyleBorderBottomLeftRadius;
    private int endStyleBorderBottomRightRadius;
    private int endStyleBorderColor;
    private int endStyleBorderStyle;
    private int endStyleBorderTopLeftRadius;
    private int endStyleBorderTopRightRadius;
    private int endStyleBorderWidth;
    private int endStyleColor;
    private int endStyleFontSize;
    private int endStyleFontWeight;
    private int endStyleHeight;
    private int endStyleMarginBottom;
    private int endStyleMarginLeft;
    private int endStyleMarginRight;
    private int endStyleMarginTop;
    private int endStylePaddingBottom;
    private int endStylePaddingLeft;
    private int endStylePaddingRight;
    private int endStylePaddingTop;
    private int endStyleTextDecorationLine;
    private int endStyleWidth;
    private String endText;
    private AHEWidgetNode.d itemStyleBackground;
    private int itemStyleBackgroundColor;
    private int itemStyleBorderBottomLeftRadius;
    private int itemStyleBorderBottomRightRadius;
    private int itemStyleBorderColor;
    private int itemStyleBorderStyle;
    private int itemStyleBorderTopLeftRadius;
    private int itemStyleBorderTopRightRadius;
    private int itemStyleBorderWidth;
    private int itemStyleColor;
    private int itemStyleFontSize;
    private int itemStyleFontWeight;
    private int itemStyleHeight;
    private int itemStyleMarginBottom;
    private int itemStyleMarginLeft;
    private int itemStyleMarginRight;
    private int itemStyleMarginTop;
    private int itemStylePaddingBottom;
    private int itemStylePaddingLeft;
    private int itemStylePaddingRight;
    private int itemStylePaddingTop;
    private int itemStyleTextDecorationLine;
    private int itemStyleWidth;
    private CountdownView mHelperView;
    private String prefixText;
    private int splitDays;
    private AHEWidgetNode.d splitStyleBackground;
    private int splitStyleBackgroundColor;
    private int splitStyleBorderBottomLeftRadius;
    private int splitStyleBorderBottomRightRadius;
    private int splitStyleBorderColor;
    private int splitStyleBorderStyle;
    private int splitStyleBorderTopLeftRadius;
    private int splitStyleBorderTopRightRadius;
    private int splitStyleBorderWidth;
    private int splitStyleColor;
    private int splitStyleFontSize;
    private int splitStyleFontWeight;
    private int splitStyleHeight;
    private int splitStyleMarginBottom;
    private int splitStyleMarginLeft;
    private int splitStyleMarginRight;
    private int splitStyleMarginTop;
    private int splitStylePaddingBottom;
    private int splitStylePaddingLeft;
    private int splitStylePaddingRight;
    private int splitStylePaddingTop;
    private int splitStyleTextDecorationLine;
    private int splitStyleWidth;
    private long timestamp = 0;
    private long currentTimestamp = -1;
    private String format = "hh:mm:ss";
    private String splitStyleFontFamily = "regular";
    private String itemStyleFontFamily = "regular";
    private String endStyleFontFamily = "regular";

    @WidgetNode(id = AHEAICountDownWidgetNode.AHE_COUNT_DOWN_WIDGET_NODE)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1707764559") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1707764559", new Object[]{this, obj}) : new AHEAICountDownWidgetNode();
        }
    }

    public class a implements kv1.a<l> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final Object invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1657270816")) {
                return (l) iSurgeon.surgeon$dispatch("-1657270816", new Object[]{this});
            }
            AHEAICountDownWidgetNode.this.postEvent(new com.aliexpress.component.ahe.view.ai.a(3884612375290581280L));
            return null;
        }
    }

    private CountdownView.a buildEndStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "947285188") ? (CountdownView.a) iSurgeon.surgeon$dispatch("947285188", new Object[]{this}) : new CountdownView.a(this.endStyleWidth, this.endStyleHeight, this.endStylePaddingTop, this.endStylePaddingLeft, this.endStylePaddingRight, this.endStylePaddingBottom, this.endStyleMarginTop, this.endStyleMarginLeft, this.endStyleMarginRight, this.endStyleMarginBottom, this.endStyleFontSize, this.endStyleColor, this.endStyleFontWeight, this.endStyleTextDecorationLine, this.endStyleBackground, this.endStyleBackgroundColor, this.endStyleBorderWidth, this.endStyleBorderStyle, this.endStyleBorderColor, this.endStyleBorderTopLeftRadius, this.endStyleBorderTopRightRadius, this.endStyleBorderBottomLeftRadius, this.endStyleBorderBottomRightRadius, this.endStyleFontFamily);
    }

    private CountdownView.a buildItemStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-323595474") ? (CountdownView.a) iSurgeon.surgeon$dispatch("-323595474", new Object[]{this}) : new CountdownView.a(this.itemStyleWidth, this.itemStyleHeight, this.itemStylePaddingTop, this.itemStylePaddingLeft, this.itemStylePaddingRight, this.itemStylePaddingBottom, this.itemStyleMarginTop, this.itemStyleMarginLeft, this.itemStyleMarginRight, this.itemStyleMarginBottom, this.itemStyleFontSize, this.itemStyleColor, this.itemStyleFontWeight, this.itemStyleTextDecorationLine, this.itemStyleBackground, this.itemStyleBackgroundColor, this.itemStyleBorderWidth, this.itemStyleBorderStyle, this.itemStyleBorderColor, this.itemStyleBorderTopLeftRadius, this.itemStyleBorderTopRightRadius, this.itemStyleBorderBottomLeftRadius, this.itemStyleBorderBottomRightRadius, this.itemStyleFontFamily);
    }

    private CountdownView.a buildSplitStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "823170597") ? (CountdownView.a) iSurgeon.surgeon$dispatch("823170597", new Object[]{this}) : new CountdownView.a(this.splitStyleWidth, this.splitStyleHeight, this.splitStylePaddingTop, this.splitStylePaddingLeft, this.splitStylePaddingRight, this.splitStylePaddingBottom, this.splitStyleMarginTop, this.splitStyleMarginLeft, this.splitStyleMarginRight, this.splitStyleMarginBottom, this.splitStyleFontSize, this.splitStyleColor, this.splitStyleFontWeight, this.splitStyleTextDecorationLine, this.splitStyleBackground, this.splitStyleBackgroundColor, this.splitStyleBorderWidth, this.splitStyleBorderStyle, this.splitStyleBorderColor, this.splitStyleBorderTopLeftRadius, this.splitStyleBorderTopRightRadius, this.splitStyleBorderBottomLeftRadius, this.splitStyleBorderBottomRightRadius, this.splitStyleFontFamily);
    }

    private void render(CountdownView countdownView) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1222290968")) {
            iSurgeon.surgeon$dispatch("1222290968", new Object[]{this, countdownView});
            return;
        }
        long jC = this.currentTimestamp;
        if (jC == -1) {
            jC = pm0.b.c();
        }
        if (this.timestamp - jC <= 0 && (str = this.endText) != null && !str.isEmpty()) {
            countdownView.showEndText(new CountdownView.b.a().g(this.timestamp).b(this.currentTimestamp).h(buildEndStyle()).c(this.endText).a());
            return;
        }
        CountdownView.b.a aVarH = new CountdownView.b.a().g(this.timestamp).b(this.currentTimestamp).i(buildItemStyle()).j(buildSplitStyle()).h(buildEndStyle());
        String str2 = this.format;
        if (str2 != null) {
            aVarH.d(str2);
        }
        String str3 = this.prefixText;
        if (str3 != null) {
            aVarH.e(str3);
        }
        String str4 = this.endText;
        if (str4 != null) {
            aVarH.c(str4);
        }
        int i = this.splitDays;
        if (i != 0) {
            aVarH.f(i);
        }
        countdownView.render(aVarH.a());
    }

    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1484394168") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1484394168", new Object[]{this, obj}) : new AHEAICountDownWidgetNode();
    }

    public long getDefaultValueForLongAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "975075298")) {
            return ((Long) iSurgeon.surgeon$dispatch("975075298", new Object[]{this, Long.valueOf(j)})).longValue();
        }
        if (j == AHE_COUNT_DOWN_CURRENT_TIMESTAMP) {
            return -1L;
        }
        return super.getDefaultValueForLongAttr(j);
    }

    public String getDefaultValueForStringAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1483449085")) {
            return (String) iSurgeon.surgeon$dispatch("1483449085", new Object[]{this, Long.valueOf(j)});
        }
        return j == AHE_COUNT_DOWN_FORMAT ? "hh:mm:ss" : super.getDefaultValueForStringAttr(j);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "489435316")) {
            iSurgeon.surgeon$dispatch("489435316", new Object[]{this, context, view, Long.valueOf(j)});
            return;
        }
        if (view == null || !(view instanceof CountdownView)) {
            return;
        }
        if (j == 3884612375290581280L) {
            ((CountdownView) view).setOnComplete(new a());
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "247930436")) {
            iSurgeon.surgeon$dispatch("247930436", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        super.onClone(aHEWidgetNode, z);
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAICountDownWidgetNode)) {
            return;
        }
        AHEAICountDownWidgetNode aHEAICountDownWidgetNode = (AHEAICountDownWidgetNode) aHEWidgetNode;
        this.timestamp = aHEAICountDownWidgetNode.timestamp;
        this.currentTimestamp = aHEAICountDownWidgetNode.currentTimestamp;
        this.format = aHEAICountDownWidgetNode.format;
        this.prefixText = aHEAICountDownWidgetNode.prefixText;
        this.endText = aHEAICountDownWidgetNode.endText;
        this.splitDays = aHEAICountDownWidgetNode.splitDays;
        this.itemStyleWidth = aHEAICountDownWidgetNode.itemStyleWidth;
        this.itemStyleHeight = aHEAICountDownWidgetNode.itemStyleHeight;
        this.itemStylePaddingTop = aHEAICountDownWidgetNode.itemStylePaddingTop;
        this.itemStylePaddingLeft = aHEAICountDownWidgetNode.itemStylePaddingLeft;
        this.itemStylePaddingRight = aHEAICountDownWidgetNode.itemStylePaddingRight;
        this.itemStylePaddingBottom = aHEAICountDownWidgetNode.itemStylePaddingBottom;
        this.itemStyleMarginTop = aHEAICountDownWidgetNode.itemStyleMarginTop;
        this.itemStyleMarginLeft = aHEAICountDownWidgetNode.itemStyleMarginLeft;
        this.itemStyleMarginRight = aHEAICountDownWidgetNode.itemStyleMarginRight;
        this.itemStyleMarginBottom = aHEAICountDownWidgetNode.itemStyleMarginBottom;
        this.itemStyleFontSize = aHEAICountDownWidgetNode.itemStyleFontSize;
        this.itemStyleColor = aHEAICountDownWidgetNode.itemStyleColor;
        this.itemStyleFontWeight = aHEAICountDownWidgetNode.itemStyleFontWeight;
        this.itemStyleTextDecorationLine = aHEAICountDownWidgetNode.itemStyleTextDecorationLine;
        this.itemStyleBackground = aHEAICountDownWidgetNode.itemStyleBackground;
        this.itemStyleBackgroundColor = aHEAICountDownWidgetNode.itemStyleBackgroundColor;
        this.itemStyleBorderWidth = aHEAICountDownWidgetNode.itemStyleBorderWidth;
        this.itemStyleBorderStyle = aHEAICountDownWidgetNode.itemStyleBorderStyle;
        this.itemStyleBorderColor = aHEAICountDownWidgetNode.itemStyleBorderColor;
        this.itemStyleBorderTopLeftRadius = aHEAICountDownWidgetNode.itemStyleBorderTopLeftRadius;
        this.itemStyleBorderTopRightRadius = aHEAICountDownWidgetNode.itemStyleBorderTopRightRadius;
        this.itemStyleBorderBottomLeftRadius = aHEAICountDownWidgetNode.itemStyleBorderBottomLeftRadius;
        this.itemStyleBorderBottomRightRadius = aHEAICountDownWidgetNode.itemStyleBorderBottomRightRadius;
        this.splitStyleWidth = aHEAICountDownWidgetNode.splitStyleWidth;
        this.splitStyleHeight = aHEAICountDownWidgetNode.splitStyleHeight;
        this.splitStylePaddingTop = aHEAICountDownWidgetNode.splitStylePaddingTop;
        this.splitStylePaddingLeft = aHEAICountDownWidgetNode.splitStylePaddingLeft;
        this.splitStylePaddingRight = aHEAICountDownWidgetNode.splitStylePaddingRight;
        this.splitStylePaddingBottom = aHEAICountDownWidgetNode.splitStylePaddingBottom;
        this.splitStyleMarginTop = aHEAICountDownWidgetNode.splitStyleMarginTop;
        this.splitStyleMarginLeft = aHEAICountDownWidgetNode.splitStyleMarginLeft;
        this.splitStyleMarginRight = aHEAICountDownWidgetNode.splitStyleMarginRight;
        this.splitStyleMarginBottom = aHEAICountDownWidgetNode.splitStyleMarginBottom;
        this.splitStyleFontSize = aHEAICountDownWidgetNode.splitStyleFontSize;
        this.splitStyleColor = aHEAICountDownWidgetNode.splitStyleColor;
        this.splitStyleFontWeight = aHEAICountDownWidgetNode.splitStyleFontWeight;
        this.splitStyleTextDecorationLine = aHEAICountDownWidgetNode.splitStyleTextDecorationLine;
        this.splitStyleBackground = aHEAICountDownWidgetNode.splitStyleBackground;
        this.splitStyleBackgroundColor = aHEAICountDownWidgetNode.splitStyleBackgroundColor;
        this.splitStyleBorderWidth = aHEAICountDownWidgetNode.splitStyleBorderWidth;
        this.splitStyleBorderStyle = aHEAICountDownWidgetNode.splitStyleBorderStyle;
        this.splitStyleBorderColor = aHEAICountDownWidgetNode.splitStyleBorderColor;
        this.splitStyleBorderTopLeftRadius = aHEAICountDownWidgetNode.splitStyleBorderTopLeftRadius;
        this.splitStyleBorderTopRightRadius = aHEAICountDownWidgetNode.splitStyleBorderTopRightRadius;
        this.splitStyleBorderBottomLeftRadius = aHEAICountDownWidgetNode.splitStyleBorderBottomLeftRadius;
        this.splitStyleBorderBottomRightRadius = aHEAICountDownWidgetNode.splitStyleBorderBottomRightRadius;
        this.endStyleWidth = aHEAICountDownWidgetNode.endStyleWidth;
        this.endStyleHeight = aHEAICountDownWidgetNode.endStyleHeight;
        this.endStylePaddingTop = aHEAICountDownWidgetNode.endStylePaddingTop;
        this.endStylePaddingLeft = aHEAICountDownWidgetNode.endStylePaddingLeft;
        this.endStylePaddingRight = aHEAICountDownWidgetNode.endStylePaddingRight;
        this.endStylePaddingBottom = aHEAICountDownWidgetNode.endStylePaddingBottom;
        this.endStyleMarginTop = aHEAICountDownWidgetNode.endStyleMarginTop;
        this.endStyleMarginLeft = aHEAICountDownWidgetNode.endStyleMarginLeft;
        this.endStyleMarginRight = aHEAICountDownWidgetNode.endStyleMarginRight;
        this.endStyleMarginBottom = aHEAICountDownWidgetNode.endStyleMarginBottom;
        this.endStyleFontSize = aHEAICountDownWidgetNode.endStyleFontSize;
        this.endStyleColor = aHEAICountDownWidgetNode.endStyleColor;
        this.endStyleFontWeight = aHEAICountDownWidgetNode.endStyleFontWeight;
        this.endStyleTextDecorationLine = aHEAICountDownWidgetNode.endStyleTextDecorationLine;
        this.endStyleBackground = aHEAICountDownWidgetNode.endStyleBackground;
        this.endStyleBackgroundColor = aHEAICountDownWidgetNode.endStyleBackgroundColor;
        this.endStyleBorderWidth = aHEAICountDownWidgetNode.endStyleBorderWidth;
        this.endStyleBorderStyle = aHEAICountDownWidgetNode.endStyleBorderStyle;
        this.endStyleBorderColor = aHEAICountDownWidgetNode.endStyleBorderColor;
        this.endStyleBorderTopLeftRadius = aHEAICountDownWidgetNode.endStyleBorderTopLeftRadius;
        this.endStyleBorderTopRightRadius = aHEAICountDownWidgetNode.endStyleBorderTopRightRadius;
        this.endStyleBorderBottomLeftRadius = aHEAICountDownWidgetNode.endStyleBorderBottomLeftRadius;
        this.endStyleBorderBottomRightRadius = aHEAICountDownWidgetNode.endStyleBorderBottomRightRadius;
        this.endStyleFontFamily = aHEAICountDownWidgetNode.endStyleFontFamily;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-400251516") ? (View) iSurgeon.surgeon$dispatch("-400251516", new Object[]{this, context}) : new CountdownView(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "180454149")) {
            iSurgeon.surgeon$dispatch("180454149", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (this.mHelperView == null) {
            this.mHelperView = new CountdownView(AHEngine.p());
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE && mode2 != Integer.MIN_VALUE && mode != 0 && mode2 != 0) {
            super.onMeasure(i, i2);
            return;
        }
        render(this.mHelperView);
        this.mHelperView.measure(i, i2);
        setMeasuredDimension(this.mHelperView.getMeasuredWidth(), this.mHelperView.getMeasuredHeight());
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1835167498")) {
            iSurgeon.surgeon$dispatch("-1835167498", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (view == null || !(view instanceof CountdownView)) {
            return;
        }
        CountdownView countdownView = (CountdownView) view;
        countdownView.setWidgetNode(this);
        render(countdownView);
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1258914931")) {
            iSurgeon.surgeon$dispatch("1258914931", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == AHE_COUNT_DOWN_SPLIT_DAYS) {
            this.splitDays = i;
        } else if (j == AHE_ITEM_STYLE_WIDTH) {
            this.itemStyleWidth = i;
        } else if (j == AHE_ITEM_STYLE_HEIGHT) {
            this.itemStyleHeight = i;
        } else if (j == AHE_ITEM_STYLE_PADDING_TOP) {
            this.itemStylePaddingTop = i;
        } else if (j == AHE_ITEM_STYLE_PADDING_LEFT) {
            this.itemStylePaddingLeft = i;
        } else if (j == AHE_ITEM_STYLE_PADDING_RIGHT) {
            this.itemStylePaddingRight = i;
        } else if (j == AHE_ITEM_STYLE_PADDING_BOTTOM) {
            this.itemStylePaddingBottom = i;
        } else if (j == AHE_ITEM_STYLE_MARGIN_TOP) {
            this.itemStyleMarginTop = i;
        } else if (j == AHE_ITEM_STYLE_MARGIN_LEFT) {
            this.itemStyleMarginLeft = i;
        } else if (j == AHE_ITEM_STYLE_MARGIN_RIGHT) {
            this.itemStyleMarginRight = i;
        } else if (j == AHE_ITEM_STYLE_MARGIN_BOTTOM) {
            this.itemStyleMarginBottom = i;
        } else if (j == AHE_ITEM_STYLE_FONT_SIZE) {
            this.itemStyleFontSize = i;
        } else if (j == AHE_ITEM_STYLE_BORDER_WIDTH) {
            this.itemStyleBorderWidth = i;
        } else if (j == AHE_ITEM_STYLE_BORDER_TOP_LEFT_RADIUS) {
            this.itemStyleBorderTopLeftRadius = i;
        } else if (j == AHE_ITEM_STYLE_BORDER_TOP_RIGHT_RADIUS) {
            this.itemStyleBorderTopRightRadius = i;
        } else if (j == AHE_ITEM_STYLE_BORDER_BOTTOM_LEFT_RADIUS) {
            this.itemStyleBorderBottomLeftRadius = i;
        } else if (j == AHE_ITEM_STYLE_BORDER_BOTTOM_RIGHT_RADIUS) {
            this.itemStyleBorderBottomRightRadius = i;
        } else if (j == AHE_ITEM_STYLE_BORDER_RADIUS) {
            this.itemStyleBorderTopLeftRadius = i;
            this.itemStyleBorderTopRightRadius = i;
            this.itemStyleBorderBottomLeftRadius = i;
            this.itemStyleBorderBottomRightRadius = i;
        }
        if (j == AHE_ITEM_STYLE_BACKGROUND_COLOR) {
            this.itemStyleBackgroundColor = i;
            return;
        }
        if (j == AHE_ITEM_STYLE_COLOR) {
            this.itemStyleColor = i;
            return;
        }
        if (j == AHE_ITEM_STYLE_FONT_WEIGHT) {
            this.itemStyleFontWeight = i;
            return;
        }
        if (j == AHE_ITEM_STYLE_TEXT_DECORATION_LINE) {
            this.itemStyleTextDecorationLine = i;
            return;
        }
        if (j == AHE_ITEM_STYLE_BACKGROUND) {
            this.itemStyleBackgroundColor = i;
            return;
        }
        if (j == AHE_ITEM_STYLE_BORDER_COLOR) {
            this.itemStyleBorderColor = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_WIDTH) {
            this.splitStyleWidth = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_HEIGHT) {
            this.splitStyleHeight = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_PADDING_TOP) {
            this.splitStylePaddingTop = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_PADDING_LEFT) {
            this.splitStylePaddingLeft = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_PADDING_RIGHT) {
            this.splitStylePaddingRight = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_PADDING_BOTTOM) {
            this.splitStylePaddingBottom = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_MARGIN_TOP) {
            this.splitStyleMarginTop = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_MARGIN_LEFT) {
            this.splitStyleMarginLeft = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_MARGIN_RIGHT) {
            this.splitStyleMarginRight = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_MARGIN_BOTTOM) {
            this.splitStyleMarginBottom = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_FONT_SIZE) {
            this.splitStyleFontSize = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_BORDER_WIDTH) {
            this.splitStyleBorderWidth = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_BORDER_TOP_LEFT_RADIUS) {
            this.splitStyleBorderTopLeftRadius = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_BORDER_TOP_RIGHT_RADIUS) {
            this.splitStyleBorderTopRightRadius = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_BORDER_BOTTOM_LEFT_RADIUS) {
            this.splitStyleBorderBottomLeftRadius = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_BORDER_BOTTOM_RIGHT_RADIUS) {
            this.splitStyleBorderBottomRightRadius = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_BORDER_RADIUS) {
            this.splitStyleBorderTopLeftRadius = i;
            this.splitStyleBorderTopRightRadius = i;
            this.splitStyleBorderBottomLeftRadius = i;
            this.splitStyleBorderBottomRightRadius = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_BACKGROUND_COLOR) {
            this.splitStyleBackgroundColor = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_COLOR) {
            this.splitStyleColor = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_FONT_WEIGHT) {
            this.splitStyleFontWeight = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_TEXT_DECORATION_LINE) {
            this.splitStyleTextDecorationLine = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_BACKGROUND) {
            this.splitStyleBackgroundColor = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_BORDER_COLOR) {
            this.splitStyleBorderColor = i;
            return;
        }
        if (j == AHE_END_STYLE_WIDTH) {
            this.endStyleWidth = i;
            return;
        }
        if (j == AHE_END_STYLE_HEIGHT) {
            this.endStyleHeight = i;
            return;
        }
        if (j == AHE_END_STYLE_PADDING_TOP) {
            this.endStylePaddingTop = i;
            return;
        }
        if (j == AHE_END_STYLE_PADDING_LEFT) {
            this.endStylePaddingLeft = i;
            return;
        }
        if (j == AHE_END_STYLE_PADDING_RIGHT) {
            this.endStylePaddingRight = i;
            return;
        }
        if (j == AHE_END_STYLE_PADDING_BOTTOM) {
            this.endStylePaddingBottom = i;
            return;
        }
        if (j == AHE_END_STYLE_MARGIN_TOP) {
            this.endStyleMarginTop = i;
            return;
        }
        if (j == AHE_END_STYLE_MARGIN_LEFT) {
            this.endStyleMarginLeft = i;
            return;
        }
        if (j == AHE_END_STYLE_MARGIN_RIGHT) {
            this.endStyleMarginRight = i;
            return;
        }
        if (j == AHE_END_STYLE_MARGIN_BOTTOM) {
            this.endStyleMarginBottom = i;
            return;
        }
        if (j == AHE_END_STYLE_FONT_SIZE) {
            this.endStyleFontSize = i;
            return;
        }
        if (j == AHE_END_STYLE_BORDER_WIDTH) {
            this.endStyleBorderWidth = i;
            return;
        }
        if (j == AHE_END_STYLE_BORDER_TOP_LEFT_RADIUS) {
            this.endStyleBorderTopLeftRadius = i;
            return;
        }
        if (j == AHE_END_STYLE_BORDER_TOP_RIGHT_RADIUS) {
            this.endStyleBorderTopRightRadius = i;
            return;
        }
        if (j == AHE_END_STYLE_BORDER_BOTTOM_LEFT_RADIUS) {
            this.endStyleBorderBottomLeftRadius = i;
            return;
        }
        if (j == AHE_END_STYLE_BORDER_BOTTOM_RIGHT_RADIUS) {
            this.endStyleBorderBottomRightRadius = i;
            return;
        }
        if (j == AHE_END_STYLE_BORDER_RADIUS) {
            this.endStyleBorderTopLeftRadius = i;
            this.endStyleBorderTopRightRadius = i;
            this.endStyleBorderBottomLeftRadius = i;
            this.endStyleBorderBottomRightRadius = i;
            return;
        }
        if (j == AHE_END_STYLE_BACKGROUND_COLOR) {
            this.endStyleBackgroundColor = i;
            return;
        }
        if (j == AHE_END_STYLE_COLOR) {
            this.endStyleColor = i;
            return;
        }
        if (j == AHE_END_STYLE_FONT_WEIGHT) {
            this.endStyleFontWeight = i;
            return;
        }
        if (j == AHE_END_STYLE_TEXT_DECORATION_LINE) {
            this.endStyleTextDecorationLine = i;
            return;
        }
        if (j == AHE_END_STYLE_BACKGROUND) {
            this.endStyleBackgroundColor = i;
            return;
        }
        if (j == AHE_END_STYLE_BORDER_COLOR) {
            this.endStyleBorderColor = i;
            return;
        }
        if (j == AHE_ITEM_STYLE_BORDER_STYLE) {
            this.itemStyleBorderStyle = i;
            return;
        }
        if (j == AHE_SPLIT_STYLE_BORDER_STYLE) {
            this.splitStyleBorderStyle = i;
        } else if (j == AHE_END_STYLE_BORDER_STYLE) {
            this.endStyleBorderStyle = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetLongAttribute(long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1569623063")) {
            iSurgeon.surgeon$dispatch("-1569623063", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)});
            return;
        }
        if (j == 8063841218935155677L) {
            this.timestamp = j2;
        } else if (j == AHE_COUNT_DOWN_CURRENT_TIMESTAMP) {
            this.currentTimestamp = j2;
        } else {
            super.onSetLongAttribute(j, j2);
        }
    }

    public void onSetObjAttribute(long j, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "603010660")) {
            iSurgeon.surgeon$dispatch("603010660", new Object[]{this, Long.valueOf(j), obj});
            return;
        }
        if (j == AHE_ITEM_STYLE_BACKGROUND) {
            this.itemStyleBackground = (AHEWidgetNode.d) obj;
            return;
        }
        if (j == AHE_SPLIT_STYLE_BACKGROUND) {
            this.splitStyleBackground = (AHEWidgetNode.d) obj;
        } else if (j == AHE_END_STYLE_BACKGROUND) {
            this.endStyleBackground = (AHEWidgetNode.d) obj;
        } else {
            super.onSetObjAttribute(j, obj);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1055609840")) {
            iSurgeon.surgeon$dispatch("-1055609840", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == AHE_COUNT_DOWN_FORMAT) {
            this.format = str;
            return;
        }
        if (j == AHE_COUNT_DOWN_PREFIX_TEXT) {
            this.prefixText = str;
            return;
        }
        if (j == AHE_COUNT_DOWN_END_TEXT) {
            this.endText = str;
            return;
        }
        if (j == AHE_ITEM_STYLE_FONT_FAMILY) {
            this.itemStyleFontFamily = str;
            return;
        }
        if (j == AHE_SPLIT_STYLE_FONT_FAMILY) {
            this.splitStyleFontFamily = str;
        } else if (j == AHE_END_STYLE_FONT_FAMILY) {
            this.endStyleFontFamily = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
