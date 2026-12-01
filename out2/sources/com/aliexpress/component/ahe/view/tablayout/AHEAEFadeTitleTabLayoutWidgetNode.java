package com.aliexpress.component.ahe.view.tablayout;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.snap.AHESnapScrollerLayoutWidgetNode;
import com.aliexpress.component.ahe.view.snap.GravitySnapRecyclerView;
import dc0.e;
import dc0.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEAEFadeTitleTabLayoutWidgetNode extends AHELayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEAEFADETITLETABLAYOUT_AEFADETITLETABLAYOUT = 566060458246184609L;
    public static final long DXAEFADETITLETABLAYOUT_BOTTOMLINECOLOR = -5736936311553038037L;
    public static final long DXAEFADETITLETABLAYOUT_INDICATORCOLOR = -5151416374116397110L;
    public static final long DXAEFADETITLETABLAYOUT_INDICATORHEIGHT = -3761529437537503451L;
    public static final long DXAEFADETITLETABLAYOUT_ONCHANGE = 5288679823228297259L;
    public static final long DXAEFADETITLETABLAYOUT_RELATEDCOMPONENTID = -4472384284971071661L;
    public static final long DXAEFADETITLETABLAYOUT_SELECTEDINDEX = 4437946449641611086L;
    public static final long DXAEFADETITLETABLAYOUT_SELECTEDITEMSCALE = 3355021268197636049L;
    public static final long DXAEFADETITLETABLAYOUT_SHOWINDICATOR = -3765027987112450965L;
    private String relatedComponentId;
    private int selectedIndex;
    private int bottomLineColor = Color.parseColor("#66DEDEDE");
    private int indicatorColor = Color.parseColor("#D6D1CF");
    private int indicatorHeight = -1;
    private double selectedItemScale = 0.4d;
    private boolean showIndicator = true;

    @WidgetNode(id = AHEAEFadeTitleTabLayoutWidgetNode.AHEAEFADETITLETABLAYOUT_AEFADETITLETABLAYOUT)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1363848212") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1363848212", new Object[]{this, obj}) : new AHEAEFadeTitleTabLayoutWidgetNode();
        }
    }

    public class a implements e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AHESnapScrollerLayoutWidgetNode a;
        public final /* synthetic */ AnimationTabLayout b;

        public a(AHESnapScrollerLayoutWidgetNode aHESnapScrollerLayoutWidgetNode, AnimationTabLayout animationTabLayout) {
            this.a = aHESnapScrollerLayoutWidgetNode;
            this.b = animationTabLayout;
        }

        @Override // dc0.e
        public final void a(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-981493261")) {
                iSurgeon.surgeon$dispatch("-981493261", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            AHESnapScrollerLayoutWidgetNode aHESnapScrollerLayoutWidgetNode = this.a;
            GravitySnapRecyclerView nativeView = aHESnapScrollerLayoutWidgetNode.getNativeView();
            if (nativeView != null) {
                nativeView.smoothScrollToPosition(this.b.getRealPosition(nativeView.getCurrentSnappedPosition(), i));
                aHESnapScrollerLayoutWidgetNode.stopAutoScroll();
            }
        }
    }

    public class b implements com.aliexpress.component.ahe.view.snap.a.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AnimationTabLayout a;

        public b(AnimationTabLayout animationTabLayout) {
            this.a = animationTabLayout;
        }

        @Override // com.aliexpress.component.ahe.view.snap.a.c
        public final void a(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "384069849")) {
                iSurgeon.surgeon$dispatch("384069849", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.a.changeTap(i);
            }
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-436870019") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-436870019", new Object[]{this, obj}) : new AHEAEFadeTitleTabLayoutWidgetNode();
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "303604815")) {
            iSurgeon.surgeon$dispatch("303604815", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "384319689")) {
            iSurgeon.surgeon$dispatch("384319689", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAEFadeTitleTabLayoutWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AHEAEFadeTitleTabLayoutWidgetNode aHEAEFadeTitleTabLayoutWidgetNode = (AHEAEFadeTitleTabLayoutWidgetNode) aHEWidgetNode;
        this.bottomLineColor = aHEAEFadeTitleTabLayoutWidgetNode.bottomLineColor;
        this.indicatorColor = aHEAEFadeTitleTabLayoutWidgetNode.indicatorColor;
        this.indicatorHeight = aHEAEFadeTitleTabLayoutWidgetNode.indicatorHeight;
        this.relatedComponentId = aHEAEFadeTitleTabLayoutWidgetNode.relatedComponentId;
        this.selectedIndex = aHEAEFadeTitleTabLayoutWidgetNode.selectedIndex;
        this.selectedItemScale = aHEAEFadeTitleTabLayoutWidgetNode.selectedItemScale;
        this.showIndicator = aHEAEFadeTitleTabLayoutWidgetNode.showIndicator;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "979227273") ? (View) iSurgeon.surgeon$dispatch("979227273", new Object[]{this, context}) : new AnimationTabLayout(context);
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-933438660")) {
            iSurgeon.surgeon$dispatch("-933438660", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onLayout(z, i, i2, i3, i4);
        }
    }

    public void onMeasure(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-182082678")) {
            iSurgeon.surgeon$dispatch("-182082678", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onMeasure(i, i2);
        }
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2020997999")) {
            iSurgeon.surgeon$dispatch("-2020997999", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (view instanceof AnimationTabLayout) {
            AnimationTabLayout animationTabLayout = (AnimationTabLayout) view;
            animationTabLayout.setConfig(new f(this.showIndicator, this.indicatorHeight, this.bottomLineColor, this.indicatorColor, this.selectedIndex, this.selectedItemScale, getListData()), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            if (this.relatedComponentId == null || getAHERuntimeContext() == null || getAHERuntimeContext().Q() == null) {
                return;
            }
            AHESnapScrollerLayoutWidgetNode aHESnapScrollerLayoutWidgetNodeQueryWidgetNodeByUserId = getAHERuntimeContext().Q().queryWidgetNodeByUserId(this.relatedComponentId);
            if (aHESnapScrollerLayoutWidgetNodeQueryWidgetNodeByUserId instanceof AHESnapScrollerLayoutWidgetNode) {
                AnimationTabLayout animationTabLayout2 = (AnimationTabLayout) view;
                animationTabLayout.setTabChangListener(new a(aHESnapScrollerLayoutWidgetNodeQueryWidgetNodeByUserId, animationTabLayout2));
                aHESnapScrollerLayoutWidgetNodeQueryWidgetNodeByUserId.setSnapListener(new b(animationTabLayout2));
            }
        }
    }

    public void onSetDoubleAttribute(long j, double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1653930157")) {
            iSurgeon.surgeon$dispatch("-1653930157", new Object[]{this, Long.valueOf(j), Double.valueOf(d)});
        } else if (j == DXAEFADETITLETABLAYOUT_SELECTEDITEMSCALE) {
            this.selectedItemScale = d;
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onSetDoubleAttribute(j, d);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "651907064")) {
            iSurgeon.surgeon$dispatch("651907064", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == DXAEFADETITLETABLAYOUT_BOTTOMLINECOLOR) {
            this.bottomLineColor = i;
            return;
        }
        if (j == DXAEFADETITLETABLAYOUT_INDICATORCOLOR) {
            this.indicatorColor = i;
            return;
        }
        if (j == DXAEFADETITLETABLAYOUT_INDICATORHEIGHT) {
            this.indicatorHeight = i;
            return;
        }
        if (j == DXAEFADETITLETABLAYOUT_SELECTEDINDEX) {
            this.selectedIndex = i;
        } else if (j == DXAEFADETITLETABLAYOUT_SHOWINDICATOR) {
            this.showIndicator = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1619690261")) {
            iSurgeon.surgeon$dispatch("1619690261", new Object[]{this, Long.valueOf(j), str});
        } else if (j == DXAEFADETITLETABLAYOUT_RELATEDCOMPONENTID) {
            this.relatedComponentId = str;
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onSetStringAttribute(j, str);
        }
    }
}
