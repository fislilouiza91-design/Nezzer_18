package com.aliexpress.android.moduleaisku.ui.view.ahe;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.view.AISkuDetailMarketInfoCountDownView;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.taobao.tao.log.TLog;
import pm0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuAEHAEMarketInfoCountDownViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAEMARKETINFOCOUNTDOWNVIEW_AEMARKETINFOCOUNTDOWNVIEW = 5507136800715303883L;
    public static final long DXAEMARKETINFOCOUNTDOWNVIEW_END = 518607882;
    public static final long DXAEMARKETINFOCOUNTDOWNVIEW_LABEL = 18464863811493L;
    public static final long DXAEMARKETINFOCOUNTDOWNVIEW_LEFTDISTANCE = 1837806781228663778L;
    public static final long DXAEMARKETINFOCOUNTDOWNVIEW_RIGHTDISTANCE = 7179522081808276054L;
    public static final long DXAEMARKETINFOCOUNTDOWNVIEW_SHOWBACKGROUNDCOLOR = 5806262278897400019L;
    public static final long DXAEMARKETINFOCOUNTDOWNVIEW_SHOWCOUNTDOWN = -7569987237275810417L;
    public static final long DXAEMARKETINFOCOUNTDOWNVIEW_SLOGANIMG = 6337397340746849962L;
    public static final long DXAEMARKETINFOCOUNTDOWNVIEW_TEXTCOLOR = 5737767606580872653L;
    public static final long DXAEMARKETINFOCOUNTDOWNVIEW_TICKBACKGROUNDCOLOR = -5205778052514994243L;
    private long end;
    private String label;
    private double leftDistance;
    private double rightDistance;
    private boolean showBackgroundColor;
    private boolean showCountdown;
    private String sloganImg;
    private String textColor;
    private String tickBackgroundColor;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-810256610") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-810256610", new Object[]{this, obj}) : new AISkuAEHAEMarketInfoCountDownViewWidgetNode();
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1962432903") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1962432903", new Object[]{this, obj}) : new AISkuAEHAEMarketInfoCountDownViewWidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "344232453")) {
            iSurgeon.surgeon$dispatch("344232453", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-458494125")) {
            iSurgeon.surgeon$dispatch("-458494125", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AISkuAEHAEMarketInfoCountDownViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AISkuAEHAEMarketInfoCountDownViewWidgetNode aISkuAEHAEMarketInfoCountDownViewWidgetNode = (AISkuAEHAEMarketInfoCountDownViewWidgetNode) aHEWidgetNode;
        this.tickBackgroundColor = aISkuAEHAEMarketInfoCountDownViewWidgetNode.tickBackgroundColor;
        this.end = aISkuAEHAEMarketInfoCountDownViewWidgetNode.end;
        this.label = aISkuAEHAEMarketInfoCountDownViewWidgetNode.label;
        this.leftDistance = aISkuAEHAEMarketInfoCountDownViewWidgetNode.leftDistance;
        this.rightDistance = aISkuAEHAEMarketInfoCountDownViewWidgetNode.rightDistance;
        this.showBackgroundColor = aISkuAEHAEMarketInfoCountDownViewWidgetNode.showBackgroundColor;
        this.showCountdown = aISkuAEHAEMarketInfoCountDownViewWidgetNode.showCountdown;
        this.sloganImg = aISkuAEHAEMarketInfoCountDownViewWidgetNode.sloganImg;
        this.textColor = aISkuAEHAEMarketInfoCountDownViewWidgetNode.textColor;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2088916499") ? (View) iSurgeon.surgeon$dispatch("2088916499", new Object[]{this, context}) : new AISkuDetailMarketInfoCountDownView(context);
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1316507156")) {
            iSurgeon.surgeon$dispatch("1316507156", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.onMeasure(i, i2);
        }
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
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1980370361")) {
            iSurgeon.surgeon$dispatch("-1980370361", new Object[]{this, context, view});
            return;
        }
        try {
            if (view instanceof AISkuDetailMarketInfoCountDownView) {
                ((AISkuDetailMarketInfoCountDownView) view).startCountDown(this.label, 0L, this.end, b.c(), Boolean.valueOf(this.showCountdown), null);
                ((AISkuDetailMarketInfoCountDownView) view).setColorTheme(Color.parseColor(this.textColor), Color.parseColor(this.tickBackgroundColor), AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR, AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR, AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
            }
        } catch (Exception e) {
            e.printStackTrace();
            TLog.loge("AHEAEMarketInfoCountDownViewWidgetNode", e.toString());
        }
    }

    public void onSetDoubleAttribute(long j, double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1167244663")) {
            iSurgeon.surgeon$dispatch("-1167244663", new Object[]{this, Long.valueOf(j), Double.valueOf(d)});
            return;
        }
        if (j == DXAEMARKETINFOCOUNTDOWNVIEW_LEFTDISTANCE) {
            this.leftDistance = d;
        } else if (j == DXAEMARKETINFOCOUNTDOWNVIEW_RIGHTDISTANCE) {
            this.rightDistance = d;
        } else {
            super.onSetDoubleAttribute(j, d);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1825034370")) {
            iSurgeon.surgeon$dispatch("1825034370", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == DXAEMARKETINFOCOUNTDOWNVIEW_SHOWBACKGROUNDCOLOR) {
            this.showBackgroundColor = i != 0;
        } else if (j == -7569987237275810417L) {
            this.showCountdown = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetLongAttribute(long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1199789638")) {
            iSurgeon.surgeon$dispatch("-1199789638", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)});
        } else if (j == 518607882) {
            this.end = j2;
        } else {
            super.onSetLongAttribute(j, j2);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1112843617")) {
            iSurgeon.surgeon$dispatch("-1112843617", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == DXAEMARKETINFOCOUNTDOWNVIEW_TICKBACKGROUNDCOLOR) {
            this.tickBackgroundColor = str;
            return;
        }
        if (j == 18464863811493L) {
            this.label = str;
            return;
        }
        if (j == DXAEMARKETINFOCOUNTDOWNVIEW_SLOGANIMG) {
            this.sloganImg = str;
        } else if (j == 5737767606580872653L) {
            this.textColor = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }
}
