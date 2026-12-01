package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.view.AHENativeAdaptiveLinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEAdaptiveLinearLayoutWidgetNode extends AHELinearLayoutWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEADAPTIVELINEARLAYOUT_ALWAYSSHOWINDICATOR = 2031908517150824674L;
    public static final long AHEADAPTIVELINEARLAYOUT_MOREINDICATORUSERID = -205834946367932241L;
    private boolean alwaysShowIndicator = false;
    private AHEWidgetNode indicatorWidgetNode;
    private String moreIndicatorUserId;
    private AHEWidgetNode originIndicator;

    @WidgetNode(id = -7401881896881775333L)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "224447076") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("224447076", new Object[]{this, obj}) : new AHEAdaptiveLinearLayoutWidgetNode();
        }
    }

    private AHEWidgetNode findIndicatorFromOriginNode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-123692063")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-123692063", new Object[]{this, str});
        }
        List<AHEWidgetNode> children = getOriginNode().getChildren();
        if (children == null) {
            return null;
        }
        for (int i10 = 0; i10 < children.size(); i10++) {
            AHEWidgetNode aHEWidgetNode = children.get(i10);
            e5.a aVar = aHEWidgetNode.getConstAttributeMap().get(10297924263834610L);
            if (aVar != null && str.equals(aVar.f13037e)) {
                return aHEWidgetNode;
            }
        }
        return null;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1979142861") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1979142861", new Object[]{this, obj}) : new AHEAdaptiveLinearLayoutWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-493980011")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-493980011", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (!(aHEWidgetNode instanceof AHEAdaptiveLinearLayoutWidgetNode)) {
            return true;
        }
        AHEAdaptiveLinearLayoutWidgetNode aHEAdaptiveLinearLayoutWidgetNode = (AHEAdaptiveLinearLayoutWidgetNode) aHEWidgetNode;
        if (this.alwaysShowIndicator == aHEAdaptiveLinearLayoutWidgetNode.alwaysShowIndicator && isSameText(this.moreIndicatorUserId, aHEAdaptiveLinearLayoutWidgetNode.moreIndicatorUserId)) {
            return super.changed(aHEWidgetNode);
        }
        return true;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public int getDefaultValueForIntAttr(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1846299461")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1846299461", new Object[]{this, Long.valueOf(j10)})).intValue();
        }
        if (j10 == AHEADAPTIVELINEARLAYOUT_ALWAYSSHOWINDICATOR) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j10);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0123  */
    /* JADX WARN: Code duplicated, block: B:65:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x0159  */
    /* JADX WARN: Code duplicated, block: B:84:0x018a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0162 A[EDGE_INSN: B:90:0x0162->B:79:0x0162 BREAK  A[LOOP:1: B:64:0x0130->B:74:0x0157], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode
    public void measureHorizontal(int i10, int i11) {
        AHEWidgetNode aHEWidgetNodeQueryWTByUserId;
        int marginRight;
        boolean z10;
        int iMax;
        int i12;
        AHEWidgetNode virtualChildAt;
        boolean z11;
        int i13 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-867475945")) {
            iSurgeon.surgeon$dispatch("-867475945", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int size = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i11);
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int iMax2 = 0;
        int i14 = 0;
        boolean z12 = false;
        int iMax3 = 0;
        boolean z13 = true;
        while (i14 < virtualChildCount) {
            int i15 = iMax2;
            AHEWidgetNode virtualChildAt2 = getVirtualChildAt(i14);
            if (virtualChildAt2 != 0) {
                if (this.isEnableOptimize && !virtualChildAt2.hasVisibilityExprNode() && virtualChildAt2.getVisibility() == 2) {
                    if ((virtualChildAt2 instanceof v) && ((v) virtualChildAt2).isLayoutFlat()) {
                        virtualChildAt2.setVisibility(i13);
                    } else {
                        virtualChildAt2.setRealVisibility(i13);
                    }
                }
                if (virtualChildAt2.getVisibility() == 2) {
                    iMax2 = i15;
                } else {
                    measureChildWithMargins(virtualChildAt2, i10, 0, i11, 0);
                    int measuredWidth = virtualChildAt2.getMeasuredWidth();
                    int i16 = this.mTotalLength;
                    this.mTotalLength = Math.max(i16, virtualChildAt2.getMarginRight() + virtualChildAt2.getMarginLeft() + measuredWidth + i16);
                    if (mode == 1073741824 || virtualChildAt2.layoutHeight != -1) {
                        z11 = false;
                    } else {
                        z11 = true;
                        z12 = true;
                    }
                    int marginBottom = virtualChildAt2.getMarginBottom() + virtualChildAt2.getMarginTop();
                    int measuredHeight = virtualChildAt2.getMeasuredHeight() + marginBottom;
                    iMax3 = Math.max(iMax3, measuredHeight);
                    z13 = z13 && virtualChildAt2.layoutHeight == -1;
                    if (!z11) {
                        marginBottom = measuredHeight;
                    }
                    iMax2 = Math.max(i15, marginBottom);
                }
            } else {
                iMax2 = i15;
            }
            i14++;
            i13 = 0;
        }
        int i17 = iMax2;
        this.mTotalLength = getPaddingRight() + getPaddingLeft() + this.mTotalLength;
        String str = this.moreIndicatorUserId;
        if (str != null) {
            aHEWidgetNodeQueryWTByUserId = queryWTByUserId(str);
            if (aHEWidgetNodeQueryWTByUserId != null && aHEWidgetNodeQueryWTByUserId.getVisibility() != 2) {
                marginRight = aHEWidgetNodeQueryWTByUserId.getMarginRight() + aHEWidgetNodeQueryWTByUserId.getMarginLeft() + aHEWidgetNodeQueryWTByUserId.getMeasuredWidth();
                z10 = true;
            }
            if (z10 && !this.alwaysShowIndicator) {
                this.mTotalLength -= marginRight;
            }
            iMax = Math.max(this.mTotalLength, getSuggestedMinimumWidth());
            if (iMax > size) {
                if (z10 && !this.alwaysShowIndicator) {
                    iMax = this.mTotalLength + marginRight;
                    this.mTotalLength = iMax;
                }
                for (i12 = virtualChildCount - 1; i12 >= 0; i12--) {
                    virtualChildAt = getVirtualChildAt(i12);
                    if (virtualChildAt.getVisibility() != 2 && (virtualChildAt != aHEWidgetNodeQueryWTByUserId || !z10)) {
                        iMax = ((iMax - virtualChildAt.getMeasuredWidth()) - virtualChildAt.getMarginLeft()) - virtualChildAt.getMarginRight();
                        virtualChildAt.setVisibility(2);
                        if (iMax <= size) {
                            break;
                        }
                    }
                }
            } else if (z10 && !this.alwaysShowIndicator) {
                aHEWidgetNodeQueryWTByUserId.setVisibility(2);
            }
            if (!z13 && mode != 1073741824) {
                iMax3 = i17;
            }
            setMeasuredDimension(AHEWidgetNode.resolveSize(iMax, i10), AHEWidgetNode.resolveSize(Math.max(getPaddingBottom() + getPaddingTop() + iMax3, getSuggestedMinimumHeight()), i11));
            this.mTotalLength = iMax;
            if (z12) {
                forceUniformHeight(virtualChildCount, i10);
            }
        }
        aHEWidgetNodeQueryWTByUserId = null;
        marginRight = 0;
        z10 = false;
        if (z10) {
            this.mTotalLength -= marginRight;
        }
        iMax = Math.max(this.mTotalLength, getSuggestedMinimumWidth());
        if (iMax > size) {
            if (z10) {
                iMax = this.mTotalLength + marginRight;
                this.mTotalLength = iMax;
            }
            while (i12 >= 0) {
                virtualChildAt = getVirtualChildAt(i12);
                if (virtualChildAt.getVisibility() != 2) {
                    iMax = ((iMax - virtualChildAt.getMeasuredWidth()) - virtualChildAt.getMarginLeft()) - virtualChildAt.getMarginRight();
                    virtualChildAt.setVisibility(2);
                    if (iMax <= size) {
                        break;
                        break;
                    }
                }
            }
        } else if (z10) {
            aHEWidgetNodeQueryWTByUserId.setVisibility(2);
        }
        if (!z13) {
            iMax3 = i17;
        }
        setMeasuredDimension(AHEWidgetNode.resolveSize(iMax, i10), AHEWidgetNode.resolveSize(Math.max(getPaddingBottom() + getPaddingTop() + iMax3, getSuggestedMinimumHeight()), i11));
        this.mTotalLength = iMax;
        if (z12) {
            forceUniformHeight(virtualChildCount, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode
    public void measureVertical(int i10, int i11) {
        boolean z10;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1782786171")) {
            iSurgeon.surgeon$dispatch("-1782786171", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int iMax = 0;
        int i13 = 0;
        int iMax2 = 0;
        boolean z11 = true;
        boolean z12 = false;
        while (i13 < virtualChildCount) {
            int i14 = iMax;
            AHEWidgetNode virtualChildAt = getVirtualChildAt(i13);
            if (virtualChildAt == 0 || virtualChildAt.getVisibility() == 2) {
                iMax = i14;
            } else {
                if (this.isEnableOptimize && !virtualChildAt.hasVisibilityExprNode() && virtualChildAt.getVisibility() == 2) {
                    if ((virtualChildAt instanceof v) && ((v) virtualChildAt).isLayoutFlat()) {
                        virtualChildAt.setVisibility(i12);
                    } else {
                        virtualChildAt.setRealVisibility(i12);
                    }
                }
                measureChildWithMargins(virtualChildAt, i10, 0, i11, 0);
                int measuredHeight = virtualChildAt.getMeasuredHeight();
                int i15 = this.mTotalLength;
                this.mTotalLength = Math.max(i15, virtualChildAt.getMarginBottom() + virtualChildAt.getMarginTop() + i15 + measuredHeight);
                if (mode == 1073741824 || virtualChildAt.layoutWidth != -1) {
                    z10 = false;
                } else {
                    z10 = true;
                    z12 = true;
                }
                int marginRight = virtualChildAt.getMarginRight() + virtualChildAt.getMarginLeft();
                iMax2 = Math.max(iMax2, virtualChildAt.getMeasuredWidth() + marginRight);
                z11 = z11 && virtualChildAt.layoutHeight == -1;
                if (z10) {
                    measuredHeight = marginRight;
                }
                iMax = Math.max(i14, measuredHeight);
            }
            i13++;
            i12 = 0;
        }
        int i16 = iMax;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + this.mTotalLength;
        this.mTotalLength = paddingBottom;
        int iMax3 = Math.max(paddingBottom, getSuggestedMinimumHeight());
        if (iMax3 > size) {
            for (int i17 = virtualChildCount - 1; i17 >= 0; i17--) {
                AHEWidgetNode virtualChildAt2 = getVirtualChildAt(i17);
                iMax3 = ((iMax3 - virtualChildAt2.getMeasuredHeight()) - virtualChildAt2.getMarginTop()) - virtualChildAt2.getMarginBottom();
                virtualChildAt2.setVisibility(2);
                if (iMax3 <= size) {
                    break;
                }
            }
        }
        if (!z11 && mode2 != 1073741824) {
            iMax2 = i16;
        }
        setMeasuredDimension(AHEWidgetNode.resolveSize(Math.max(getPaddingRight() + getPaddingLeft() + iMax2, getSuggestedMinimumWidth()), i10), AHEWidgetNode.resolveSize(iMax3, i11));
        this.mTotalLength = iMax3;
        if (z12) {
            forceUniformWidth(virtualChildCount, i11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0075 A[LOOP:1: B:29:0x006f->B:31:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0089 A[LOOP:2: B:33:0x0083->B:35:0x0089, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3 A[LOOP:3: B:40:0x00ad->B:42:0x00b3, LOOP_END] */
    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeforeBindChildData() {
        AHEWidgetNode aHEWidgetNodeQueryWTByUserId;
        boolean z10;
        ArrayList<AHEWidgetNode> arrayList;
        ArrayList arrayList2;
        int i10;
        int i11;
        Object obj;
        Iterator it;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2089373842")) {
            iSurgeon.surgeon$dispatch("-2089373842", new Object[]{this});
            return;
        }
        if ((this.propertyInitFlag & 2) == 0) {
            return;
        }
        if (getListData() == null || getListData().isEmpty() || getChildren() == null) {
            removeAllChild();
            return;
        }
        String str = this.moreIndicatorUserId;
        if (str != null) {
            aHEWidgetNodeQueryWTByUserId = queryWTByUserId(str);
            if (aHEWidgetNodeQueryWTByUserId != null) {
                removeChildWithAutoId(aHEWidgetNodeQueryWTByUserId.getAutoId());
                z10 = true;
            }
            arrayList = (ArrayList) getChildren();
            arrayList2 = new ArrayList();
            for (i10 = 0; i10 < getListData().size(); i10++) {
                obj = getListData().get(i10);
                if (i10 == 0) {
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        bindContext((AHEWidgetNode) it.next(), obj, i10);
                    }
                } else {
                    for (AHEWidgetNode aHEWidgetNode : arrayList) {
                        AHERuntimeContext aHERuntimeContextB = aHEWidgetNode.getAHERuntimeContext().b(aHEWidgetNode);
                        aHERuntimeContextB.C0(obj);
                        aHERuntimeContextB.D0(i10);
                        arrayList2.add(b.b(aHEWidgetNode, aHERuntimeContextB));
                    }
                }
            }
            if (z10) {
                arrayList2.add(aHEWidgetNodeQueryWTByUserId);
            }
            for (i11 = 0; i11 < arrayList2.size(); i11++) {
                addChild((AHEWidgetNode) arrayList2.get(i11), false);
            }
        }
        aHEWidgetNodeQueryWTByUserId = null;
        z10 = false;
        arrayList = (ArrayList) getChildren();
        arrayList2 = new ArrayList();
        while (i10 < getListData().size()) {
            obj = getListData().get(i10);
            if (i10 == 0) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    bindContext((AHEWidgetNode) it.next(), obj, i10);
                }
            } else {
                while (r8.hasNext()) {
                    AHERuntimeContext aHERuntimeContextB2 = aHEWidgetNode.getAHERuntimeContext().b(aHEWidgetNode);
                    aHERuntimeContextB2.C0(obj);
                    aHERuntimeContextB2.D0(i10);
                    arrayList2.add(b.b(aHEWidgetNode, aHERuntimeContextB2));
                }
            }
        }
        if (z10) {
            arrayList2.add(aHEWidgetNodeQueryWTByUserId);
        }
        while (i11 < arrayList2.size()) {
            addChild((AHEWidgetNode) arrayList2.get(i11), false);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onBeforeBindChildDataWithOptimize() {
        AHEWidgetNode aHEWidgetNodeFindIndicatorFromOriginNode;
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-140378837")) {
            iSurgeon.surgeon$dispatch("-140378837", new Object[]{this});
            return;
        }
        if ((this.propertyInitFlag & 2) == 0) {
            return;
        }
        if (this.moreIndicatorUserId != null) {
            AHEAdaptiveLinearLayoutWidgetNode aHEAdaptiveLinearLayoutWidgetNode = (AHEAdaptiveLinearLayoutWidgetNode) getOriginNode();
            aHEWidgetNodeFindIndicatorFromOriginNode = aHEAdaptiveLinearLayoutWidgetNode.originIndicator;
            if (aHEWidgetNodeFindIndicatorFromOriginNode == null) {
                aHEWidgetNodeFindIndicatorFromOriginNode = aHEAdaptiveLinearLayoutWidgetNode.findIndicatorFromOriginNode(this.moreIndicatorUserId);
                if (aHEWidgetNodeFindIndicatorFromOriginNode != null) {
                    aHEAdaptiveLinearLayoutWidgetNode.originIndicator = aHEWidgetNodeFindIndicatorFromOriginNode;
                    aHEAdaptiveLinearLayoutWidgetNode.removeChildWithAutoId(aHEWidgetNodeFindIndicatorFromOriginNode.getAutoId());
                } else {
                    z10 = false;
                }
            }
            int iIndexOf = indexOf(queryWTByUserId(this.moreIndicatorUserId));
            if (iIndexOf > 0) {
                saveIndicator(iIndexOf);
            }
        } else {
            aHEWidgetNodeFindIndicatorFromOriginNode = null;
            z10 = false;
        }
        super.onBeforeBindChildDataWithOptimize();
        if (z10) {
            AHEWidgetNode aHEWidgetNodeShallowOptimizeClone = this.indicatorWidgetNode;
            if (aHEWidgetNodeShallowOptimizeClone == null) {
                aHEWidgetNodeShallowOptimizeClone = aHEWidgetNodeFindIndicatorFromOriginNode.shallowOptimizeClone(getAHERuntimeContext());
            }
            aHEWidgetNodeShallowOptimizeClone.setVisibility(0);
            addChild(aHEWidgetNodeShallowOptimizeClone, false);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1511654631")) {
            iSurgeon.surgeon$dispatch("-1511654631", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEAdaptiveLinearLayoutWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        AHEAdaptiveLinearLayoutWidgetNode aHEAdaptiveLinearLayoutWidgetNode = (AHEAdaptiveLinearLayoutWidgetNode) aHEWidgetNode;
        this.alwaysShowIndicator = aHEAdaptiveLinearLayoutWidgetNode.alwaysShowIndicator;
        this.moreIndicatorUserId = aHEAdaptiveLinearLayoutWidgetNode.moreIndicatorUserId;
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1015728935") ? (View) iSurgeon.surgeon$dispatch("-1015728935", new Object[]{this, context}) : new AHENativeAdaptiveLinearLayout(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHELinearLayoutWidgetNode, com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1587701176")) {
            iSurgeon.surgeon$dispatch("-1587701176", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
        } else if (j10 == AHEADAPTIVELINEARLAYOUT_ALWAYSSHOWINDICATOR) {
            this.alwaysShowIndicator = i10 != 0;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1395620507")) {
            iSurgeon.surgeon$dispatch("-1395620507", new Object[]{this, Long.valueOf(j10), str});
        } else if (j10 == AHEADAPTIVELINEARLAYOUT_MOREINDICATORUSERID) {
            this.moreIndicatorUserId = str;
        } else {
            super.onSetStringAttribute(j10, str);
        }
    }

    public void saveIndicator(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-718577316")) {
            iSurgeon.surgeon$dispatch("-718577316", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        AHEWidgetNode childAt = getChildAt(i10);
        removeChildAt(i10);
        ViewGroup viewContainer = childAt.getViewContainer();
        View nativeView = childAt.getNativeView();
        if (viewContainer != null && nativeView != null) {
            viewContainer.removeView(nativeView);
        }
        this.indicatorWidgetNode = childAt;
    }
}
