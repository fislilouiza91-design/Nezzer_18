package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.view.View;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.view.AHENativeGridLayout;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEGridLayoutWidgetNode extends AHEFrameLayoutWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEGRIDLAYOUT_MAXCOLCOUNT = -7092152831124183944L;
    public static final long AHEGRIDLAYOUT_MAXROWCOUNT = -8743048525866445678L;
    public static final long AHEGRIDLAYOUT_MINCOLCOUNT = -787266499800216458L;
    public static final long AHEGRIDLAYOUT_MINROWCOUNT = -2438162194542478192L;
    public static final long AHEGRIDLAYOUT_ORIENTATION = -7199229155167727177L;
    public static final int AHEGRIDLAYOUT_ORIENTATION_HORIZONTAL = 0;
    public static final int AHEGRIDLAYOUT_ORIENTATION_VERTICAL = 1;
    public static final long AHE_GRID_LAYOUT = 7789579202915247118L;
    public static final long AHE_GRID_LAYOUT_COLUMN_COUNT = 4480460401770252962L;
    public static final long AHE_GRID_LAYOUT_COLUMN_SPACING = -7076735627431451296L;
    public static final long AHE_GRID_LAYOUT_ITEM_HEIGHT = -889779179579457774L;
    public static final long AHE_GRID_LAYOUT_ITEM_WIDTH = -5480582194049152328L;
    public static final long AHE_GRID_LAYOUT_LINE_COLOR = -1442755333969665872L;
    public static final long AHE_GRID_LAYOUT_LINE_WIDTH = -1442710627541559887L;
    public static final long AHE_GRID_LAYOUT_NEED_SEPARATOR = -7975214338005072550L;
    public static final long AHE_GRID_LAYOUT_ROW_COUNT = 6173497815537313897L;
    public static final long AHE_GRID_LAYOUT_ROW_SPACING = -5965488911581852121L;
    private int columnSpacing;
    private int itemHeight;
    private int itemWidth;
    private float[] linePts;
    private int rowSpacing;
    private int columnCount = 0;
    private int lineColor = -8421505;
    private int lineWidth = o6.d.i(AHEngine.p(), 0, "0.5np");
    private boolean needSeparator = false;
    private int rowCount = 0;
    private int measuredRowCount = 0;
    private int measuredColumnCount = 0;
    private int orientation = 0;
    private int maxColCount = -1;
    private int maxRowCount = -1;
    private int minColCount = -1;
    private int minRowCount = -1;

    @WidgetNode(id = AHEGridLayoutWidgetNode.AHE_GRID_LAYOUT)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1550827985") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1550827985", new Object[]{this, obj}) : new AHEGridLayoutWidgetNode();
        }
    }

    private int calculateColumnCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-280382234")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-280382234", new Object[]{this})).intValue();
        }
        int rowSpan = 0;
        for (int i10 = 0; i10 < getVirtualChildCount(); i10++) {
            rowSpan += getRowSpan(getVirtualChildAt(i10));
        }
        return rowSpan;
    }

    private int calculateRowCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1345489956")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1345489956", new Object[]{this})).intValue();
        }
        int colSpan = 0;
        for (int i10 = 0; i10 < getVirtualChildCount(); i10++) {
            colSpan += getColSpan(getVirtualChildAt(i10));
        }
        return colSpan;
    }

    private int getColSpan(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-580014268")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-580014268", new Object[]{this, Integer.valueOf(i10)})).intValue();
        }
        return i10 == 1 ? 2 : 1;
    }

    private int getRowSpan(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "52809713")) {
            return ((Integer) iSurgeon.surgeon$dispatch("52809713", new Object[]{this, aHEWidgetNode})).intValue();
        }
        if (aHEWidgetNode instanceof AHEGridItemWidgetNode) {
            return ((AHEGridItemWidgetNode) aHEWidgetNode).getRowspan();
        }
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00fe  */
    private void layoutHorizontal(boolean z10, int i10, int i11, int i12, int i13) {
        int leftMarginWithDirection;
        int rightMarginWithDirection;
        int marginTop;
        int marginBottom;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1020183588")) {
            iSurgeon.surgeon$dispatch("-1020183588", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        if (this.columnCount <= 0 || this.itemWidth <= 0 || this.itemHeight <= 0) {
            this.linePts = null;
            return;
        }
        int virtualChildCount = getVirtualChildCount();
        int colSpan = 0;
        for (int i14 = 0; i14 < virtualChildCount; i14++) {
            AHEWidgetNode virtualChildAt = getVirtualChildAt(i14);
            int i15 = this.columnCount;
            int i16 = colSpan / i15;
            int i17 = colSpan % i15;
            if (i17 > 0) {
                int colSpan2 = getColSpan(virtualChildAt) + i17;
                int i18 = this.columnCount;
                if (colSpan2 > i18) {
                    colSpan += i18 - i17;
                    i16++;
                    if (i16 > this.measuredRowCount) {
                        return;
                    } else {
                        i17 = 0;
                    }
                }
            }
            colSpan += getColSpan(virtualChildAt);
            int paddingTop = getPaddingTop() + (i16 * this.rowSpacing) + (this.itemHeight * i16);
            int paddingLeft = getPaddingLeft() + (i17 * this.columnSpacing) + (this.itemWidth * i17);
            int colSpan3 = getColSpan(virtualChildAt);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 2) {
                int measuredWidth = virtualChildAt.getMeasuredWidth();
                int measuredHeight = virtualChildAt.getMeasuredHeight();
                int i19 = virtualChildAt.layoutGravity;
                if (i19 == 0 && (virtualChildAt.propertyInitFlag & 1) == 0) {
                    i19 = this.childGravity;
                }
                int absoluteGravity = AHEWidgetNode.getAbsoluteGravity(i19, getDirection());
                switch (absoluteGravity) {
                    case 3:
                    case 4:
                    case 5:
                        leftMarginWithDirection = ((virtualChildAt.getLeftMarginWithDirection() + (((((colSpan3 - 1) * this.columnSpacing) + (this.itemWidth * colSpan3)) - measuredWidth) / 2)) - virtualChildAt.getRightMarginWithDirection()) + paddingLeft;
                        break;
                    case 6:
                    case 7:
                    case 8:
                        rightMarginWithDirection = ((((colSpan3 - 1) * this.columnSpacing) + (this.itemWidth * colSpan3)) - measuredWidth) - virtualChildAt.getRightMarginWithDirection();
                        leftMarginWithDirection = rightMarginWithDirection + paddingLeft;
                        break;
                    default:
                        rightMarginWithDirection = virtualChildAt.getLeftMarginWithDirection();
                        leftMarginWithDirection = rightMarginWithDirection + paddingLeft;
                        break;
                }
                if (absoluteGravity == 1) {
                    marginTop = ((virtualChildAt.getMarginTop() + ((this.itemHeight - measuredHeight) / 2)) - virtualChildAt.getMarginBottom()) + paddingTop;
                } else {
                    if (absoluteGravity != 2) {
                        if (absoluteGravity != 4) {
                            if (absoluteGravity != 5) {
                                if (absoluteGravity != 7) {
                                    if (absoluteGravity != 8) {
                                        marginBottom = virtualChildAt.getMarginTop();
                                    }
                                }
                            }
                            marginTop = marginBottom + paddingTop;
                        }
                        marginTop = ((virtualChildAt.getMarginTop() + ((this.itemHeight - measuredHeight) / 2)) - virtualChildAt.getMarginBottom()) + paddingTop;
                    }
                    marginBottom = (this.itemHeight - measuredHeight) - virtualChildAt.getMarginBottom();
                    marginTop = marginBottom + paddingTop;
                }
                if (this.isLayoutFlat && this.isEnableOptimize) {
                    leftMarginWithDirection += i10;
                    marginTop += i11;
                }
                virtualChildAt.layout(leftMarginWithDirection, marginTop, measuredWidth + leftMarginWithDirection, measuredHeight + marginTop);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    private void layoutVertical(boolean z10, int i10, int i11, int i12, int i13) {
        int marginTop;
        int marginBottom;
        int i14 = 5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "898592622")) {
            iSurgeon.surgeon$dispatch("898592622", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        if (this.rowCount <= 0 || this.itemWidth <= 0 || this.itemHeight <= 0) {
            this.linePts = null;
            return;
        }
        int virtualChildCount = getVirtualChildCount();
        int i15 = 0;
        int rowSpan = 0;
        while (i15 < virtualChildCount) {
            AHEWidgetNode virtualChildAt = getVirtualChildAt(i15);
            int i16 = this.rowCount;
            int i17 = rowSpan / i16;
            int i18 = rowSpan % i16;
            if (i18 > 0) {
                int rowSpan2 = getRowSpan(virtualChildAt) + i18;
                int i19 = this.rowCount;
                if (rowSpan2 > i19) {
                    rowSpan += i19 - i18;
                    i17++;
                    if (i17 > this.measuredColumnCount) {
                        return;
                    } else {
                        i18 = 0;
                    }
                }
            }
            rowSpan += getRowSpan(virtualChildAt);
            int paddingTop = getPaddingTop() + (i18 * this.rowSpacing) + (this.itemHeight * i18);
            int paddingLeft = getPaddingLeft() + (i17 * this.columnSpacing) + (this.itemWidth * i17);
            int rowSpan3 = getRowSpan(virtualChildAt);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 2) {
                int measuredWidth = virtualChildAt.getMeasuredWidth();
                int measuredHeight = virtualChildAt.getMeasuredHeight();
                int i20 = virtualChildAt.layoutGravity;
                if (i20 == 0 && (virtualChildAt.propertyInitFlag & 1) == 0) {
                    i20 = this.childGravity;
                }
                int absoluteGravity = AHEWidgetNode.getAbsoluteGravity(i20, getDirection());
                if (absoluteGravity == 1) {
                    marginTop = ((virtualChildAt.getMarginTop() + ((((rowSpan3 - 1) * this.rowSpacing) + (this.itemHeight * rowSpan3)) / 2)) - virtualChildAt.getMarginBottom()) + paddingTop;
                } else {
                    if (absoluteGravity == 2) {
                        marginBottom = (((rowSpan3 - 1) * this.rowSpacing) + (this.itemHeight * rowSpan3)) - virtualChildAt.getMarginBottom();
                    } else {
                        if (absoluteGravity != 4) {
                            if (absoluteGravity == i14) {
                                marginBottom = (((rowSpan3 - 1) * this.rowSpacing) + (this.itemHeight * rowSpan3)) - virtualChildAt.getMarginBottom();
                            } else if (absoluteGravity != 7) {
                                if (absoluteGravity != 8) {
                                    marginBottom = virtualChildAt.getMarginTop();
                                } else {
                                    marginBottom = (((rowSpan3 - 1) * this.rowSpacing) + (this.itemHeight * rowSpan3)) - virtualChildAt.getMarginBottom();
                                }
                            }
                        }
                        marginTop = ((virtualChildAt.getMarginTop() + ((((rowSpan3 - 1) * this.rowSpacing) + (this.itemHeight * rowSpan3)) / 2)) - virtualChildAt.getMarginBottom()) + paddingTop;
                    }
                    marginTop = marginBottom + paddingTop;
                }
                switch (absoluteGravity) {
                    case 3:
                    case 4:
                    case 5:
                        paddingLeft += (virtualChildAt.getMarginLeft() + ((this.itemWidth - measuredWidth) / 2)) - virtualChildAt.getMarginRight();
                        break;
                    case 6:
                    case 7:
                    case 8:
                        marginTop += (this.itemWidth - measuredWidth) - virtualChildAt.getRightMarginWithDirection();
                        break;
                    default:
                        paddingLeft += virtualChildAt.getLeftMarginWithDirection();
                        break;
                }
                if (this.isLayoutFlat && this.isEnableOptimize) {
                    paddingLeft += i10;
                    marginTop += i11;
                }
                virtualChildAt.layout(paddingLeft, marginTop, measuredWidth + paddingLeft, measuredHeight + marginTop);
            }
            i15++;
            i14 = 5;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEFrameLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1529921944") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1529921944", new Object[]{this, obj}) : new AHEGridLayoutWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout
    public boolean checkLayoutFlat() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310931357")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1310931357", new Object[]{this})).booleanValue();
        }
        return this.needSeparator || super.checkLayoutFlat();
    }

    public int getColumnCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-669416042") ? ((Integer) iSurgeon.surgeon$dispatch("-669416042", new Object[]{this})).intValue() : this.columnCount;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1182891344")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1182891344", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (j10 == 4480460401770252962L) {
            return 0;
        }
        if (j10 == AHE_GRID_LAYOUT_LINE_COLOR) {
            return -8421505;
        }
        if (j10 == AHE_GRID_LAYOUT_NEED_SEPARATOR || j10 == AHE_GRID_LAYOUT_ROW_COUNT) {
            return 0;
        }
        if (j10 == AHEGRIDLAYOUT_MAXCOLCOUNT || j10 == AHEGRIDLAYOUT_MAXROWCOUNT || j10 == AHEGRIDLAYOUT_MINCOLCOUNT || j10 == AHEGRIDLAYOUT_MINROWCOUNT) {
            return -1;
        }
        return super.getDefaultValueForIntAttr(j10);
    }

    public int getRowCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1695473964") ? ((Integer) iSurgeon.surgeon$dispatch("1695473964", new Object[]{this})).intValue() : this.rowCount;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout
    public void measureChildWithMargins(AHEWidgetNode aHEWidgetNode, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "912350611")) {
            iSurgeon.surgeon$dispatch("912350611", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            aHEWidgetNode.measure(AHELayout.getChildMeasureSpec(i10, aHEWidgetNode.getMarginRight() + aHEWidgetNode.getMarginLeft() + i11, aHEWidgetNode.layoutWidth), AHELayout.getChildMeasureSpec(i12, aHEWidgetNode.getMarginBottom() + aHEWidgetNode.getMarginTop() + i13, aHEWidgetNode.layoutHeight));
        }
    }

    public void measureHorizontal(int i10, int i11) {
        int iB;
        int paddingBottom;
        int iB2;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1143282910")) {
            iSurgeon.surgeon$dispatch("-1143282910", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int virtualChildCount = getVirtualChildCount();
        AHEWidgetNode.AHEMeasureSpec.c(this.itemWidth, 1073741824);
        int iC = AHEWidgetNode.AHEMeasureSpec.c(this.itemHeight, 1073741824);
        for (int i13 = 0; i13 < virtualChildCount; i13++) {
            AHEWidgetNode childAt = getChildAt(i13);
            int colSpan = getColSpan(childAt);
            measureChildWithMargins(childAt, AHEWidgetNode.AHEMeasureSpec.c(((colSpan - 1) * this.columnSpacing) + (this.itemWidth * colSpan), 1073741824), 0, iC, 0);
        }
        int iA = AHEWidgetNode.AHEMeasureSpec.a(i10);
        int iA2 = AHEWidgetNode.AHEMeasureSpec.a(i11);
        boolean z10 = iA != 1073741824;
        boolean z11 = iA2 != 1073741824;
        if (this.columnCount > 0 && (i12 = this.rowCount) <= 0) {
            int iCalculateRowCount = calculateRowCount();
            int i14 = this.columnCount;
            i12 = iCalculateRowCount % i14 == 0 ? iCalculateRowCount / i14 : (iCalculateRowCount / i14) + 1;
            int i15 = this.maxRowCount;
            int i16 = this.minRowCount;
            if (i16 > 0 && ((i15 < 0 || i15 > i16) && i12 < i16)) {
                i12 = i16;
            }
        }
        this.measuredRowCount = i12;
        if (z10 || z11) {
            if (z10) {
                int i17 = this.columnCount;
                iB = i17 > 0 ? (this.itemWidth * i17) + ((i17 - 1) * this.columnSpacing) + getPaddingRight() + getPaddingLeft() : getPaddingRight() + getPaddingLeft();
            } else {
                iB = AHEWidgetNode.AHEMeasureSpec.b(i10);
            }
            paddingBottom = z11 ? i12 > 0 ? (this.itemHeight * i12) + ((i12 - 1) * this.rowSpacing) + getPaddingBottom() + getPaddingTop() : getPaddingBottom() + getPaddingTop() : AHEWidgetNode.AHEMeasureSpec.b(i11);
            iB2 = iB;
        } else {
            iB2 = AHEWidgetNode.AHEMeasureSpec.b(i10);
            paddingBottom = AHEWidgetNode.AHEMeasureSpec.b(i11);
        }
        setMeasuredDimension(AHEWidgetNode.resolveSize(iB2, i10), AHEWidgetNode.resolveSize(paddingBottom, i11));
    }

    public void measureVertical(int i10, int i11) {
        int paddingRight;
        int iB;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2064637104")) {
            iSurgeon.surgeon$dispatch("-2064637104", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int virtualChildCount = getVirtualChildCount();
        int iC = AHEWidgetNode.AHEMeasureSpec.c(this.itemWidth, 1073741824);
        AHEWidgetNode.AHEMeasureSpec.c(this.itemHeight, 1073741824);
        for (int i13 = 0; i13 < virtualChildCount; i13++) {
            AHEWidgetNode childAt = getChildAt(i13);
            int rowSpan = getRowSpan(childAt);
            measureChildWithMargins(childAt, iC, 0, AHEWidgetNode.AHEMeasureSpec.c(((rowSpan - 1) * this.rowSpacing) + (this.itemHeight * rowSpan), 1073741824), 0);
        }
        int iA = AHEWidgetNode.AHEMeasureSpec.a(i10);
        int iA2 = AHEWidgetNode.AHEMeasureSpec.a(i11);
        boolean z10 = iA != 1073741824;
        boolean z11 = iA2 != 1073741824;
        if (this.rowCount > 0 && (i12 = this.columnCount) <= 0) {
            int iCalculateColumnCount = calculateColumnCount();
            int i14 = this.rowCount;
            i12 = iCalculateColumnCount % i14 == 0 ? iCalculateColumnCount / i14 : (iCalculateColumnCount / i14) + 1;
            int i15 = this.maxColCount;
            if (i15 <= 0 || i15 <= this.minColCount || i12 <= i15) {
                int i16 = this.minColCount;
                if (i16 > 0 && ((i15 < 0 || i15 > i16) && i12 < i16)) {
                    i12 = i16;
                }
            } else {
                i12 = i15;
            }
        }
        this.measuredColumnCount = i12;
        if (z10 || z11) {
            paddingRight = z10 ? i12 > 0 ? (this.itemWidth * i12) + ((i12 - 1) * this.columnSpacing) + getPaddingRight() + getPaddingLeft() : getPaddingRight() + getPaddingLeft() : AHEWidgetNode.AHEMeasureSpec.b(i10);
            if (z11) {
                int i17 = this.rowCount;
                iB = i17 > 0 ? (this.itemHeight * i17) + ((i17 - 1) * this.rowSpacing) + getPaddingBottom() + getPaddingTop() : getPaddingTop() + getPaddingBottom();
            } else {
                iB = AHEWidgetNode.AHEMeasureSpec.b(i11);
            }
        } else {
            paddingRight = AHEWidgetNode.AHEMeasureSpec.b(i10);
            iB = AHEWidgetNode.AHEMeasureSpec.b(i11);
        }
        setMeasuredDimension(AHEWidgetNode.resolveSize(paddingRight, i10), AHEWidgetNode.resolveSize(iB, i11));
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeforeBindChildData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-851894855")) {
            iSurgeon.surgeon$dispatch("-851894855", new Object[]{this});
            return;
        }
        if ((this.propertyInitFlag & 2) == 0) {
            return;
        }
        if (getChildren() != null && this.originItems == null) {
            this.originItems = new ArrayList();
            Iterator<AHEWidgetNode> it = getChildren().iterator();
            while (it.hasNext()) {
                this.originItems.add(it.next().deepClone(getAHERuntimeContext()));
            }
        }
        JSONArray listData = getListData();
        if (listData == null || listData.isEmpty() || getChildren() == null) {
            removeAllChild();
            return;
        }
        removeAllChild();
        Iterator<AHEWidgetNode> it2 = this.originItems.iterator();
        while (it2.hasNext()) {
            addChild(it2.next().deepClone(getAHERuntimeContext()));
        }
        ArrayList<AHEWidgetNode> arrayList = (ArrayList) getChildren();
        ArrayList arrayList2 = new ArrayList();
        int size = listData.size();
        int i10 = this.rowCount * this.columnCount;
        if (i10 > 0) {
            size = Math.min(i10, size);
        }
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = listData.get(i11);
            if (i11 == 0) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    bindContext((AHEWidgetNode) it3.next(), obj, i11);
                }
            } else {
                for (AHEWidgetNode aHEWidgetNode : arrayList) {
                    AHERuntimeContext aHERuntimeContextB = aHEWidgetNode.getAHERuntimeContext().b(aHEWidgetNode);
                    aHERuntimeContextB.C0(obj);
                    aHERuntimeContextB.D0(i11);
                    arrayList2.add(b.b(aHEWidgetNode, aHERuntimeContextB));
                }
            }
        }
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            addChild((AHEWidgetNode) arrayList2.get(i12), false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeforeBindChildDataWithOptimize() {
        AHEWidgetNode originNode;
        List<AHEWidgetNode> children;
        AHEWidgetNode aHEWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-611167498")) {
            iSurgeon.surgeon$dispatch("-611167498", new Object[]{this});
            return;
        }
        if (!isHandleListData() || (originNode = getOriginNode()) == null || (children = originNode.getChildren()) == null) {
            return;
        }
        if (this.recycledPool == null) {
            this.recycledPool = new b0();
            this.templateSize = originNode.getChildrenCount();
        }
        int childrenCount = getChildrenCount();
        JSONArray listData = getListData();
        if (listData == null || listData.isEmpty()) {
            for (int i10 = childrenCount - 1; i10 >= 0; i10--) {
                recycleView(i10);
            }
            return;
        }
        int size = listData.size();
        int i11 = this.rowCount * this.columnCount;
        if (i11 > 0) {
            size = Math.min(i11, size);
        }
        int i12 = this.templateSize * size;
        if (childrenCount > i12) {
            for (int i13 = childrenCount - 1; i13 >= i12; i13--) {
                recycleView(i13);
            }
        }
        for (int i14 = 0; i14 < size; i14++) {
            Object obj = listData.get(i14);
            int i15 = 0;
            while (true) {
                int i16 = this.templateSize;
                if (i15 < i16) {
                    int i17 = (i16 * i14) + i15;
                    if (i17 < getChildrenCount()) {
                        AHEWidgetNode childAt = getChildAt(i17);
                        if (childAt.getVisibility() == 2) {
                            if ((childAt instanceof v) && ((v) childAt).isLayoutFlat()) {
                                childAt.setVisibility(0);
                            } else {
                                childAt.setRealVisibility(0);
                            }
                        }
                        bindContextWithOptimize(childAt, obj, i14);
                    } else {
                        AHEWidgetNode cacheWidgetNode = getCacheWidgetNode(i15);
                        if (cacheWidgetNode == 0) {
                            AHEWidgetNode aHEWidgetNode2 = children.get(i15);
                            AHERuntimeContext aHERuntimeContextB = getAHERuntimeContext().b(aHEWidgetNode2);
                            aHERuntimeContextB.C0(obj);
                            aHERuntimeContextB.D0(i14);
                            AHEWidgetNode aHEWidgetNodeShallowOptimizeClone = aHEWidgetNode2.shallowOptimizeClone(aHERuntimeContextB);
                            aHEWidgetNodeShallowOptimizeClone.setAutoId(b.d(aHEWidgetNode2));
                            aHEWidgetNode2.setLastAutoId(aHEWidgetNode2.getAutoId() + 1);
                            aHEWidgetNode = aHEWidgetNodeShallowOptimizeClone;
                        } else {
                            if (cacheWidgetNode.getVisibility() == 2) {
                                if ((cacheWidgetNode instanceof v) && ((v) cacheWidgetNode).isLayoutFlat()) {
                                    cacheWidgetNode.setVisibility(0);
                                } else {
                                    cacheWidgetNode.setRealVisibility(0);
                                }
                            }
                            bindContextWithOptimize(cacheWidgetNode, obj, i14);
                            aHEWidgetNode = cacheWidgetNode;
                        }
                        addChild(aHEWidgetNode, false);
                    }
                    i15++;
                }
            }
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-609330908")) {
            iSurgeon.surgeon$dispatch("-609330908", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEGridLayoutWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        AHEGridLayoutWidgetNode aHEGridLayoutWidgetNode = (AHEGridLayoutWidgetNode) aHEWidgetNode;
        this.columnCount = aHEGridLayoutWidgetNode.columnCount;
        this.columnSpacing = aHEGridLayoutWidgetNode.columnSpacing;
        this.itemHeight = aHEGridLayoutWidgetNode.itemHeight;
        this.itemWidth = aHEGridLayoutWidgetNode.itemWidth;
        this.lineColor = aHEGridLayoutWidgetNode.lineColor;
        this.lineWidth = aHEGridLayoutWidgetNode.lineWidth;
        this.needSeparator = aHEGridLayoutWidgetNode.needSeparator;
        this.rowCount = aHEGridLayoutWidgetNode.rowCount;
        this.rowSpacing = aHEGridLayoutWidgetNode.rowSpacing;
        this.linePts = aHEGridLayoutWidgetNode.linePts;
        this.measuredRowCount = aHEGridLayoutWidgetNode.measuredRowCount;
        this.orientation = aHEGridLayoutWidgetNode.orientation;
        this.maxColCount = aHEGridLayoutWidgetNode.maxColCount;
        this.minColCount = aHEGridLayoutWidgetNode.minColCount;
        this.maxRowCount = aHEGridLayoutWidgetNode.maxRowCount;
        this.minRowCount = aHEGridLayoutWidgetNode.minRowCount;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEFrameLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1620856932") ? (View) iSurgeon.surgeon$dispatch("1620856932", new Object[]{this, context}) : new AHENativeGridLayout(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEFrameLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-630715689")) {
            iSurgeon.surgeon$dispatch("-630715689", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        if (this.orientation == 1) {
            layoutVertical(z10, i10, i11, i12, i13);
        } else {
            layoutHorizontal(z10, i10, i11, i12, i13);
        }
        processLine();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEFrameLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-740426267")) {
            iSurgeon.surgeon$dispatch("-740426267", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else if (this.orientation == 1) {
            measureVertical(i10, i11);
        } else {
            measureHorizontal(i10, i11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "689652246")) {
            iSurgeon.surgeon$dispatch("689652246", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
            ((AHENativeGridLayout) view).setLines(this.needSeparator, this.lineColor, this.lineWidth, this.linePts);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEFrameLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1863508141")) {
            iSurgeon.surgeon$dispatch("-1863508141", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == 4480460401770252962L) {
            this.columnCount = i10;
            return;
        }
        if (j10 == AHE_GRID_LAYOUT_COLUMN_SPACING) {
            this.columnSpacing = i10;
            return;
        }
        if (j10 == AHE_GRID_LAYOUT_ITEM_HEIGHT) {
            this.itemHeight = i10;
            return;
        }
        if (j10 == -5480582194049152328L) {
            this.itemWidth = i10;
            return;
        }
        if (j10 == AHE_GRID_LAYOUT_LINE_COLOR) {
            this.lineColor = i10;
            return;
        }
        if (j10 == AHE_GRID_LAYOUT_LINE_WIDTH) {
            this.lineWidth = i10;
            return;
        }
        if (j10 == AHE_GRID_LAYOUT_NEED_SEPARATOR) {
            this.needSeparator = i10 != 0;
            return;
        }
        if (j10 == AHE_GRID_LAYOUT_ROW_COUNT) {
            this.rowCount = i10;
            return;
        }
        if (j10 == AHE_GRID_LAYOUT_ROW_SPACING) {
            this.rowSpacing = i10;
            return;
        }
        if (j10 == -7199229155167727177L) {
            this.orientation = i10;
            return;
        }
        if (j10 == AHEGRIDLAYOUT_MAXCOLCOUNT) {
            this.maxColCount = i10;
            return;
        }
        if (j10 == AHEGRIDLAYOUT_MAXROWCOUNT) {
            this.maxRowCount = i10;
            return;
        }
        if (j10 == AHEGRIDLAYOUT_MINCOLCOUNT) {
            this.minColCount = i10;
        } else if (j10 == AHEGRIDLAYOUT_MINROWCOUNT) {
            this.minRowCount = i10;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    public void processLine() {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2106007553")) {
            iSurgeon.surgeon$dispatch("2106007553", new Object[]{this});
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        if (!this.needSeparator) {
            this.linePts = null;
            return;
        }
        int i11 = this.columnCount - 1;
        int i12 = this.measuredRowCount;
        int i13 = (i12 - 1) + i11;
        int i14 = this.orientation;
        if (i14 == 1) {
            i13 = (this.rowCount - 1) + (this.measuredColumnCount - 1);
        }
        float[] fArr = new float[i13 * 4];
        int i15 = i12 - 1;
        if (i14 == 1) {
            i15 = this.rowCount - 1;
        }
        int i16 = 0;
        int i17 = 0;
        while (i16 < i15) {
            fArr[i17] = paddingLeft;
            int i18 = i16 + 1;
            int i19 = this.itemHeight * i18;
            int i20 = this.rowSpacing;
            fArr[i17 + 1] = (i20 / 2) + (i16 * i20) + i19 + paddingTop;
            int i21 = i17 + 3;
            fArr[i17 + 2] = getMeasuredWidth() - paddingRight;
            i17 += 4;
            int i22 = this.itemHeight * i18;
            int i23 = this.rowSpacing;
            fArr[i21] = (i23 / 2) + (i16 * i23) + i22 + paddingTop;
            i16 = i18;
        }
        int i24 = this.columnCount - 1;
        if (this.orientation == 1) {
            i24 = this.measuredColumnCount - 1;
        }
        while (i10 < i24) {
            int i25 = i10 + 1;
            int i26 = this.itemWidth;
            int i27 = this.columnSpacing;
            fArr[i17] = (i27 / 2) + (i10 * i27) + (i25 * i26) + paddingLeft;
            fArr[i17 + 1] = paddingTop;
            int i28 = i17 + 3;
            fArr[i17 + 2] = (i27 / 2) + (i10 * i27) + (i26 * i25) + paddingLeft;
            i17 += 4;
            fArr[i28] = getMeasuredHeight() - paddingBottom;
            i10 = i25;
        }
        this.linePts = fArr;
        int iMin = Math.min(this.columnSpacing, this.rowSpacing);
        if (this.lineWidth > iMin) {
            this.lineWidth = iMin;
        }
        setDisableFlatten(true);
    }

    private int getColSpan(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1584503831")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1584503831", new Object[]{this, aHEWidgetNode})).intValue();
        }
        if (aHEWidgetNode instanceof AHEGridItemWidgetNode) {
            return ((AHEGridItemWidgetNode) aHEWidgetNode).getColspan();
        }
        return 1;
    }
}
