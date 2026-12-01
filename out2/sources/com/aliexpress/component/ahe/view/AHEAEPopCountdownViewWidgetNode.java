package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.widgets.CountdownView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEPopCountdownViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAEPOPCOUNTDOWNVIEW_AEPOPCOUNTDOWNVIEW = 1767693474796073251L;
    public static final long DXAEPOPCOUNTDOWNVIEW_COUNTDOWNTIME = 7210855055772762941L;
    public static final long DXAEPOPCOUNTDOWNVIEW_FONTSIZE = 2639694846181456986L;
    public static final long DXAEPOPCOUNTDOWNVIEW_ONCOUNTDOWNFINISHED = 6789334125801325243L;
    public static final long DXAEPOPCOUNTDOWNVIEW_TEXTCOLOR = 5737767606580872653L;
    private CountdownView countdownView;
    private int countDownTIme = 3;
    private double fontSize = 15.0d;
    private int textColor = 16595023;

    @WidgetNode(id = AHEAEPopCountdownViewWidgetNode.DXAEPOPCOUNTDOWNVIEW_AEPOPCOUNTDOWNVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1576473957") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1576473957", new Object[]{this, obj}) : new AHEAEPopCountdownViewWidgetNode();
        }
    }

    public class a implements kv1.a<kotlin.l> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final Object invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1079806966")) {
                return (kotlin.l) iSurgeon.surgeon$dispatch("-1079806966", new Object[]{this});
            }
            AHEAEPopCountdownViewWidgetNode.this.onCountDownFinished();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCountDownFinished() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "872769622")) {
            iSurgeon.surgeon$dispatch("872769622", new Object[]{this});
        } else {
            postEvent(new p4.c(DXAEPOPCOUNTDOWNVIEW_ONCOUNTDOWNFINISHED));
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1612370226") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1612370226", new Object[]{this, obj}) : new AHEAEPopCountdownViewWidgetNode();
    }

    public double getDefaultValueForDoubleAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1139721017")) {
            return ((Double) iSurgeon.surgeon$dispatch("-1139721017", new Object[]{this, Long.valueOf(j)})).doubleValue();
        }
        if (j == DXAEPOPCOUNTDOWNVIEW_FONTSIZE) {
            return 15.0d;
        }
        return super.getDefaultValueForDoubleAttr(j);
    }

    public int getDefaultValueForIntAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-682904870")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-682904870", new Object[]{this, Long.valueOf(j)})).intValue();
        }
        if (j == DXAEPOPCOUNTDOWNVIEW_COUNTDOWNTIME) {
            return 3;
        }
        if (j == 5737767606580872653L) {
            return 16595023;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1109046818")) {
            iSurgeon.surgeon$dispatch("-1109046818", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1830912806")) {
            iSurgeon.surgeon$dispatch("-1830912806", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEPopCountdownViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAEPopCountdownViewWidgetNode aHEAEPopCountdownViewWidgetNode = (AHEAEPopCountdownViewWidgetNode) aHEWidgetNode;
        this.countDownTIme = aHEAEPopCountdownViewWidgetNode.countDownTIme;
        this.fontSize = aHEAEPopCountdownViewWidgetNode.fontSize;
        this.textColor = aHEAEPopCountdownViewWidgetNode.textColor;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1487847194")) {
            return (View) iSurgeon.surgeon$dispatch("1487847194", new Object[]{this, context});
        }
        CountdownView countdownView = new CountdownView(context);
        this.countdownView = countdownView;
        countdownView.setFontSize((float) this.fontSize);
        this.countdownView.setViewSize(-2, -2);
        this.countdownView.setCustomTextColor(this.textColor);
        return this.countdownView;
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1077631589")) {
            iSurgeon.surgeon$dispatch("-1077631589", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "861317664")) {
            iSurgeon.surgeon$dispatch("861317664", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        CountdownView countdownView = this.countdownView;
        if (countdownView == null) {
            return;
        }
        countdownView.startCountdown(this.countDownTIme, new a());
    }

    public void onSetDoubleAttribute(long j, double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "797098146")) {
            iSurgeon.surgeon$dispatch("797098146", new Object[]{this, Long.valueOf(j), Double.valueOf(d)});
        } else if (j == DXAEPOPCOUNTDOWNVIEW_FONTSIZE) {
            this.fontSize = d;
        } else {
            super.onSetDoubleAttribute(j, d);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1138995465")) {
            iSurgeon.surgeon$dispatch("1138995465", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == DXAEPOPCOUNTDOWNVIEW_COUNTDOWNTIME) {
            this.countDownTIme = i;
        } else if (j == 5737767606580872653L) {
            this.textColor = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }
}
