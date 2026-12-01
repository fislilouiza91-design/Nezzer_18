package com.aliexpress.android.moduleaisku.ui.view.ahe;

import android.content.Context;
import android.view.View;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuAHEAEDetailFlexboxLayoutWidgetNode extends AHELayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEAEDETAILFLEXBOXLAYOUT_AEDETAILFLEXBOXLAYOUT = 8196525659735021380L;
    public static final long DXAEDETAILFLEXBOXLAYOUT_ALIGNITEMS = 3194409445967639319L;
    public static final long DXAEDETAILFLEXBOXLAYOUT_FLEXWRAP = 2636217293361580369L;
    public static final long DXAEDETAILFLEXBOXLAYOUT_HORIZONTALSPACING = -6251594311741365728L;
    public static final long DXAEDETAILFLEXBOXLAYOUT_MAXLINES = 4685059187929305417L;
    public static final long DXAEDETAILFLEXBOXLAYOUT_VERTICALSPACING = -5056928570775932882L;
    private int horizontalSpacing;
    private int maxLines;
    private int verticalSpacing;
    private List<AHEWidgetNode> mLineNodes = new ArrayList();
    private int lines = 0;
    private String alignItems = "center";
    private String flexWrap = "wrap";

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1552650493") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1552650493", new Object[]{this, obj}) : new AISkuAHEAEDetailFlexboxLayoutWidgetNode();
        }
    }

    private void layoutLineViews(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "148716699")) {
            iSurgeon.surgeon$dispatch("148716699", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        int width = getWidth();
        int marginRight = 0;
        for (int i2 = 0; i2 < this.mLineNodes.size(); i2++) {
            AHEWidgetNode aHEWidgetNode = this.mLineNodes.get(i2);
            if (aHEWidgetNode.getVisibility() != 2) {
                if (a.p(getAHERuntimeContext().q())) {
                    int marginRight2 = width - aHEWidgetNode.getMarginRight();
                    int iMax = Math.max(marginRight2 - aHEWidgetNode.getMeasuredWidth(), aHEWidgetNode.getMarginLeft());
                    int marginTop = aHEWidgetNode.getMarginTop() + i;
                    aHEWidgetNode.layout(iMax, marginTop, marginRight2, aHEWidgetNode.getMeasuredHeight() + marginTop);
                    width -= aHEWidgetNode.getMarginLeft() + (aHEWidgetNode.getMarginRight() + aHEWidgetNode.getMeasuredWidth());
                } else {
                    int marginLeft = aHEWidgetNode.getMarginLeft() + marginRight;
                    int marginTop2 = aHEWidgetNode.getMarginTop() + i;
                    aHEWidgetNode.layout(marginLeft, marginTop2, Math.min(aHEWidgetNode.getMeasuredWidth() + marginLeft, getWidth() - aHEWidgetNode.getMarginRight()), aHEWidgetNode.getMeasuredHeight() + marginTop2);
                    marginRight = aHEWidgetNode.getMarginRight() + aHEWidgetNode.getMarginLeft() + aHEWidgetNode.getMeasuredWidth() + marginRight;
                }
            }
        }
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-521337236") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-521337236", new Object[]{this, obj}) : new AISkuAHEAEDetailFlexboxLayoutWidgetNode();
    }

    public String getDefaultValueForStringAttr(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "555322313")) {
            return (String) iSurgeon.surgeon$dispatch("555322313", new Object[]{this, Long.valueOf(j)});
        }
        if (j == 3194409445967639319L) {
            return "center";
        }
        return j == 2636217293361580369L ? "wrap" : super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.getDefaultValueForStringAttr(j);
    }

    public void onBindEvent(Context context, View view, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1713993088")) {
            iSurgeon.surgeon$dispatch("-1713993088", new Object[]{this, context, view, Long.valueOf(j)});
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onBindEvent(context, view, j);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2102468360")) {
            iSurgeon.surgeon$dispatch("-2102468360", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AISkuAHEAEDetailFlexboxLayoutWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z);
        AISkuAHEAEDetailFlexboxLayoutWidgetNode aISkuAHEAEDetailFlexboxLayoutWidgetNode = (AISkuAHEAEDetailFlexboxLayoutWidgetNode) aHEWidgetNode;
        this.alignItems = aISkuAHEAEDetailFlexboxLayoutWidgetNode.alignItems;
        this.flexWrap = aISkuAHEAEDetailFlexboxLayoutWidgetNode.flexWrap;
        this.horizontalSpacing = aISkuAHEAEDetailFlexboxLayoutWidgetNode.horizontalSpacing;
        this.maxLines = aISkuAHEAEDetailFlexboxLayoutWidgetNode.maxLines;
        this.verticalSpacing = aISkuAHEAEDetailFlexboxLayoutWidgetNode.verticalSpacing;
    }

    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-886971848") ? (View) iSurgeon.surgeon$dispatch("-886971848", new Object[]{this, context}) : super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onCreateView(context);
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1766745515")) {
            iSurgeon.surgeon$dispatch("1766745515", new Object[]{this, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            return;
        }
        int width = getWidth();
        this.mLineNodes.clear();
        int i5 = 0;
        int marginRight = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < getChildrenCount(); i6++) {
            AHEWidgetNode childAt = getChildAt(i6);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            if (childAt.getMarginRight() + childAt.getMarginLeft() + measuredWidth + marginRight > width) {
                layoutLineViews(i5);
                i5 += iMax;
                this.mLineNodes.clear();
                marginRight = 0;
                iMax = 0;
            }
            marginRight += childAt.getMarginRight() + childAt.getMarginLeft() + measuredWidth;
            iMax = Math.max(iMax, childAt.getMarginBottom() + childAt.getMarginTop() + measuredHeight);
            this.mLineNodes.add(childAt);
        }
        layoutLineViews(i5);
    }

    public void onMeasure(int i, int i2) {
        int marginBottom = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-259719751")) {
            iSurgeon.surgeon$dispatch("-259719751", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int childrenCount = getChildrenCount();
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i4 < childrenCount) {
            int i8 = marginBottom;
            AHEWidgetNode childAt = getChildAt(i4);
            int i9 = i3;
            int i11 = size2;
            measureChildWithMargins(childAt, i, 0, i2, 0);
            int marginRight = childAt.getMarginRight() + childAt.getMarginLeft() + childAt.getMeasuredWidth();
            marginBottom = childAt.getMarginBottom() + childAt.getMarginTop() + childAt.getMeasuredHeight();
            int i12 = i6 + marginRight;
            if (i12 > size) {
                int iMax = Math.max(i6, marginRight);
                i7 += i8;
                i6 = marginRight;
                i5 = iMax;
                i3 = i9 + 1;
            } else {
                marginBottom = Math.max(i8, marginBottom);
                i6 = i12;
                i3 = i9;
            }
            i4++;
            size2 = i11;
        }
        int i13 = i3;
        int i14 = size2;
        int i15 = marginBottom;
        int iMax2 = Math.max(i5, i6);
        int i16 = i7 + i15;
        if (mode != 1073741824) {
            size = iMax2;
        }
        setMeasuredDimension(size, mode2 == 1073741824 ? i14 : i16);
        this.lines = i13;
    }

    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "256371394")) {
            iSurgeon.surgeon$dispatch("256371394", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
        }
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1697576153")) {
            iSurgeon.surgeon$dispatch("-1697576153", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == -6251594311741365728L) {
            this.horizontalSpacing = i;
            return;
        }
        if (j == 4685059187929305417L) {
            this.maxLines = i;
        } else if (j == -5056928570775932882L) {
            this.verticalSpacing = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1399443652")) {
            iSurgeon.surgeon$dispatch("1399443652", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == 3194409445967639319L) {
            this.alignItems = str;
        } else if (j == 2636217293361580369L) {
            this.flexWrap = str;
        } else {
            super/*com.ahe.android.hybridengine.widget.AHEWidgetNode*/.onSetStringAttribute(j, str);
        }
    }
}
