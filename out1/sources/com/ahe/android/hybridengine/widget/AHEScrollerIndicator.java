package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.view.AHENativeScrollerIndicator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEScrollerIndicator extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_SCROLLER_INDICATOR = 4185989886676328692L;
    public static final long AHE_SCROLLER_INDICATOR_COLOR = -5151416374116397110L;
    public static final long AHE_SCROLLER_INDICATOR_INDICATOR_RATIO = -5150348073123091510L;
    public static final int DEFAULT_INDICATOR_BG_COLOR = -2171170;
    public static final int DEFAULT_INDICATOR_COLOR = -35072;
    public static final double DEFAULT_INDICATOR_RATIO = 0.5d;
    private int indicatorColor = DEFAULT_INDICATOR_COLOR;
    private double indicatorRatio = 0.5d;

    @WidgetNode(id = AHEScrollerIndicator.AHE_SCROLLER_INDICATOR)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2074110078") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("2074110078", new Object[]{this, obj}) : new AHEScrollerIndicator();
        }
    }

    public AHEScrollerIndicator() {
        this.backGroundColor = DEFAULT_INDICATOR_BG_COLOR;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1290032409") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1290032409", new Object[]{this, obj}) : new AHEScrollerIndicator();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public double getDefaultValueForDoubleAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1595603552")) {
            return ((Double) iSurgeon.surgeon$dispatch("1595603552", new Object[]{this, Long.valueOf(j10)})).doubleValue();
        }
        if (j10 == AHE_SCROLLER_INDICATOR_INDICATOR_RATIO) {
            return 0.5d;
        }
        return super.getDefaultValueForDoubleAttr(j10);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721269279")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1721269279", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (j10 == -5151416374116397110L) {
            return DEFAULT_INDICATOR_COLOR;
        }
        return (j10 == -2819959685970048978L || j10 == 1220053796130205994L) ? DEFAULT_INDICATOR_BG_COLOR : super.getDefaultValueForIntAttr(j10);
    }

    public int getIndicatorColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "632161564") ? ((Integer) iSurgeon.surgeon$dispatch("632161564", new Object[]{this})).intValue() : this.indicatorColor;
    }

    public double getIndicatorRatio() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1687765871") ? ((Double) iSurgeon.surgeon$dispatch("1687765871", new Object[]{this})).doubleValue() : this.indicatorRatio;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1528768691")) {
            iSurgeon.surgeon$dispatch("1528768691", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        if (aHEWidgetNode instanceof AHEScrollerIndicator) {
            AHEScrollerIndicator aHEScrollerIndicator = (AHEScrollerIndicator) aHEWidgetNode;
            this.indicatorColor = aHEScrollerIndicator.indicatorColor;
            this.indicatorRatio = aHEScrollerIndicator.indicatorRatio;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-313966733") ? (View) iSurgeon.surgeon$dispatch("-313966733", new Object[]{this, context}) : new AHENativeScrollerIndicator(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean onEvent(p4.c cVar) {
        AHENativeScrollerIndicator aHENativeScrollerIndicator;
        p4.l lVar;
        RecyclerView recyclerViewH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1163863477")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1163863477", new Object[]{this, cVar})).booleanValue();
        }
        if (super.onEvent(cVar)) {
            return true;
        }
        if (cVar.b() != 5288751146867425108L || (aHENativeScrollerIndicator = (AHENativeScrollerIndicator) getAHERuntimeContext().K()) == null || (recyclerViewH = (lVar = (p4.l) cVar).h()) == null) {
            return false;
        }
        if (((LinearLayoutManager) recyclerViewH.getLayoutManager()).getOrientation() == 1) {
            aHENativeScrollerIndicator.setHorizontal(false);
            return true;
        }
        int i10 = lVar.f().f5046a - lVar.i().f5046a;
        aHENativeScrollerIndicator.refreshScrollIndicator(i10 > 0 ? ((double) lVar.g()) / ((double) i10) : 0.0d, this.indicatorRatio, getMeasuredWidth(), getMeasuredHeight());
        return true;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "839660775")) {
            iSurgeon.surgeon$dispatch("839660775", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        AHEScrollerIndicator aHEScrollerIndicator = (AHEScrollerIndicator) getAHERuntimeContext().b0();
        AHENativeScrollerIndicator aHENativeScrollerIndicator = (AHENativeScrollerIndicator) view;
        aHENativeScrollerIndicator.setScrollBarThumbColor(tryFetchDarkModeColor("indicatorColor", 2, aHEScrollerIndicator.indicatorColor));
        aHENativeScrollerIndicator.refreshScrollIndicator(0.0d, aHEScrollerIndicator.indicatorRatio, aHEScrollerIndicator.getMeasuredWidth(), aHEScrollerIndicator.getMeasuredHeight());
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetDoubleAttribute(long j10, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-775541463")) {
            iSurgeon.surgeon$dispatch("-775541463", new Object[]{this, Long.valueOf(j10), Double.valueOf(d10)});
        } else if (j10 == AHE_SCROLLER_INDICATOR_INDICATOR_RATIO) {
            this.indicatorRatio = d10 > 0.0d ? Math.min(1.0d, d10) : 0.5d;
        } else {
            super.onSetDoubleAttribute(j10, d10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1928849890")) {
            iSurgeon.surgeon$dispatch("1928849890", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
        } else if (j10 == -5151416374116397110L) {
            this.indicatorColor = i10;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void setBackground(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1343608111")) {
            iSurgeon.surgeon$dispatch("1343608111", new Object[]{this, view});
            return;
        }
        AHENativeScrollerIndicator aHENativeScrollerIndicator = (AHENativeScrollerIndicator) view;
        aHENativeScrollerIndicator.setRadii((float) (((double) getMeasuredHeight()) * 0.5d));
        aHENativeScrollerIndicator.setScrollBarTrackColor(this.backGroundColor);
    }

    public void setIndicatorColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "658412806")) {
            iSurgeon.surgeon$dispatch("658412806", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.indicatorColor = i10;
        }
    }

    public void setIndicatorRatio(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-977596695")) {
            iSurgeon.surgeon$dispatch("-977596695", new Object[]{this, Double.valueOf(d10)});
        } else {
            this.indicatorRatio = d10;
        }
    }
}
