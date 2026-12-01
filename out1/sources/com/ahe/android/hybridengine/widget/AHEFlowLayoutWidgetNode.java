package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActivityChooserView;
import com.ahe.android.annotation.WidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEFlowLayoutWidgetNode extends AHELayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_FLOW_LAYOUT = 6736851137374474016L;
    public static final long AHE_FLOW_LAYOUT_HORIZONTALSPACING = -6251594311741365728L;
    public static final long AHE_FLOW_LAYOUT_MAXLINES = 4685059187929305417L;
    public static final long AHE_FLOW_LAYOUT_VERTICALSPACING = -5056928570775932882L;
    int horizontalSpacing;
    int verticalSpacing;
    int maxLine = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
    int mLines = 1;
    private final Map<Integer, a> lineEntityMap = new HashMap(8);
    private final List<AHEWidgetNode> lineWidgets = new LinkedList();
    public LinkedList<a> cachePool = new LinkedList<>();

    @WidgetNode(id = AHEFlowLayoutWidgetNode.AHE_FLOW_LAYOUT)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "435996183") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("435996183", new Object[]{this, obj}) : new AHEFlowLayoutWidgetNode();
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public LinkedList f5531c;

        public a() {
            throw null;
        }
    }

    private void setChildFrame(AHEWidgetNode aHEWidgetNode, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "169759613")) {
            iSurgeon.surgeon$dispatch("169759613", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            aHEWidgetNode.layout(i10, i11, i12 + i10, i13 + i11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1242058368") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1242058368", new Object[]{this, obj}) : new AHEFlowLayoutWidgetNode();
    }

    public void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1280394143")) {
            iSurgeon.surgeon$dispatch("1280394143", new Object[]{this});
            return;
        }
        this.mLines = 1;
        this.lineWidgets.clear();
        Iterator<a> it = this.lineEntityMap.values().iterator();
        while (it.hasNext()) {
            releaseEntity(it.next());
        }
    }

    public int getLocationOffset(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1612917851")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1612917851", new Object[]{this, aHEWidgetNode})).intValue();
        }
        return 0;
    }

    public void layoutHorizontal(int i10, int i11, int i12) {
        a aVar;
        int paddingRightWithDirection;
        int i13;
        int i14;
        int marginTop;
        int marginTop2;
        int i15 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-994481965")) {
            iSurgeon.surgeon$dispatch("-994481965", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            return;
        }
        boolean zIsLayoutRtl = isLayoutRtl();
        int paddingTop = getPaddingTop();
        int direction = getDirection();
        int i16 = i12 - i10;
        int i17 = paddingTop;
        int i18 = 1;
        while (i18 <= this.mLines && (aVar = this.lineEntityMap.get(Integer.valueOf(i18))) != null) {
            int i19 = aVar.f5530b;
            int i20 = aVar.f5529a;
            LinkedList linkedList = aVar.f5531c;
            switch (AHEWidgetNode.getAbsoluteGravity(this.childGravity, direction)) {
                case 3:
                case 4:
                case 5:
                    paddingRightWithDirection = (((i16 - i19) - getPaddingRightWithDirection()) / i15) + (getPaddingLeftWithDirection() / i15);
                    break;
                case 6:
                case 7:
                case 8:
                    paddingRightWithDirection = (i16 - getPaddingRightWithDirection()) - i19;
                    break;
                default:
                    paddingRightWithDirection = getPaddingLeftWithDirection();
                    break;
            }
            int size = linkedList.size();
            if (zIsLayoutRtl) {
                i13 = size - 1;
                i14 = -1;
            } else {
                i13 = 0;
                i14 = 1;
            }
            int i21 = 0;
            while (i21 < size) {
                AHEWidgetNode aHEWidgetNode = (AHEWidgetNode) linkedList.get((i14 * i21) + i13);
                if (aHEWidgetNode.getVisibility() != i15) {
                    int measuredWidth = aHEWidgetNode.getMeasuredWidth();
                    int measuredHeight = aHEWidgetNode.getMeasuredHeight();
                    int i22 = aHEWidgetNode.layoutGravity;
                    if ((aHEWidgetNode.propertyInitFlag & 1) == 0 && i22 == 0) {
                        i22 = this.childGravity;
                    }
                    switch (i22) {
                        case 0:
                        case 3:
                        case 6:
                            marginTop = aHEWidgetNode.getMarginTop();
                            marginTop2 = marginTop + i17;
                            break;
                        case 1:
                        case 4:
                        case 7:
                            marginTop2 = ((aHEWidgetNode.getMarginTop() + ((i20 - measuredHeight) / 2)) - aHEWidgetNode.getMarginBottom()) + i17;
                            break;
                        case 2:
                        case 5:
                        case 8:
                            marginTop = (i20 - measuredHeight) - aHEWidgetNode.getMarginBottom();
                            marginTop2 = marginTop + i17;
                            break;
                        default:
                            marginTop2 = i17 + paddingTop;
                            break;
                    }
                    if (i21 >= 1) {
                        paddingRightWithDirection += this.horizontalSpacing;
                    }
                    int leftMarginWithDirection = aHEWidgetNode.getLeftMarginWithDirection() + paddingRightWithDirection;
                    if (this.isEnableOptimize && this.isLayoutFlat) {
                        leftMarginWithDirection += i10;
                        marginTop2 += i11;
                    }
                    setChildFrame(aHEWidgetNode, getLocationOffset(aHEWidgetNode) + leftMarginWithDirection, marginTop2, measuredWidth, measuredHeight);
                    paddingRightWithDirection = getNextLocationOffset(aHEWidgetNode) + aHEWidgetNode.getRightMarginWithDirection() + measuredWidth + leftMarginWithDirection;
                }
                i21++;
                linkedList = linkedList;
                size = size;
                i15 = 2;
            }
            i17 += i20 + this.verticalSpacing;
            i18++;
            i15 = 2;
        }
    }

    public a obtainEntity(int i10, int i11, List<AHEWidgetNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227638246")) {
            return (a) iSurgeon.surgeon$dispatch("-1227638246", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), list});
        }
        if (this.cachePool.isEmpty()) {
            a aVar = new a();
            aVar.f5530b = i10;
            aVar.f5529a = i11;
            aVar.f5531c = new LinkedList(list);
            return aVar;
        }
        int size = this.cachePool.size() - 1;
        a aVar2 = this.cachePool.get(size);
        aVar2.f5530b = i10;
        aVar2.f5529a = i11;
        aVar2.f5531c.addAll(list);
        this.cachePool.remove(size);
        return aVar2;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1743896332")) {
            iSurgeon.surgeon$dispatch("1743896332", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEFlowLayoutWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        AHEFlowLayoutWidgetNode aHEFlowLayoutWidgetNode = (AHEFlowLayoutWidgetNode) aHEWidgetNode;
        this.maxLine = aHEFlowLayoutWidgetNode.maxLine;
        this.mLines = aHEFlowLayoutWidgetNode.mLines;
        this.horizontalSpacing = aHEFlowLayoutWidgetNode.horizontalSpacing;
        this.verticalSpacing = aHEFlowLayoutWidgetNode.verticalSpacing;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-49354164") ? (View) iSurgeon.surgeon$dispatch("-49354164", new Object[]{this, context}) : new AHEFlowLayoutView(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1589118655")) {
            iSurgeon.surgeon$dispatch("1589118655", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            layoutHorizontal(i10, i11, i12);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14 = 2;
        int i15 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1135881267")) {
            iSurgeon.surgeon$dispatch("-1135881267", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        clear();
        int size = View.MeasureSpec.getSize(i10);
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int childrenCount = getChildrenCount();
        int i16 = paddingTop + paddingBottom;
        int i17 = 1;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        while (i18 < childrenCount) {
            AHEWidgetNode virtualChildAt = getVirtualChildAt(i18);
            if (virtualChildAt == null || virtualChildAt.getVisibility() == i14) {
                i12 = i17;
                i13 = 1;
                i17 = i12;
            } else if (i17 > this.maxLine) {
                virtualChildAt.setVisibility(8);
                i12 = i17;
                i13 = 1;
                i17 = i12;
            } else {
                i12 = i17;
                measureChildWithMargins(virtualChildAt, i10, 0, i11, 0);
                int marginRight = virtualChildAt.getMarginRight() + virtualChildAt.getMarginLeft() + virtualChildAt.getMeasuredWidth();
                int measuredHeight = virtualChildAt.getMeasuredHeight() + virtualChildAt.getMarginBottom() + virtualChildAt.getMarginTop();
                int i22 = i20 + marginRight;
                int i23 = i22 + paddingRight;
                if (i21 >= i15) {
                    i23 += this.horizontalSpacing;
                }
                if (i23 > size) {
                    i16 += i19;
                    this.lineEntityMap.put(Integer.valueOf(i12), obtainEntity(i20, i19, this.lineWidgets));
                    int i24 = i12 + 1;
                    this.lineWidgets.clear();
                    if (i24 > this.maxLine) {
                        virtualChildAt.setVisibility(8);
                        i17 = i24;
                        i13 = 1;
                    } else {
                        this.lineWidgets.add(virtualChildAt);
                        i20 = marginRight;
                        i19 = measuredHeight;
                        i17 = i24;
                        i13 = 1;
                        i21 = 1;
                    }
                } else {
                    i13 = 1;
                    if (i21 >= 1) {
                        i22 += this.horizontalSpacing;
                    }
                    i21++;
                    int iMax = Math.max(measuredHeight, i19);
                    this.lineWidgets.add(virtualChildAt);
                    i19 = iMax;
                    i20 = i22;
                    i17 = i12;
                }
            }
            i18 += i13;
            i14 = 2;
            i15 = 1;
        }
        int i25 = i17;
        if (!this.lineWidgets.isEmpty()) {
            i16 += i19;
            this.lineEntityMap.put(Integer.valueOf(i25), obtainEntity(i20, i19, this.lineWidgets));
            this.lineWidgets.clear();
        }
        int iMin = Math.min(i25, this.maxLine);
        this.mLines = iMin;
        if (iMin > 1) {
            i16 += (iMin - 1) * this.verticalSpacing;
        }
        setMeasuredDimension(AHEWidgetNode.resolveSize(size, i10), AHEWidgetNode.resolveSize(i16, i11));
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "179998011")) {
            iSurgeon.surgeon$dispatch("179998011", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == AHE_FLOW_LAYOUT_HORIZONTALSPACING) {
            this.horizontalSpacing = i10;
            return;
        }
        if (j10 == AHE_FLOW_LAYOUT_VERTICALSPACING) {
            this.verticalSpacing = i10;
        } else if (j10 == 4685059187929305417L) {
            this.maxLine = i10;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    public void releaseEntity(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "300639501")) {
            iSurgeon.surgeon$dispatch("300639501", new Object[]{this, aVar});
            return;
        }
        aVar.f5529a = 0;
        aVar.f5530b = 0;
        aVar.f5531c.clear();
        this.cachePool.add(aVar);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void setBackground(View view) {
        View view2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1592841610")) {
            iSurgeon.surgeon$dispatch("-1592841610", new Object[]{this, view});
            return;
        }
        if (!(view instanceof AHEFlowLayoutView)) {
            view2 = view;
        } else if (hasCornerRadius()) {
            AHEFlowLayoutView aHEFlowLayoutView = (AHEFlowLayoutView) view;
            com.ahe.android.hybridengine.view.i iVar = new com.ahe.android.hybridengine.view.i();
            int cornerRadius = getCornerRadius();
            if (cornerRadius > 0) {
                iVar.e(view, cornerRadius);
                view2 = view;
            } else {
                view2 = view;
                iVar.f(view2, getCornerRadiusLeftTop(), getCornerRadiusRightTop(), getCornerRadiusLeftBottom(), getCornerRadiusRightBottom());
            }
            aHEFlowLayoutView.setClipRadiusHandler(iVar);
        } else {
            view2 = view;
            com.ahe.android.hybridengine.view.i cLipRadiusHandler = ((AHEFlowLayoutView) view2).getCLipRadiusHandler();
            if (cLipRadiusHandler != null) {
                cLipRadiusHandler.e(view2, 0.0f);
            }
        }
        super.setBackground(view2);
    }
}
