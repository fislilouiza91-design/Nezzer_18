package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.view.AHENativeBouncePageIndicator;
import com.ahe.android.hybridengine.view.AHENativePageIndicator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEPageIndicator extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEPAGEINDICATOR_ITEMMARGIN = -884050990290307049L;
    public static final long AHEPAGEINDICATOR_ITEMROUNDDIAMETER = -8559743205145630989L;
    public static final long AHEPAGEINDICATOR_ITEMSELECTEDBORDERCOLOR = 956057309702335052L;
    public static final long AHEPAGEINDICATOR_ITEMSELECTEDBORDERWIDTH = 1687099697943502157L;
    public static final long AHEPAGEINDICATOR_ITEMUNSELECTEDBORDERCOLOR = -2071489811568019695L;
    public static final long AHEPAGEINDICATOR_ITEMUNSELECTEDBORDERWIDTH = 852679479955548690L;
    public static final long AHEPAGEINDICATOR_MAXDISPLAYCOUNT = -3284462966979738828L;
    public static final long AHE_PAGE_INDICATOR = -4649639459667590873L;
    public static final long AHE_PAGE_INDICATOR_HIDES_FOR_SINGLE_PAGE = 5486881853309576485L;
    public static final long AHE_PAGE_INDICATOR_OFF_COLOR = 5279668588453924930L;
    public static final long AHE_PAGE_INDICATOR_ON_COLOR = 5176469557014791523L;
    public static final long AHE_PAGE_INDICATOR_PAGE_COUNT = 7816476278377541039L;
    public static final int DEFAULT_OFF_COLOR = 14606046;
    public static final int DEFAULT_ON_COLOR = 16742144;
    private boolean hidesForSinglePage;
    private int itemSelectedBorderColor;
    private int itemSelectedBorderWidth;
    private int itemUnSelectedBorderColor;
    private int itemUnSelectedBorderWidth;
    private int maxDisplayCount;
    private int pageCount;
    private int pageIndex;
    private int onColor = DEFAULT_ON_COLOR;
    private int offColor = DEFAULT_OFF_COLOR;
    private int itemRoundDiameter = o6.d.i(AHEngine.p(), 16, "8ap");
    private int itemMargin = o6.d.i(AHEngine.p(), 9, "3ap");

    @WidgetNode(id = AHEPageIndicator.AHE_PAGE_INDICATOR)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "866345865") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("866345865", new Object[]{this, obj}) : new AHEPageIndicator();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-993795854") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-993795854", new Object[]{this, obj}) : new AHEPageIndicator();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "200011062")) {
            return ((Integer) iSurgeon.surgeon$dispatch("200011062", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (j10 == 5176469557014791523L) {
            return DEFAULT_ON_COLOR;
        }
        if (j10 == 5279668588453924930L) {
            return DEFAULT_OFF_COLOR;
        }
        if (j10 == AHEPAGEINDICATOR_ITEMUNSELECTEDBORDERWIDTH || AHEPAGEINDICATOR_ITEMSELECTEDBORDERCOLOR == j10 || AHEPAGEINDICATOR_ITEMSELECTEDBORDERWIDTH == j10 || AHEPAGEINDICATOR_ITEMUNSELECTEDBORDERCOLOR == j10) {
            return 0;
        }
        if (j10 == AHEPAGEINDICATOR_ITEMMARGIN) {
            return o6.d.i(AHEngine.p(), 9, "3ap");
        }
        if (j10 == AHEPAGEINDICATOR_ITEMROUNDDIAMETER) {
            return o6.d.i(AHEngine.p(), 16, "8ap");
        }
        if (j10 == AHEPAGEINDICATOR_MAXDISPLAYCOUNT) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j10);
    }

    public int getItemMargin() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-767655302") ? ((Integer) iSurgeon.surgeon$dispatch("-767655302", new Object[]{this})).intValue() : this.itemMargin;
    }

    public int getItemRoundDiameter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1257786829") ? ((Integer) iSurgeon.surgeon$dispatch("1257786829", new Object[]{this})).intValue() : this.itemRoundDiameter;
    }

    public int getMaxDisplayCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-968095900") ? ((Integer) iSurgeon.surgeon$dispatch("-968095900", new Object[]{this})).intValue() : this.maxDisplayCount;
    }

    public int getOffColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1747878343") ? ((Integer) iSurgeon.surgeon$dispatch("1747878343", new Object[]{this})).intValue() : this.offColor;
    }

    public int getOnColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2074812495") ? ((Integer) iSurgeon.surgeon$dispatch("-2074812495", new Object[]{this})).intValue() : this.onColor;
    }

    public int getPageCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "811746293") ? ((Integer) iSurgeon.surgeon$dispatch("811746293", new Object[]{this})).intValue() : this.pageCount;
    }

    public int getPageIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1296281938") ? ((Integer) iSurgeon.surgeon$dispatch("1296281938", new Object[]{this})).intValue() : this.pageIndex;
    }

    public boolean isHidesForSinglePage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "29971511") ? ((Boolean) iSurgeon.surgeon$dispatch("29971511", new Object[]{this})).booleanValue() : this.hidesForSinglePage;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1676149250")) {
            iSurgeon.surgeon$dispatch("-1676149250", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        if (aHEWidgetNode instanceof AHEPageIndicator) {
            AHEPageIndicator aHEPageIndicator = (AHEPageIndicator) aHEWidgetNode;
            this.hidesForSinglePage = aHEPageIndicator.hidesForSinglePage;
            this.pageCount = aHEPageIndicator.pageCount;
            this.pageIndex = aHEPageIndicator.pageIndex;
            this.offColor = aHEPageIndicator.offColor;
            this.onColor = aHEPageIndicator.onColor;
            this.itemMargin = aHEPageIndicator.itemMargin;
            this.itemRoundDiameter = aHEPageIndicator.itemRoundDiameter;
            this.itemSelectedBorderColor = aHEPageIndicator.itemSelectedBorderColor;
            this.itemSelectedBorderWidth = aHEPageIndicator.itemSelectedBorderWidth;
            this.itemUnSelectedBorderColor = aHEPageIndicator.itemUnSelectedBorderColor;
            this.itemUnSelectedBorderWidth = aHEPageIndicator.itemUnSelectedBorderWidth;
            if (getDefaultValueForIntAttr(AHEPAGEINDICATOR_MAXDISPLAYCOUNT) != 1 || (i10 = aHEPageIndicator.maxDisplayCount) == 0) {
                return;
            }
            this.maxDisplayCount = i10;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1157526078")) {
            return (View) iSurgeon.surgeon$dispatch("1157526078", new Object[]{this, context});
        }
        return (getDefaultValueForIntAttr(AHEPAGEINDICATOR_MAXDISPLAYCOUNT) != 1 || this.maxDisplayCount == 0) ? new AHENativePageIndicator(context) : new AHENativeBouncePageIndicator(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean onEvent(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "134634880")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("134634880", new Object[]{this, cVar})).booleanValue();
        }
        if (super.onEvent(cVar)) {
            return true;
        }
        if (cVar.b() != -8975195222378757716L) {
            return false;
        }
        if (this.pageCount <= 0) {
            return true;
        }
        p4.g gVar = (p4.g) cVar;
        if (getDefaultValueForIntAttr(AHEPAGEINDICATOR_MAXDISPLAYCOUNT) != 1 || this.maxDisplayCount == 0) {
            AHENativePageIndicator aHENativePageIndicator = (AHENativePageIndicator) getAHERuntimeContext().K();
            if (aHENativePageIndicator != null) {
                aHENativePageIndicator.setSelectedView(gVar.f15251d);
            }
        } else {
            AHENativeBouncePageIndicator aHENativeBouncePageIndicator = (AHENativeBouncePageIndicator) getAHERuntimeContext().K();
            if (aHENativeBouncePageIndicator != null) {
                aHENativeBouncePageIndicator.setSelectedView(gVar.f15251d);
            }
        }
        this.pageIndex = gVar.f15251d;
        return true;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        int iB;
        int i12;
        int iB2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "337280703")) {
            iSurgeon.surgeon$dispatch("337280703", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int iA = AHEWidgetNode.AHEMeasureSpec.a(i10);
        int iA2 = AHEWidgetNode.AHEMeasureSpec.a(i11);
        boolean z10 = iA != 1073741824;
        boolean z11 = iA2 != 1073741824;
        if (z10 || z11) {
            if (z10) {
                int iMin = (getDefaultValueForIntAttr(AHEPAGEINDICATOR_MAXDISPLAYCOUNT) != 1 || (i12 = this.maxDisplayCount) == 0) ? this.pageCount : Math.min(i12, this.pageCount);
                if (iMin > 0) {
                    int i13 = 0;
                    while (iB2 < iMin) {
                        i13 += this.itemRoundDiameter;
                        if (iB2 != iMin - 1) {
                            i13 += this.itemMargin;
                        }
                        iB2++;
                    }
                    iB2 = i13;
                }
            } else {
                iB2 = AHEWidgetNode.AHEMeasureSpec.b(i10);
            }
            iB = z11 ? this.itemRoundDiameter : AHEWidgetNode.AHEMeasureSpec.b(i11);
        } else {
            iB2 = AHEWidgetNode.AHEMeasureSpec.b(i10);
            iB = AHEWidgetNode.AHEMeasureSpec.b(i11);
        }
        setMeasuredDimension(AHEWidgetNode.resolveSize(iB2, i10), AHEWidgetNode.resolveSize(iB, i11));
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        int i10;
        int i11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-788702340")) {
            iSurgeon.surgeon$dispatch("-788702340", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        AHEPageIndicator aHEPageIndicator = (AHEPageIndicator) getAHERuntimeContext().b0();
        if (getDefaultValueForIntAttr(AHEPAGEINDICATOR_MAXDISPLAYCOUNT) != 1 || this.maxDisplayCount == 0) {
            AHENativePageIndicator aHENativePageIndicator = (AHENativePageIndicator) view;
            aHENativePageIndicator.setItemRoundDiameter(aHEPageIndicator.itemRoundDiameter);
            aHENativePageIndicator.setItemMargin(aHEPageIndicator.itemMargin);
            aHENativePageIndicator.setItemSelectedBorderWidth(aHEPageIndicator.itemSelectedBorderWidth);
            aHENativePageIndicator.setItemSelectedBorderColor(aHEPageIndicator.itemSelectedBorderColor);
            aHENativePageIndicator.setItemUnSelectedBorderWidth(aHEPageIndicator.itemUnSelectedBorderWidth);
            aHENativePageIndicator.setItemUnSelectedBorderColor(aHEPageIndicator.itemUnSelectedBorderColor);
            int iTryFetchDarkModeColor = tryFetchDarkModeColor("onColor", 1, aHEPageIndicator.onColor);
            int iTryFetchDarkModeColor2 = tryFetchDarkModeColor("offColor", 1, aHEPageIndicator.offColor);
            aHENativePageIndicator.setSelectedDrawable(iTryFetchDarkModeColor);
            aHENativePageIndicator.setUnselectedDrawable(iTryFetchDarkModeColor2);
            if ((aHEPageIndicator.hidesForSinglePage && aHEPageIndicator.pageCount == 1) || (i10 = aHEPageIndicator.pageCount) <= 0) {
                aHENativePageIndicator.addChildViews(0, 0);
                return;
            } else {
                this.pageIndex = aHEPageIndicator.pageIndex;
                aHENativePageIndicator.addChildViews(i10, aHEPageIndicator.pageIndex);
                return;
            }
        }
        AHENativeBouncePageIndicator aHENativeBouncePageIndicator = (AHENativeBouncePageIndicator) view;
        aHENativeBouncePageIndicator.setItemRoundDiameter(aHEPageIndicator.itemRoundDiameter);
        aHENativeBouncePageIndicator.setItemMargin(aHEPageIndicator.itemMargin);
        aHENativeBouncePageIndicator.setItemSelectedBorderWidth(aHEPageIndicator.itemSelectedBorderWidth);
        aHENativeBouncePageIndicator.setItemSelectedBorderColor(aHEPageIndicator.itemSelectedBorderColor);
        aHENativeBouncePageIndicator.setItemUnSelectedBorderWidth(aHEPageIndicator.itemUnSelectedBorderWidth);
        aHENativeBouncePageIndicator.setItemUnSelectedBorderColor(aHEPageIndicator.itemUnSelectedBorderColor);
        int iTryFetchDarkModeColor3 = tryFetchDarkModeColor("onColor", 1, aHEPageIndicator.onColor);
        int iTryFetchDarkModeColor4 = tryFetchDarkModeColor("offColor", 1, aHEPageIndicator.offColor);
        aHENativeBouncePageIndicator.setSelectedDrawable(iTryFetchDarkModeColor3);
        aHENativeBouncePageIndicator.setUnselectedDrawable(iTryFetchDarkModeColor4);
        aHENativeBouncePageIndicator.setMaxDisplayCount(aHEPageIndicator.maxDisplayCount);
        if ((aHEPageIndicator.hidesForSinglePage && aHEPageIndicator.pageCount == 1) || (i11 = aHEPageIndicator.pageCount) <= 0) {
            aHENativeBouncePageIndicator.addChildViews(0, 0);
        } else {
            this.pageIndex = aHEPageIndicator.pageIndex;
            aHENativeBouncePageIndicator.addChildViews(i11, aHEPageIndicator.pageIndex);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1324361261")) {
            iSurgeon.surgeon$dispatch("1324361261", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == 5176469557014791523L) {
            this.onColor = i10;
            return;
        }
        if (j10 == 5279668588453924930L) {
            this.offColor = i10;
            return;
        }
        if (j10 == AHE_PAGE_INDICATOR_PAGE_COUNT) {
            this.pageCount = i10;
            return;
        }
        if (j10 == AHE_PAGE_INDICATOR_HIDES_FOR_SINGLE_PAGE) {
            this.hidesForSinglePage = i10 != 0;
            return;
        }
        if (j10 == AHEPAGEINDICATOR_ITEMMARGIN) {
            this.itemMargin = i10;
            return;
        }
        if (j10 == AHEPAGEINDICATOR_ITEMROUNDDIAMETER) {
            this.itemRoundDiameter = i10;
            return;
        }
        if (j10 == AHEPAGEINDICATOR_ITEMSELECTEDBORDERCOLOR) {
            this.itemSelectedBorderColor = i10;
            return;
        }
        if (j10 == AHEPAGEINDICATOR_ITEMSELECTEDBORDERWIDTH) {
            this.itemSelectedBorderWidth = i10;
            return;
        }
        if (j10 == AHEPAGEINDICATOR_ITEMUNSELECTEDBORDERCOLOR) {
            this.itemUnSelectedBorderColor = i10;
            return;
        }
        if (j10 == AHEPAGEINDICATOR_ITEMUNSELECTEDBORDERWIDTH) {
            this.itemUnSelectedBorderWidth = i10;
        } else if (j10 == AHEPAGEINDICATOR_MAXDISPLAYCOUNT) {
            this.maxDisplayCount = i10;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    public void setHidesForSinglePage(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1845621575")) {
            iSurgeon.surgeon$dispatch("1845621575", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.hidesForSinglePage = z10;
        }
    }

    public void setItemMargin(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1032366440")) {
            iSurgeon.surgeon$dispatch("1032366440", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.itemMargin = i10;
        }
    }

    public void setItemRoundDiameter(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-467365155")) {
            iSurgeon.surgeon$dispatch("-467365155", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.itemRoundDiameter = i10;
        }
    }

    public void setMaxDisplayCount(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1366956326")) {
            iSurgeon.surgeon$dispatch("1366956326", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.maxDisplayCount = i10;
        }
    }

    public void setOffColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-739563845")) {
            iSurgeon.surgeon$dispatch("-739563845", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.offColor = i10;
        }
    }

    public void setOnColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1666384263")) {
            iSurgeon.surgeon$dispatch("-1666384263", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.onColor = i10;
        }
    }

    public void setPageCount(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1857885621")) {
            iSurgeon.surgeon$dispatch("1857885621", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.pageCount = i10;
        }
    }

    public void setPageIndex(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-301378568")) {
            iSurgeon.surgeon$dispatch("-301378568", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.pageIndex = i10;
        }
    }
}
