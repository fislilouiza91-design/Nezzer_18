package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.aliexpress.aeui.countdownview.AECountDownTimerLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.order.ui.OrderSearchActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAENewCountDownViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAENEWCOUNTDOWNVIEW_AENEWCOUNTDOWNVIEW = -1359298817361722882L;
    public static final long DXAENEWCOUNTDOWNVIEW_COUNTDOWNCOLONCOLOR = -1781843409145817138L;
    public static final long DXAENEWCOUNTDOWNVIEW_COUNTDOWNTEXTCOLOR = 9147716700815565175L;
    public static final long DXAENEWCOUNTDOWNVIEW_COUNTDOWNTEXTFONT = -955144422332688882L;
    public static final long DXAENEWCOUNTDOWNVIEW_COUNTDOWNTEXTSIZE = -955115550033101550L;
    public static final long DXAENEWCOUNTDOWNVIEW_COUNTDOWNTHRESHOLD = -4982221111400434304L;
    public static final long DXAENEWCOUNTDOWNVIEW_COUNTDOWNUNITCOLOR = -1314226026281628046L;
    public static final long DXAENEWCOUNTDOWNVIEW_FORMATTIMETEXTCOLOR = 6908517048460904911L;
    public static final long DXAENEWCOUNTDOWNVIEW_FORMATTIMETEXTFONT = -337300497396292250L;
    public static final long DXAENEWCOUNTDOWNVIEW_FORMATTIMETEXTSIZE = -337242753017394070L;
    public static final long DXAENEWCOUNTDOWNVIEW_ISABSOLUTECENTER = -803478556442223732L;
    public static final long DXAENEWCOUNTDOWNVIEW_ISANGLEROUNDED = 4221662016070040994L;
    public static final long DXAENEWCOUNTDOWNVIEW_LEADINGTEXT = -9222174806138053500L;
    public static final long DXAENEWCOUNTDOWNVIEW_LEADINGTEXTCOLOR = -1359427786842373496L;
    public static final long DXAENEWCOUNTDOWNVIEW_LEADINGTEXTFONT = 488570869660149791L;
    public static final long DXAENEWCOUNTDOWNVIEW_LEADINGTEXTSIZE = 488578087900253987L;
    public static final long DXAENEWCOUNTDOWNVIEW_PLAINMODE = -4177897232124919646L;
    public static final long DXAENEWCOUNTDOWNVIEW_STYLE = 19483287734262L;
    public static final long DXAENEWCOUNTDOWNVIEW_TIMESTAMP = 8063841218935155677L;
    private int countDownColonColor;
    private int countDownTextColor;
    private String countDownTextFont;
    private int countDownTextSize;
    private int countDownThreshold;
    private int countDownUnitColor;
    private int formatTimeTextColor;
    private String formatTimeTextFont;
    private int formatTimeTextSize;
    private AECountDownTimerLayout helperView;
    private String leadingText;
    private int leadingTextColor;
    private String leadingTextFont;
    private int leadingTextSize;
    private boolean plainMode;
    private String style;
    private long timestamp;
    private boolean isAngleRounded = true;
    private boolean isAbsoluteCenter = false;

    @WidgetNode(id = AHEAENewCountDownViewWidgetNode.DXAENEWCOUNTDOWNVIEW_AENEWCOUNTDOWNVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1019146602") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1019146602", new Object[]{this, obj}) : new AHEAENewCountDownViewWidgetNode();
        }
    }

    private boolean getCountDownOptimizeSwitch() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1046241225")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1046241225", new Object[]{this})).booleanValue();
        }
        return ub0.c.b && getAHERuntimeContext() != null && TextUtils.equals(OrderSearchActivity.CLICK_CONTROL_SPM, getAHERuntimeContext().m());
    }

    private void measureHelperView(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864156634")) {
            iSurgeon.surgeon$dispatch("864156634", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (this.helperView == null) {
            this.helperView = new AECountDownTimerLayout(getAHERuntimeContext().q());
        }
        this.helperView.setTimeStamp(this.timestamp);
        this.helperView.setCountDownThreshold(this.countDownThreshold);
        if (this.plainMode && !"formatTime".equals(this.style)) {
            setHelpViewTime();
        }
        this.helperView.setStyle(transformStyle(this.style));
        this.helperView.setLeadingText(this.leadingText);
        AECountDownTimerLayout aECountDownTimerLayout = this.helperView;
        bc0.j jVar = bc0.j.a;
        aECountDownTimerLayout.setLeadingTextStyle(jVar.b(getAHERuntimeContext().q(), this.leadingTextFont), this.leadingTextSize, this.leadingTextColor);
        this.helperView.setFormatTimeStyle(jVar.b(getAHERuntimeContext().q(), this.formatTimeTextFont), this.formatTimeTextSize, this.formatTimeTextColor);
        this.helperView.setCountDownTextStyle(jVar.b(getAHERuntimeContext().q(), this.countDownTextFont), this.countDownTextSize, this.countDownTextColor, this.countDownUnitColor, this.isAngleRounded, this.isAbsoluteCenter);
        this.helperView.setCountDownColonColor(this.countDownColonColor);
        this.helperView.setPlainMode(this.plainMode);
        this.helperView.show();
        this.helperView.measure(i, i2);
    }

    private void setHelpViewTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1964423818")) {
            iSurgeon.surgeon$dispatch("-1964423818", new Object[]{this});
        } else if (("automatic".equals(this.style) && this.helperView.showCountDownViewWhileAutomatic()) || "countdown".equals(this.style)) {
            this.helperView.setCountDownThreshold(this.countDownThreshold + SecExceptionCode.SEC_ERROR_ATLAS_ENC);
            this.helperView.setTimeStamp(pm0.b.c() + 3599999000L);
        }
    }

    private AECountDownTimerLayout.AECountDownTimerStyleEnum transformStyle(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1231041963")) {
            return (AECountDownTimerLayout.AECountDownTimerStyleEnum) iSurgeon.surgeon$dispatch("-1231041963", new Object[]{this, str});
        }
        if (str == null) {
            return AECountDownTimerLayout.AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_AUTOMATIC;
        }
        if (str.equals("formatTime")) {
            return AECountDownTimerLayout.AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_FORCED_TIMESTAMP;
        }
        return !str.equals("countdown") ? AECountDownTimerLayout.AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_AUTOMATIC : AECountDownTimerLayout.AECountDownTimerStyleEnum.AE_COUNT_DOWN_TIMER_STYLE_FORCED_COUNTDOWN;
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "359655679") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("359655679", new Object[]{this, obj}) : new AHEAENewCountDownViewWidgetNode();
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1340114743")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1340114743", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == DXAENEWCOUNTDOWNVIEW_ISANGLEROUNDED) {
            return 1;
        }
        if (j == DXAENEWCOUNTDOWNVIEW_ISABSOLUTECENTER) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1256539021")) {
            iSurgeon.surgeon$dispatch("1256539021", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-486575925")) {
            iSurgeon.surgeon$dispatch("-486575925", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAENewCountDownViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAENewCountDownViewWidgetNode aHEAENewCountDownViewWidgetNode = (AHEAENewCountDownViewWidgetNode) aHEWidgetNode;
        this.isAngleRounded = aHEAENewCountDownViewWidgetNode.isAngleRounded;
        this.isAbsoluteCenter = aHEAENewCountDownViewWidgetNode.isAbsoluteCenter;
        this.countDownColonColor = aHEAENewCountDownViewWidgetNode.countDownColonColor;
        this.countDownTextColor = aHEAENewCountDownViewWidgetNode.countDownTextColor;
        this.countDownTextFont = aHEAENewCountDownViewWidgetNode.countDownTextFont;
        this.countDownTextSize = aHEAENewCountDownViewWidgetNode.countDownTextSize;
        this.countDownThreshold = aHEAENewCountDownViewWidgetNode.countDownThreshold;
        this.countDownUnitColor = aHEAENewCountDownViewWidgetNode.countDownUnitColor;
        this.formatTimeTextColor = aHEAENewCountDownViewWidgetNode.formatTimeTextColor;
        this.formatTimeTextFont = aHEAENewCountDownViewWidgetNode.formatTimeTextFont;
        this.formatTimeTextSize = aHEAENewCountDownViewWidgetNode.formatTimeTextSize;
        this.leadingText = aHEAENewCountDownViewWidgetNode.leadingText;
        this.leadingTextColor = aHEAENewCountDownViewWidgetNode.leadingTextColor;
        this.leadingTextFont = aHEAENewCountDownViewWidgetNode.leadingTextFont;
        this.leadingTextSize = aHEAENewCountDownViewWidgetNode.leadingTextSize;
        this.plainMode = aHEAENewCountDownViewWidgetNode.plainMode;
        this.style = aHEAENewCountDownViewWidgetNode.style;
        this.timestamp = aHEAENewCountDownViewWidgetNode.timestamp;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1979798411") ? (View) iSurgeon.surgeon$dispatch("1979798411", new Object[]{this, context}) : new AHECountDownTimerLayout(context);
    }

    public void onMeasure(int i, int i2) {
        int i3 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-258891892")) {
            iSurgeon.surgeon$dispatch("-258891892", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE && mode2 != Integer.MIN_VALUE) {
            super.onMeasure(i, i2);
            return;
        }
        measureHelperView(i, i2);
        if (!this.plainMode && !"formatTime".equals(this.style)) {
            i3 = 4;
        }
        setMeasuredDimension(this.helperView.getMeasuredWidth() + i3, this.helperView.getMeasuredHeight());
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1068063793")) {
            iSurgeon.surgeon$dispatch("-1068063793", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (view == null || !(view instanceof AECountDownTimerLayout)) {
            return;
        }
        if (getCountDownOptimizeSwitch() || com.alibaba.aliexpress.painter.util.m.b()) {
            AECountDownTimerLayout aECountDownTimerLayout = (AECountDownTimerLayout) view;
            aECountDownTimerLayout.setTimeStamp(this.timestamp);
            aECountDownTimerLayout.setStyle(transformStyle(this.style));
            aECountDownTimerLayout.setCountDownThreshold(this.countDownThreshold);
            aECountDownTimerLayout.setLeadingText(this.leadingText);
            bc0.j jVar = bc0.j.a;
            aECountDownTimerLayout.setLeadingTextStyle(jVar.b(getAHERuntimeContext().q(), this.leadingTextFont), this.leadingTextSize, this.leadingTextColor);
            aECountDownTimerLayout.setFormatTimeStyle(jVar.b(getAHERuntimeContext().q(), this.formatTimeTextFont), this.formatTimeTextSize, this.formatTimeTextColor);
            aECountDownTimerLayout.setCountDownTextStyle(jVar.b(getAHERuntimeContext().q(), this.countDownTextFont), this.countDownTextSize, this.countDownTextColor, this.countDownUnitColor, this.isAngleRounded, this.isAbsoluteCenter);
            aECountDownTimerLayout.setCountDownColonColor(this.countDownColonColor);
            aECountDownTimerLayout.setPlainMode(this.plainMode);
            aECountDownTimerLayout.show();
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "219425274")) {
            iSurgeon.surgeon$dispatch("219425274", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == DXAENEWCOUNTDOWNVIEW_COUNTDOWNCOLONCOLOR) {
            this.countDownColonColor = i;
            return;
        }
        if (j == DXAENEWCOUNTDOWNVIEW_COUNTDOWNTEXTCOLOR) {
            this.countDownTextColor = i;
            return;
        }
        if (j == DXAENEWCOUNTDOWNVIEW_COUNTDOWNTEXTSIZE) {
            this.countDownTextSize = i;
            return;
        }
        if (j == DXAENEWCOUNTDOWNVIEW_COUNTDOWNTHRESHOLD) {
            this.countDownThreshold = i;
            return;
        }
        if (j == DXAENEWCOUNTDOWNVIEW_COUNTDOWNUNITCOLOR) {
            this.countDownUnitColor = i;
            return;
        }
        if (j == DXAENEWCOUNTDOWNVIEW_FORMATTIMETEXTCOLOR) {
            this.formatTimeTextColor = i;
            return;
        }
        if (j == DXAENEWCOUNTDOWNVIEW_FORMATTIMETEXTSIZE) {
            this.formatTimeTextSize = i;
            return;
        }
        if (j == DXAENEWCOUNTDOWNVIEW_ISANGLEROUNDED) {
            this.isAngleRounded = i != 0;
            return;
        }
        if (j == DXAENEWCOUNTDOWNVIEW_ISABSOLUTECENTER) {
            this.isAbsoluteCenter = i != 0;
            return;
        }
        if (j == DXAENEWCOUNTDOWNVIEW_LEADINGTEXTCOLOR) {
            this.leadingTextColor = i;
            return;
        }
        if (j == DXAENEWCOUNTDOWNVIEW_LEADINGTEXTSIZE) {
            this.leadingTextSize = i;
        } else if (j == DXAENEWCOUNTDOWNVIEW_PLAINMODE) {
            this.plainMode = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetLongAttribute(long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "565935938")) {
            iSurgeon.surgeon$dispatch("565935938", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)});
        } else if (j == 8063841218935155677L) {
            this.timestamp = j2;
        } else {
            super.onSetLongAttribute(j, j2);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1426343959")) {
            iSurgeon.surgeon$dispatch("1426343959", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == DXAENEWCOUNTDOWNVIEW_COUNTDOWNTEXTFONT) {
            this.countDownTextFont = str;
            return;
        }
        if (j == DXAENEWCOUNTDOWNVIEW_FORMATTIMETEXTFONT) {
            this.formatTimeTextFont = str;
            return;
        }
        if (j == DXAENEWCOUNTDOWNVIEW_LEADINGTEXT) {
            this.leadingText = str;
            return;
        }
        if (j == DXAENEWCOUNTDOWNVIEW_LEADINGTEXTFONT) {
            this.leadingTextFont = str;
        } else if (j == 19483287734262L) {
            this.style = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
