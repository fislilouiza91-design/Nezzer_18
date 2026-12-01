package com.aliexpress.android.moduleaisku.ui.view.ahe;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.ahe.android.hybridengine.widget.AHETextViewWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.utils.a;
import com.taobao.tao.log.TLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuAHAEDetailTextViewWidgetNode extends AHETextViewWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAEDETAILTEXTVIEW_AEDETAILTEXTVIEW = -230002115669021399L;
    public static final long DXAEDETAILTEXTVIEW_ISBOLD = 9423384817756195L;
    public static final long DXAEDETAILTEXTVIEW_LINESPACING = -2369181291898902408L;
    public static final long DXAEDETAILTEXTVIEW_TEXTCOLOR = 5737767606580872653L;
    private String isBold;
    private double lineSpacing;
    private String textColor;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "157612648") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("157612648", new Object[]{this, obj}) : new AISkuAHAEDetailTextViewWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "614319825") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("614319825", new Object[]{this, obj}) : new AISkuAHAEDetailTextViewWidgetNode();
    }

    public void onBeforeMeasure(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1792177849")) {
            iSurgeon.surgeon$dispatch("-1792177849", new Object[]{this, textView});
            return;
        }
        try {
            textView.setLineSpacing(a.a(textView.getContext(), (float) this.lineSpacing), 1.0f);
        } catch (Exception e) {
            TLog.loge("detail", "AHEAEDetailTextViewWidgetNode", e.toString());
        }
        super.onBeforeMeasure(textView);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2036662139")) {
            iSurgeon.surgeon$dispatch("2036662139", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "93193757")) {
            iSurgeon.surgeon$dispatch("93193757", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AISkuAHAEDetailTextViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AISkuAHAEDetailTextViewWidgetNode aISkuAHAEDetailTextViewWidgetNode = (AISkuAHAEDetailTextViewWidgetNode) aHEWidgetNode;
        this.isBold = aISkuAHAEDetailTextViewWidgetNode.isBold;
        this.lineSpacing = aISkuAHAEDetailTextViewWidgetNode.lineSpacing;
        this.textColor = aISkuAHAEDetailTextViewWidgetNode.textColor;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2143511005") ? (View) iSurgeon.surgeon$dispatch("2143511005", new Object[]{this, context}) : super.onCreateView(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-286072610")) {
            iSurgeon.surgeon$dispatch("-286072610", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-287940675")) {
            iSurgeon.surgeon$dispatch("-287940675", new Object[]{this, context, view});
            return;
        }
        try {
            if (view instanceof TextView) {
                double d = this.lineSpacing;
                if (d > 0.0d) {
                    ((TextView) view).setLineSpacing(a.a(context, (float) d), 1.0f);
                }
            }
        } catch (Throwable th) {
            TLog.loge("detail", "AHEAEDetailTextViewWidgetNode", th.toString());
        }
        super.onRenderView(context, view);
        try {
            if (view instanceof TextView) {
                BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
                v7.a.c.getClass();
                Typeface typefaceB = v7.a.a.b(1, baseInitApplication);
                Typeface typefaceB2 = v7.a.a.b(0, com.aidc.immortal.a.a);
                if ("true".equals(this.isBold)) {
                    if (typefaceB != null) {
                        ((TextView) view).setTypeface(typefaceB);
                    } else {
                        ((TextView) view).setTypeface(Typeface.DEFAULT_BOLD);
                    }
                } else if (typefaceB2 != null) {
                    ((TextView) view).setTypeface(typefaceB2);
                } else {
                    ((TextView) view).setTypeface(Typeface.DEFAULT);
                }
                if (TextUtils.isEmpty(this.textColor)) {
                    ((TextView) view).setTextColor(Color.parseColor("#191919"));
                } else {
                    ((TextView) view).setTextColor(Color.parseColor(this.textColor));
                }
            }
        } catch (Exception e) {
            TLog.loge("detail", "AHEAEDetailTextViewWidgetNode", e.toString());
        }
    }

    public void onSetDoubleAttribute(long j, double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1278209407")) {
            iSurgeon.surgeon$dispatch("1278209407", new Object[]{this, Long.valueOf(j), Double.valueOf(d)});
        } else if (j == DXAEDETAILTEXTVIEW_LINESPACING) {
            this.lineSpacing = d;
        } else {
            super.onSetDoubleAttribute(j, d);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1820408425")) {
            iSurgeon.surgeon$dispatch("1820408425", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == 9423384817756195L) {
            this.isBold = str;
        } else if (j == 5737767606580872653L) {
            this.textColor = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
