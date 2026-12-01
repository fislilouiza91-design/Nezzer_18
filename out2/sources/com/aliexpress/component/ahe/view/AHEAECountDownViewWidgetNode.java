package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.felin.core.countdown.RichFloorCountDownView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.model.bean.AdcStatusBarBean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAECountDownViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAECOUNTDOWNVIEW_AECOUNTDOWNVIEW = -5616601175195834159L;
    public static final long DXAECOUNTDOWNVIEW_COUNTDOWNSPACE = -4526852854096591397L;
    public static final long DXAECOUNTDOWNVIEW_DAYSTEXTCOLOR = 6968170444891792738L;
    public static final long DXAECOUNTDOWNVIEW_FONTFAMILY = -1608910353835416797L;
    public static final long DXAECOUNTDOWNVIEW_ISBOLD = 9423384817756195L;
    public static final long DXAECOUNTDOWNVIEW_ISCOUNTDOWNDAYBOLD = -4454023443686194610L;
    public static final long DXAECOUNTDOWNVIEW_ISCOUNTDOWNTIMEBOLD = -5863321205948917056L;
    public static final long DXAECOUNTDOWNVIEW_ISITALIC = 3527554185889034042L;
    public static final long DXAECOUNTDOWNVIEW_ISNARROWSPACESTYLE = -7891012060475734940L;
    public static final long DXAECOUNTDOWNVIEW_ISNEWSTYLE = 2313556139588128289L;
    public static final long DXAECOUNTDOWNVIEW_IdSRTLSTYLE = 6884386363738950889L;
    public static final long DXAECOUNTDOWNVIEW_SHOWTEXTBACKGROUND = -5028399060900896136L;
    public static final long DXAECOUNTDOWNVIEW_SPLITTEXTCOLOR = 1266686459458308574L;
    public static final long DXAECOUNTDOWNVIEW_TEXTBACKGROUNDCOLOR = 6789882068161280727L;
    public static final long DXAECOUNTDOWNVIEW_TEXTCOLOR = 5737767606580872653L;
    public static final long DXAECOUNTDOWNVIEW_TEXTSIZE = 6751005219504497256L;
    public static final long DXAECOUNTDOWNVIEW_TIMEOFFSET = 7371738588847889728L;
    public static final long DXAECOUNTDOWNVIEW_TIMERTEXTSIZE = 5087222913038931822L;
    public static final long DXAECOUNTDOWNVIEW_UNITTEXTSIZE = 9140396830662266892L;
    private int countdownSpace;
    private int daysTextColor;
    private boolean isBold;
    private boolean isCountdownDayBold;
    private boolean isCountdownTimeBold;
    private boolean isItalic;
    private boolean isNarrowSpaceStyle;
    private boolean isNewStyle;
    private boolean showTextBackground;
    private int splitTextColor;
    private int textBackgroundColor;
    private int textColor;
    private long timeoffset;
    private int unitTextSize;
    private int style = 0;
    private String fontFamily = "0";
    private int textSize = 11;
    private int timerTextSize = 14;

    @WidgetNode(id = AHEAECountDownViewWidgetNode.DXAECOUNTDOWNVIEW_AECOUNTDOWNVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "126941668") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("126941668", new Object[]{this, obj}) : new AHEAECountDownViewWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1928396211") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1928396211", new Object[]{this, obj}) : new AHEAECountDownViewWidgetNode();
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-125504197")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-125504197", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == 6751005219504497256L) {
            return 11;
        }
        if (j == DXAECOUNTDOWNVIEW_TIMERTEXTSIZE) {
            return 14;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public String getDefaultValueForStringAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "789155976")) {
            return (String) iSurgeon.surgeon$dispatch("789155976", new Object[]{this, Long.valueOf(j)});
        }
        return j == -1608910353835416797L ? "0" : super.getDefaultValueForStringAttr(j);
    }

    public int getNewBehaviorType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-38708978")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-38708978", new Object[]{this})).intValue();
        }
        return 5;
    }

    public int getRTLBehaviorType() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-785326332")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-785326332", new Object[]{this})).intValue();
        }
        return 7;
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1523389313")) {
            iSurgeon.surgeon$dispatch("-1523389313", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1772172647")) {
            iSurgeon.surgeon$dispatch("-1772172647", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAECountDownViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAECountDownViewWidgetNode aHEAECountDownViewWidgetNode = (AHEAECountDownViewWidgetNode) aHEWidgetNode;
        this.countdownSpace = aHEAECountDownViewWidgetNode.countdownSpace;
        this.daysTextColor = aHEAECountDownViewWidgetNode.daysTextColor;
        this.fontFamily = aHEAECountDownViewWidgetNode.fontFamily;
        this.isBold = aHEAECountDownViewWidgetNode.isBold;
        this.isCountdownDayBold = aHEAECountDownViewWidgetNode.isCountdownDayBold;
        this.isCountdownTimeBold = aHEAECountDownViewWidgetNode.isCountdownTimeBold;
        this.isItalic = aHEAECountDownViewWidgetNode.isItalic;
        this.isNarrowSpaceStyle = aHEAECountDownViewWidgetNode.isNarrowSpaceStyle;
        this.isNewStyle = aHEAECountDownViewWidgetNode.isNewStyle;
        this.showTextBackground = aHEAECountDownViewWidgetNode.showTextBackground;
        this.splitTextColor = aHEAECountDownViewWidgetNode.splitTextColor;
        this.textBackgroundColor = aHEAECountDownViewWidgetNode.textBackgroundColor;
        this.textColor = aHEAECountDownViewWidgetNode.textColor;
        this.textSize = aHEAECountDownViewWidgetNode.textSize;
        this.timeoffset = aHEAECountDownViewWidgetNode.timeoffset;
        this.timerTextSize = aHEAECountDownViewWidgetNode.timerTextSize;
        this.unitTextSize = aHEAECountDownViewWidgetNode.unitTextSize;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-742276007") ? (View) iSurgeon.surgeon$dispatch("-742276007", new Object[]{this, context}) : new RichFloorCountDownView(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-22737574")) {
            iSurgeon.surgeon$dispatch("-22737574", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    public void onRenderView(Context context, View view) {
        byte b = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "446975169")) {
            iSurgeon.surgeon$dispatch("446975169", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (view != null && (view instanceof RichFloorCountDownView) && com.aliexpress.service.utils.u.b()) {
            RichFloorCountDownView richFloorCountDownView = (RichFloorCountDownView) view;
            richFloorCountDownView.setTextBackgroundColor(this.textBackgroundColor);
            richFloorCountDownView.setTextColor(this.textColor);
            richFloorCountDownView.setTextSize(this.timerTextSize);
            richFloorCountDownView.setUnitTextSize(this.unitTextSize);
            richFloorCountDownView.setUnitColor(this.daysTextColor);
            boolean z = this.isBold;
            if (z) {
                this.style = 1;
            }
            boolean z2 = this.isItalic;
            if (z2) {
                this.style = 2;
            }
            if (z && z2) {
                this.style = 3;
            }
            String str = this.fontFamily;
            str.getClass();
            switch (str.hashCode()) {
                case -1078030475:
                    if (!str.equals("medium")) {
                        b = -1;
                    }
                    break;
                case 3559065:
                    if (!str.equals("thin")) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                    break;
                case 93818879:
                    if (!str.equals("black")) {
                        b = -1;
                    } else {
                        b = 2;
                    }
                    break;
                case 102970646:
                    if (!str.equals(AdcStatusBarBean.STATUS_BAR_STYLE_LIGHT)) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    richFloorCountDownView.setFontFamily(Typeface.create("sans-serif-medium", this.style));
                    break;
                case 1:
                    richFloorCountDownView.setFontFamily(Typeface.create("sans-serif-thin", this.style));
                    break;
                case 2:
                    richFloorCountDownView.setFontFamily(Typeface.create("sans-serif-black", this.style));
                    break;
                case 3:
                    richFloorCountDownView.setFontFamily(Typeface.create("sans-serif-light", this.style));
                    break;
                default:
                    richFloorCountDownView.setFontFamily(Typeface.defaultFromStyle(this.style));
                    break;
            }
            richFloorCountDownView.setShowTextBackground(this.showTextBackground);
            richFloorCountDownView.setSplitTextColor(this.splitTextColor);
            if (this.isNarrowSpaceStyle) {
                richFloorCountDownView.setCountDownViewBehaviorType(getRTLBehaviorType());
                if (this.isCountdownTimeBold) {
                    richFloorCountDownView.setTimeBold(true);
                    richFloorCountDownView.setSplitBold(true);
                }
                if (this.isCountdownDayBold) {
                    richFloorCountDownView.setDayBold(true);
                }
                richFloorCountDownView.setGap(this.countdownSpace);
            } else if (this.isNewStyle) {
                richFloorCountDownView.setCountDownViewBehaviorType(getNewBehaviorType());
            } else {
                richFloorCountDownView.setCountDownViewBehaviorType(4);
            }
            richFloorCountDownView.startCountDown(this.timeoffset);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-897848888")) {
            iSurgeon.surgeon$dispatch("-897848888", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == DXAECOUNTDOWNVIEW_COUNTDOWNSPACE) {
            this.countdownSpace = i;
            return;
        }
        if (j == DXAECOUNTDOWNVIEW_DAYSTEXTCOLOR) {
            this.daysTextColor = i;
            return;
        }
        if (j == 9423384817756195L) {
            this.isBold = i != 0;
            return;
        }
        if (j == DXAECOUNTDOWNVIEW_ISCOUNTDOWNDAYBOLD) {
            this.isCountdownDayBold = i != 0;
            return;
        }
        if (j == DXAECOUNTDOWNVIEW_ISCOUNTDOWNTIMEBOLD) {
            this.isCountdownTimeBold = i != 0;
            return;
        }
        if (j == DXAECOUNTDOWNVIEW_ISITALIC) {
            this.isItalic = i != 0;
            return;
        }
        if (j == DXAECOUNTDOWNVIEW_ISNARROWSPACESTYLE) {
            this.isNarrowSpaceStyle = i != 0;
            return;
        }
        if (j == DXAECOUNTDOWNVIEW_ISNEWSTYLE) {
            this.isNewStyle = i != 0;
            return;
        }
        if (j == DXAECOUNTDOWNVIEW_SHOWTEXTBACKGROUND) {
            this.showTextBackground = i != 0;
            return;
        }
        if (j == DXAECOUNTDOWNVIEW_SPLITTEXTCOLOR) {
            this.splitTextColor = i;
            return;
        }
        if (j == DXAECOUNTDOWNVIEW_TEXTBACKGROUNDCOLOR) {
            this.textBackgroundColor = i;
            return;
        }
        if (j == 5737767606580872653L) {
            this.textColor = i;
            return;
        }
        if (j == 6751005219504497256L) {
            this.textSize = i;
            return;
        }
        if (j == DXAECOUNTDOWNVIEW_TIMERTEXTSIZE) {
            this.timerTextSize = i;
        } else if (j == DXAECOUNTDOWNVIEW_UNITTEXTSIZE) {
            this.unitTextSize = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetLongAttribute(long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "290175284")) {
            iSurgeon.surgeon$dispatch("290175284", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)});
        } else if (j == DXAECOUNTDOWNVIEW_TIMEOFFSET) {
            this.timeoffset = j2;
        } else {
            super.onSetLongAttribute(j, j2);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1691609883")) {
            iSurgeon.surgeon$dispatch("-1691609883", new Object[]{this, Long.valueOf(j), str});
        } else if (j == -1608910353835416797L) {
            this.fontFamily = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
