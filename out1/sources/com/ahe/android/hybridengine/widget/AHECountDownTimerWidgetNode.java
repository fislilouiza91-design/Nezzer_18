package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.view.AHENativeCountDownTimerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHECountDownTimerWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int AHECOUNTDOWNVIEW_FONTSTYLE_BOLD = 1;
    public static final int AHECOUNTDOWNVIEW_FONTSTYLE_NONE = -1;
    public static final int AHECOUNTDOWNVIEW_FONTSTYLE_NORMAL = 0;
    public static final int DEFAULT_TEXT_COLOR = -16777216;
    private int colonTextMarginBottom;
    private int colonTextMarginLeft;
    private int colonTextMarginRight;
    private int colonTextMarginTop;
    private double colonTextSize;
    private long currentTime;
    private long futureTime;
    private double seeMoreSize;
    private String seeMoreText;
    private int seeMoreTextMarginBottom;
    private int seeMoreTextMarginLeft;
    private int seeMoreTextMarginRight;
    private int seeMoreTextMarginTop;
    private int timerCornerRadius;
    private int timerTextMarginBottom;
    private int timerTextMarginLeft;
    private int timerTextMarginRight;
    private int timerTextMarginTop;
    private double timerTextSize;
    private String colonText = ":";
    private int colonTextColor = -16777216;
    private int seeMoreTextColor = -16777216;
    private int timerBackgroundColor = -16777216;
    private int timerTextColor = -1;
    private int timerTextHeight = 0;
    private int timerTextWidth = 0;
    private boolean showSeeMoreText = true;
    private boolean showMilliSecond = false;
    private int milliSecondDigitCount = 1;
    private boolean milliSecondTextSelfAdaption = false;
    private boolean useRemoteTime = false;
    private int fontStyle = -1;

    @WidgetNode(id = -3496644918488563383L)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "828705683") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("828705683", new Object[]{this, obj}) : new AHECountDownTimerWidgetNode();
        }
    }

    public class a implements AHENativeCountDownTimerView.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // com.ahe.android.hybridengine.view.AHENativeCountDownTimerView.b
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1500147203")) {
                iSurgeon.surgeon$dispatch("1500147203", new Object[]{this});
            } else {
                AHECountDownTimerWidgetNode.this.postEvent(new p4.c(-6786364507638278416L));
            }
        }
    }

    public AHECountDownTimerWidgetNode() {
        this.seeMoreSize = 12.0d;
        this.colonTextSize = 10.0d;
        this.timerTextSize = 12.0d;
        if (AHEngine.p() != null) {
            this.colonTextSize = o6.d.c(AHEngine.p(), 10.0f);
            this.timerTextSize = o6.d.c(AHEngine.p(), 12.0f);
            this.seeMoreSize = o6.d.c(AHEngine.p(), 12.0f);
        }
    }

    private Typeface getFontTypeface(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137616621")) {
            return (Typeface) iSurgeon.surgeon$dispatch("1137616621", new Object[]{this, Integer.valueOf(i10)});
        }
        return Typeface.defaultFromStyle(i10 == 0 ? 0 : 1);
    }

    private void setColonTextViewStyle(AHENativeCountDownTimerView aHENativeCountDownTimerView, int i10, int i11, int i12, int i13, double d10, int i14, String str) {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "710575124")) {
            iSurgeon.surgeon$dispatch("710575124", new Object[]{this, aHENativeCountDownTimerView, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Double.valueOf(d10), Integer.valueOf(i14), str});
            return;
        }
        TextView colonFirst = aHENativeCountDownTimerView.getColonFirst();
        TextView colonSecond = aHENativeCountDownTimerView.getColonSecond();
        TextView colonThird = aHENativeCountDownTimerView.getColonThird();
        setTextViewStyle(colonFirst, i10, i11, i12, i13, 0, 0, d10, i14);
        setTextViewStyle(colonSecond, i10, i11, i12, i13, 0, 0, d10, i14);
        if (this.showMilliSecond) {
            colonThird.setVisibility(0);
            textView = colonThird;
            setTextViewStyle(textView, i10, i11, i12, i13, 0, 0, d10, i14);
        } else {
            textView = colonThird;
            textView.setVisibility(8);
        }
        colonFirst.setText(str);
        r1.setText(str);
        textView.setText(str);
        int i15 = this.fontStyle;
        if (i15 != -1) {
            Typeface fontTypeface = getFontTypeface(i15);
            colonFirst.setTypeface(fontTypeface);
            colonSecond.setTypeface(fontTypeface);
            textView.setTypeface(fontTypeface);
        }
    }

    private void setFutureTime(AHENativeCountDownTimerView aHENativeCountDownTimerView, long j10, long j11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-71161739")) {
            iSurgeon.surgeon$dispatch("-71161739", new Object[]{this, aHENativeCountDownTimerView, Long.valueOf(j10), Long.valueOf(j11)});
            return;
        }
        aHENativeCountDownTimerView.setFutureTime(j10);
        aHENativeCountDownTimerView.setCurrentTime(j11);
        if (aHENativeCountDownTimerView.getLastTime() <= 0) {
            aHENativeCountDownTimerView.hideCountDown();
            aHENativeCountDownTimerView.getTimer().b();
            postEvent(new p4.c(-6786364507638278416L));
        } else {
            aHENativeCountDownTimerView.showCountDown();
            aHENativeCountDownTimerView.updateCountView();
            aHENativeCountDownTimerView.getTimer().a();
            aHENativeCountDownTimerView.setOnFinishListener(new a());
        }
    }

    private void setSeeMoreTextViewStyle(AHENativeCountDownTimerView aHENativeCountDownTimerView, String str, int i10, int i11, int i12, int i13, double d10, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1735773451")) {
            iSurgeon.surgeon$dispatch("1735773451", new Object[]{this, aHENativeCountDownTimerView, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Double.valueOf(d10), Integer.valueOf(i14)});
            return;
        }
        TextView seeMoreView = aHENativeCountDownTimerView.getSeeMoreView();
        seeMoreView.setText(str);
        setTextViewStyle(seeMoreView, i10, i11, i12, i13, 0, 0, d10, i14);
    }

    private void setTextViewStyle(TextView textView, int i10, int i11, int i12, int i13, int i14, int i15, double d10, int i16) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1565537980")) {
            iSurgeon.surgeon$dispatch("-1565537980", new Object[]{this, textView, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Double.valueOf(d10), Integer.valueOf(i16)});
            return;
        }
        textView.setTextSize(0, (float) d10);
        textView.setTextColor(i16);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
        if (i14 != 0) {
            marginLayoutParams.width = i14;
        }
        if (i15 != 0) {
            marginLayoutParams.height = i15;
        }
        marginLayoutParams.setMargins(i10, i11, i12, i13);
        textView.setLayoutParams(marginLayoutParams);
    }

    private void setTimerTextBackground(TextView textView, TextView textView2, TextView textView3, TextView textView4, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1109249212")) {
            iSurgeon.surgeon$dispatch("-1109249212", new Object[]{this, textView, textView2, textView3, textView4, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        float f10 = i11;
        gradientDrawable.setCornerRadius(f10);
        gradientDrawable.setColor(i10);
        textView.setBackgroundDrawable(gradientDrawable);
        textView2.setBackgroundDrawable(gradientDrawable);
        textView3.setBackgroundDrawable(gradientDrawable);
        if (this.showMilliSecond) {
            if (this.milliSecondDigitCount != 1 || !this.milliSecondTextSelfAdaption) {
                textView4.setBackgroundDrawable(gradientDrawable);
                return;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(f10);
            gradientDrawable2.setColor(i10);
            textView4.setBackgroundDrawable(gradientDrawable2);
        }
    }

    private void setTimerTextViewStyle(AHENativeCountDownTimerView aHENativeCountDownTimerView, int i10, int i11, int i12, int i13, int i14, int i15, double d10, int i16, int i17, int i18) {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432909988")) {
            iSurgeon.surgeon$dispatch("1432909988", new Object[]{this, aHENativeCountDownTimerView, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Double.valueOf(d10), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18)});
            return;
        }
        TextView hour = aHENativeCountDownTimerView.getHour();
        TextView minute = aHENativeCountDownTimerView.getMinute();
        TextView second = aHENativeCountDownTimerView.getSecond();
        TextView milli = aHENativeCountDownTimerView.getMilli();
        setTextViewStyle(hour, i10, i11, i12, i13, i14, i15, d10, i16);
        setTextViewStyle(minute, i10, i11, i12, i13, i14, i15, d10, i16);
        setTextViewStyle(second, i10, i11, i12, i13, i14, i15, d10, i16);
        if (this.showMilliSecond) {
            milli.setVisibility(0);
            setTextViewStyle(milli, i10, i11, i12, i13, (this.milliSecondDigitCount == 1 && this.milliSecondTextSelfAdaption && i14 > 0) ? i14 / 2 : i14, i15, d10, i16);
            textView = milli;
        } else {
            milli.setVisibility(8);
            textView = milli;
        }
        setTimerTextBackground(hour, minute, second, textView, i17, i18);
        TextView textView2 = textView;
        int i19 = this.fontStyle;
        if (i19 != -1) {
            Typeface fontTypeface = getFontTypeface(i19);
            hour.setTypeface(fontTypeface);
            textView2.setTypeface(fontTypeface);
            minute.setTypeface(fontTypeface);
            second.setTypeface(fontTypeface);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2092223748") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-2092223748", new Object[]{this, obj}) : new AHECountDownTimerWidgetNode();
    }

    public String getColonText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2109595308") ? (String) iSurgeon.surgeon$dispatch("-2109595308", new Object[]{this}) : this.colonText;
    }

    public int getColonTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1468909134") ? ((Integer) iSurgeon.surgeon$dispatch("1468909134", new Object[]{this})).intValue() : this.colonTextColor;
    }

    public int getColonTextMarginBottom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "198361606") ? ((Integer) iSurgeon.surgeon$dispatch("198361606", new Object[]{this})).intValue() : this.colonTextMarginBottom;
    }

    public int getColonTextMarginLeft() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "535737578") ? ((Integer) iSurgeon.surgeon$dispatch("535737578", new Object[]{this})).intValue() : this.colonTextMarginLeft;
    }

    public int getColonTextMarginRight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "569779715") ? ((Integer) iSurgeon.surgeon$dispatch("569779715", new Object[]{this})).intValue() : this.colonTextMarginRight;
    }

    public int getColonTextMarginTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "255775210") ? ((Integer) iSurgeon.surgeon$dispatch("255775210", new Object[]{this})).intValue() : this.colonTextMarginTop;
    }

    public double getColonTextSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "926231929") ? ((Double) iSurgeon.surgeon$dispatch("926231929", new Object[]{this})).doubleValue() : this.colonTextSize;
    }

    public long getCurrentTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1593696006") ? ((Long) iSurgeon.surgeon$dispatch("1593696006", new Object[]{this})).longValue() : this.currentTime;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1155899284")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1155899284", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (j10 == 836506953899434884L || j10 == -7569082268550024243L) {
            return -16777216;
        }
        if (j10 == 3586614778875286483L) {
            return -1;
        }
        if (j10 == -502340563974947291L || j10 == -7371269035395216254L) {
            return 1;
        }
        if (j10 == -8574960089337605395L) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j10);
    }

    public long getFutureTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1330812778") ? ((Long) iSurgeon.surgeon$dispatch("-1330812778", new Object[]{this})).longValue() : this.futureTime;
    }

    public int getMilliSecondDigitCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "984093864") ? ((Integer) iSurgeon.surgeon$dispatch("984093864", new Object[]{this})).intValue() : this.milliSecondDigitCount;
    }

    public String getSeeMoreText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1212116477") ? (String) iSurgeon.surgeon$dispatch("1212116477", new Object[]{this}) : this.seeMoreText;
    }

    public int getSeeMoreTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2132670345") ? ((Integer) iSurgeon.surgeon$dispatch("-2132670345", new Object[]{this})).intValue() : this.seeMoreTextColor;
    }

    public int getSeeMoreTextMarginBottom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "748711869") ? ((Integer) iSurgeon.surgeon$dispatch("748711869", new Object[]{this})).intValue() : this.seeMoreTextMarginBottom;
    }

    public int getSeeMoreTextMarginLeft() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1863687071") ? ((Integer) iSurgeon.surgeon$dispatch("-1863687071", new Object[]{this})).intValue() : this.seeMoreTextMarginLeft;
    }

    public int getSeeMoreTextMarginRight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-797940372") ? ((Integer) iSurgeon.surgeon$dispatch("-797940372", new Object[]{this})).intValue() : this.seeMoreTextMarginRight;
    }

    public int getSeeMoreTextMarginTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "316921747") ? ((Integer) iSurgeon.surgeon$dispatch("316921747", new Object[]{this})).intValue() : this.seeMoreTextMarginTop;
    }

    public double getSeeMoreTextSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1129610704") ? ((Double) iSurgeon.surgeon$dispatch("-1129610704", new Object[]{this})).doubleValue() : this.seeMoreSize;
    }

    public int getTimerBackgroundColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1610554037") ? ((Integer) iSurgeon.surgeon$dispatch("1610554037", new Object[]{this})).intValue() : this.timerBackgroundColor;
    }

    public int getTimerCornerRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-103145537") ? ((Integer) iSurgeon.surgeon$dispatch("-103145537", new Object[]{this})).intValue() : this.timerCornerRadius;
    }

    public int getTimerTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1431833292") ? ((Integer) iSurgeon.surgeon$dispatch("-1431833292", new Object[]{this})).intValue() : this.timerTextColor;
    }

    public int getTimerTextHeight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-736280910") ? ((Integer) iSurgeon.surgeon$dispatch("-736280910", new Object[]{this})).intValue() : this.timerTextHeight;
    }

    public int getTimerTextMarginBottom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1311300512") ? ((Integer) iSurgeon.surgeon$dispatch("-1311300512", new Object[]{this})).intValue() : this.timerTextMarginBottom;
    }

    public int getTimerTextMarginLeft() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1266948668") ? ((Integer) iSurgeon.surgeon$dispatch("-1266948668", new Object[]{this})).intValue() : this.timerTextMarginLeft;
    }

    public int getTimerTextMarginRight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "521080937") ? ((Integer) iSurgeon.surgeon$dispatch("521080937", new Object[]{this})).intValue() : this.timerTextMarginRight;
    }

    public int getTimerTextMarginTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-633659952") ? ((Integer) iSurgeon.surgeon$dispatch("-633659952", new Object[]{this})).intValue() : this.timerTextMarginTop;
    }

    public double getTimerTextSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-968455725") ? ((Double) iSurgeon.surgeon$dispatch("-968455725", new Object[]{this})).doubleValue() : this.timerTextSize;
    }

    public int getTimerTextWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2104834033") ? ((Integer) iSurgeon.surgeon$dispatch("2104834033", new Object[]{this})).intValue() : this.timerTextWidth;
    }

    public boolean isMilliSecondTextSelfAdaption() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1543364682") ? ((Boolean) iSurgeon.surgeon$dispatch("-1543364682", new Object[]{this})).booleanValue() : this.milliSecondTextSelfAdaption;
    }

    public boolean isShowMilliSecond() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1606738702") ? ((Boolean) iSurgeon.surgeon$dispatch("-1606738702", new Object[]{this})).booleanValue() : this.showMilliSecond;
    }

    public boolean isShowSeeMoreText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2010966910") ? ((Boolean) iSurgeon.surgeon$dispatch("2010966910", new Object[]{this})).booleanValue() : this.showSeeMoreText;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "880232840")) {
            iSurgeon.surgeon$dispatch("880232840", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        if (aHEWidgetNode instanceof AHECountDownTimerWidgetNode) {
            AHECountDownTimerWidgetNode aHECountDownTimerWidgetNode = (AHECountDownTimerWidgetNode) aHEWidgetNode;
            this.currentTime = aHECountDownTimerWidgetNode.currentTime;
            this.futureTime = aHECountDownTimerWidgetNode.futureTime;
            this.colonTextColor = aHECountDownTimerWidgetNode.colonTextColor;
            this.colonText = aHECountDownTimerWidgetNode.colonText;
            this.colonTextMarginBottom = aHECountDownTimerWidgetNode.colonTextMarginBottom;
            this.colonTextMarginLeft = aHECountDownTimerWidgetNode.colonTextMarginLeft;
            this.colonTextMarginRight = aHECountDownTimerWidgetNode.colonTextMarginRight;
            this.colonTextMarginTop = aHECountDownTimerWidgetNode.colonTextMarginTop;
            this.colonTextSize = aHECountDownTimerWidgetNode.colonTextSize;
            this.seeMoreText = aHECountDownTimerWidgetNode.seeMoreText;
            this.seeMoreSize = aHECountDownTimerWidgetNode.seeMoreSize;
            this.seeMoreTextColor = aHECountDownTimerWidgetNode.seeMoreTextColor;
            this.seeMoreTextMarginLeft = aHECountDownTimerWidgetNode.seeMoreTextMarginLeft;
            this.seeMoreTextMarginTop = aHECountDownTimerWidgetNode.seeMoreTextMarginTop;
            this.seeMoreTextMarginRight = aHECountDownTimerWidgetNode.seeMoreTextMarginRight;
            this.seeMoreTextMarginBottom = aHECountDownTimerWidgetNode.seeMoreTextMarginBottom;
            this.timerBackgroundColor = aHECountDownTimerWidgetNode.timerBackgroundColor;
            this.timerCornerRadius = aHECountDownTimerWidgetNode.timerCornerRadius;
            this.timerTextColor = aHECountDownTimerWidgetNode.timerTextColor;
            this.timerTextHeight = aHECountDownTimerWidgetNode.timerTextHeight;
            this.timerTextWidth = aHECountDownTimerWidgetNode.timerTextWidth;
            this.timerTextMarginBottom = aHECountDownTimerWidgetNode.timerTextMarginBottom;
            this.timerTextMarginLeft = aHECountDownTimerWidgetNode.timerTextMarginLeft;
            this.timerTextMarginTop = aHECountDownTimerWidgetNode.timerTextMarginTop;
            this.timerTextMarginRight = aHECountDownTimerWidgetNode.timerTextMarginRight;
            this.timerTextSize = aHECountDownTimerWidgetNode.timerTextSize;
            this.showSeeMoreText = aHECountDownTimerWidgetNode.showSeeMoreText;
            this.showMilliSecond = aHECountDownTimerWidgetNode.showMilliSecond;
            this.milliSecondDigitCount = aHECountDownTimerWidgetNode.milliSecondDigitCount;
            this.milliSecondTextSelfAdaption = aHECountDownTimerWidgetNode.milliSecondTextSelfAdaption;
            this.useRemoteTime = aHECountDownTimerWidgetNode.useRemoteTime;
            this.fontStyle = aHECountDownTimerWidgetNode.fontStyle;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2112548152") ? (View) iSurgeon.surgeon$dispatch("-2112548152", new Object[]{this, context}) : new AHENativeCountDownTimerView(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "714524233")) {
            iSurgeon.surgeon$dispatch("714524233", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int iA = AHEWidgetNode.AHEMeasureSpec.a(i10);
        int iA2 = AHEWidgetNode.AHEMeasureSpec.a(i11);
        setMeasuredDimension(iA == 1073741824 ? AHEWidgetNode.AHEMeasureSpec.b(i10) : 0, iA2 == 1073741824 ? AHEWidgetNode.AHEMeasureSpec.b(i11) : 0);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "918211634")) {
            iSurgeon.surgeon$dispatch("918211634", new Object[]{this, context, view});
            return;
        }
        if (view == null || !(view instanceof AHENativeCountDownTimerView)) {
            return;
        }
        AHENativeCountDownTimerView aHENativeCountDownTimerView = (AHENativeCountDownTimerView) view;
        if (getAHERuntimeContext() != null && getAHERuntimeContext().v() != null) {
            long jA = getAHERuntimeContext().v().a();
            if (this.useRemoteTime && jA > 0) {
                this.currentTime = jA;
            }
        }
        aHENativeCountDownTimerView.setShowMilliSecond(this.showMilliSecond);
        aHENativeCountDownTimerView.setMilliSecondDigitCount(this.milliSecondDigitCount);
        int iTryFetchDarkModeColor = tryFetchDarkModeColor("colonTextColor", 0, this.colonTextColor);
        int iTryFetchDarkModeColor2 = tryFetchDarkModeColor("seeMoreTextColor", 0, this.seeMoreTextColor);
        setTimerTextViewStyle(aHENativeCountDownTimerView, this.timerTextMarginLeft, this.timerTextMarginTop, this.timerTextMarginRight, this.timerTextMarginBottom, this.timerTextWidth, this.timerTextHeight, this.timerTextSize, tryFetchDarkModeColor("timerTextColor", 0, this.timerTextColor), tryFetchDarkModeColor("timerBackgroundColor", 1, this.timerBackgroundColor), this.timerCornerRadius);
        setColonTextViewStyle(aHENativeCountDownTimerView, this.colonTextMarginLeft, this.colonTextMarginTop, this.colonTextMarginRight, this.colonTextMarginBottom, this.colonTextSize, iTryFetchDarkModeColor, this.colonText);
        setSeeMoreTextViewStyle(aHENativeCountDownTimerView, this.seeMoreText, this.seeMoreTextMarginLeft, this.seeMoreTextMarginTop, this.seeMoreTextMarginRight, this.seeMoreTextMarginBottom, this.seeMoreSize, iTryFetchDarkModeColor2);
        aHENativeCountDownTimerView.setShowSeeMoreText(this.showSeeMoreText);
        setFutureTime(aHENativeCountDownTimerView, this.futureTime, this.currentTime);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "286868407")) {
            iSurgeon.surgeon$dispatch("286868407", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (-7569082268550024243L == j10) {
            this.colonTextColor = i10;
            return;
        }
        if (-5446467777356887384L == j10) {
            this.colonTextMarginBottom = i10;
            return;
        }
        if (-2349968600282703684L == j10) {
            this.colonTextMarginLeft = i10;
            return;
        }
        if (-4097512581907102928L == j10) {
            this.colonTextMarginRight = i10;
            return;
        }
        if (2974479846771431523L == j10) {
            this.colonTextMarginTop = i10;
            return;
        }
        if (836506953899434884L == j10) {
            this.seeMoreTextColor = i10;
            return;
        }
        if (-6389039416330352289L == j10) {
            this.seeMoreTextMarginBottom = i10;
            return;
        }
        if (-991465590347635341L == j10) {
            this.seeMoreTextMarginLeft = i10;
            return;
        }
        if (6878642454060075239L == j10) {
            this.seeMoreTextMarginRight = i10;
            return;
        }
        if (-1982127542287307750L == j10) {
            this.seeMoreTextMarginTop = i10;
            return;
        }
        if (-2066932502216216012L == j10) {
            this.timerBackgroundColor = i10;
            return;
        }
        if (-7541914668888054013L == j10) {
            this.timerCornerRadius = i10;
            return;
        }
        if (3586614778875286483L == j10) {
            this.timerTextColor = i10;
            return;
        }
        if (-5195705055003868114L == j10) {
            this.timerTextHeight = i10;
            return;
        }
        if (3588042683016644308L == j10) {
            this.timerTextWidth = i10;
            return;
        }
        if (4113718844605699246L == j10) {
            this.timerTextMarginBottom = i10;
            return;
        }
        if (4975799217651406530L == j10) {
            this.timerTextMarginLeft = i10;
            return;
        }
        if (-5434794314794449098L == j10) {
            this.timerTextMarginRight = i10;
            return;
        }
        if (-3498357187900469143L == j10) {
            this.timerTextMarginTop = i10;
            return;
        }
        if (-5268712888762272737L == j10) {
            this.seeMoreSize = i10;
            return;
        }
        if (9031654720231161192L == j10) {
            this.colonTextSize = i10;
            return;
        }
        if (5087222913038931822L == j10) {
            this.timerTextSize = i10;
            return;
        }
        if (-502340563974947291L == j10) {
            this.showSeeMoreText = i10 != 0;
            return;
        }
        if (-2361257553306292445L == j10) {
            this.showMilliSecond = i10 != 0;
            return;
        }
        if (-7371269035395216254L == j10) {
            this.milliSecondDigitCount = i10;
            return;
        }
        if (-8574960089337605395L == j10) {
            this.milliSecondTextSelfAdaption = i10 != 0;
        } else if (-1047143332071710891L == j10) {
            this.useRemoteTime = i10 != 0;
        } else if (j10 == -435593654112940591L) {
            this.fontStyle = i10;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetLongAttribute(long j10, long j11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1638294235")) {
            iSurgeon.surgeon$dispatch("-1638294235", new Object[]{this, Long.valueOf(j10), Long.valueOf(j11)});
        } else if (8195572952744500637L == j10) {
            this.currentTime = j11;
        } else if (8766053855851211060L == j10) {
            this.futureTime = j11;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634738516")) {
            iSurgeon.surgeon$dispatch("1634738516", new Object[]{this, Long.valueOf(j10), str});
        } else if (7523271490450403529L == j10) {
            this.colonText = str;
        } else if (4189101800495477120L == j10) {
            this.seeMoreText = str;
        }
    }
}
