package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.model.AHELayoutParamAttribute;
import com.ahe.android.hybridengine.view.AHENativeFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEFrameLayoutWidgetNode extends AHELayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static final int DEFAULT_CHILD_GRAVITY = 0;
    private final ArrayList<AHEWidgetNode> matchParentChildren = new ArrayList<>(1);
    boolean measureAllChildren = false;

    @WidgetNode(id = 8095935013984139892L)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1948247110") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1948247110", new Object[]{this, obj}) : new AHEFrameLayoutWidgetNode();
        }
    }

    private int getPaddingBottomForMeasure() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "115793959")) {
            return ((Integer) iSurgeon.surgeon$dispatch("115793959", new Object[]{this})).intValue();
        }
        if (getPaddingBottom() > 0) {
            return getPaddingBottom();
        }
        return 0;
    }

    private int getPaddingLeftForMeasure() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-796714101")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-796714101", new Object[]{this})).intValue();
        }
        int paddingLeftWithDirection = getPaddingLeftWithDirection();
        if (paddingLeftWithDirection > 0) {
            return paddingLeftWithDirection;
        }
        return 0;
    }

    private int getPaddingRightForMeasure() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1385301176")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1385301176", new Object[]{this})).intValue();
        }
        int paddingRightWithDirection = getPaddingRightWithDirection();
        if (paddingRightWithDirection > 0) {
            return paddingRightWithDirection;
        }
        return 0;
    }

    private int getPaddingTopForMeasure() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "16643679")) {
            return ((Integer) iSurgeon.surgeon$dispatch("16643679", new Object[]{this})).intValue();
        }
        if (getPaddingTop() > 0) {
            return getPaddingTop();
        }
        return 0;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1620537007") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1620537007", new Object[]{this, obj}) : new AHEFrameLayoutWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2000006413")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2000006413", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (aHEWidgetNode instanceof AHEFrameLayoutWidgetNode) {
            return basePropertyChanged(aHEWidgetNode);
        }
        return true;
    }

    public Object clone() throws CloneNotSupportedException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "950735796") ? iSurgeon.surgeon$dispatch("950735796", new Object[]{this}) : super.clone();
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout
    public ViewGroup.LayoutParams generateLayoutParams(AHELayoutParamAttribute aHELayoutParamAttribute) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634494279")) {
            return (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("1634494279", new Object[]{this, aHELayoutParamAttribute});
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(aHELayoutParamAttribute.widthAttr, aHELayoutParamAttribute.heightAttr);
        layoutParams.gravity = aHELayoutParamAttribute.layoutGravityAttr;
        return layoutParams;
    }

    public void layoutChildren(int i10, int i11, int i12, int i13, boolean z10) {
        int leftMarginWithDirection;
        int marginTop;
        int marginTop2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1753862606")) {
            iSurgeon.surgeon$dispatch("1753862606", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Boolean.valueOf(z10)});
            return;
        }
        int virtualChildCount = getVirtualChildCount();
        int direction = getDirection();
        boolean z11 = this.isEnableOptimize && this.isLayoutFlat;
        int paddingLeftForMeasure = getPaddingLeftForMeasure();
        if (z11) {
            paddingLeftForMeasure = i10 + paddingLeftForMeasure;
        }
        int paddingRightForMeasure = z11 ? i12 - getPaddingRightForMeasure() : (i12 - i10) - getPaddingRightForMeasure();
        int paddingTopForMeasure = getPaddingTopForMeasure();
        if (z11) {
            paddingTopForMeasure = i11 + paddingTopForMeasure;
        }
        int paddingBottomForMeasure = z11 ? i13 - getPaddingBottomForMeasure() : (i13 - i11) - getPaddingBottomForMeasure();
        for (int i14 = 0; i14 < virtualChildCount; i14++) {
            AHEWidgetNode childAt = getChildAt(i14);
            if (childAt.getVisibility() != 2) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = childAt.layoutGravity;
                if (i15 == 0 && (childAt.propertyInitFlag & 1) == 0) {
                    i15 = 0;
                }
                int absoluteGravity = AHEWidgetNode.getAbsoluteGravity(i15, direction);
                switch (absoluteGravity) {
                    case 3:
                    case 4:
                    case 5:
                        leftMarginWithDirection = (childAt.getLeftMarginWithDirection() + ((((paddingRightForMeasure - paddingLeftForMeasure) - measuredWidth) / 2) + paddingLeftForMeasure)) - childAt.getRightMarginWithDirection();
                        break;
                    case 6:
                    case 7:
                    case 8:
                        if (!z10) {
                            leftMarginWithDirection = (paddingRightForMeasure - measuredWidth) - childAt.getRightMarginWithDirection();
                            break;
                        }
                    default:
                        leftMarginWithDirection = childAt.getLeftMarginWithDirection() + paddingLeftForMeasure;
                        break;
                }
                switch (absoluteGravity) {
                    case 0:
                    case 3:
                    case 6:
                        marginTop = childAt.getMarginTop();
                        marginTop2 = marginTop + paddingTopForMeasure;
                        break;
                    case 1:
                    case 4:
                    case 7:
                        marginTop2 = (childAt.getMarginTop() + ((((paddingBottomForMeasure - paddingTopForMeasure) - measuredHeight) / 2) + paddingTopForMeasure)) - childAt.getMarginBottom();
                        break;
                    case 2:
                    case 5:
                    case 8:
                        marginTop2 = (paddingBottomForMeasure - measuredHeight) - childAt.getMarginBottom();
                        break;
                    default:
                        marginTop = childAt.getMarginTop();
                        marginTop2 = marginTop + paddingTopForMeasure;
                        break;
                }
                childAt.layout(leftMarginWithDirection, marginTop2, measuredWidth + leftMarginWithDirection, measuredHeight + marginTop2);
            }
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-668474053") ? (View) iSurgeon.surgeon$dispatch("-668474053", new Object[]{this, context}) : new AHENativeFrameLayout(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "210537582")) {
            iSurgeon.surgeon$dispatch("210537582", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            layoutChildren(i10, i11, i12, i13, false);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        int i12 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "462682428")) {
            iSurgeon.surgeon$dispatch("462682428", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int virtualChildCount = getVirtualChildCount();
        boolean z10 = (AHEWidgetNode.AHEMeasureSpec.a(i10) == 1073741824 && AHEWidgetNode.AHEMeasureSpec.a(i11) == 1073741824) ? false : true;
        this.matchParentChildren.clear();
        int i13 = 0;
        int iMax = 0;
        int iMax2 = 0;
        int iCombineMeasuredStates = 0;
        while (i13 < virtualChildCount) {
            AHEWidgetNode childAt = getChildAt(i13);
            if (this.measureAllChildren || childAt.getVisibility() != i12) {
                if (this.isEnableOptimize && z10 && (childAt.layoutWidth == -1 || childAt.layoutHeight == -1)) {
                    this.matchParentChildren.add(childAt);
                    if (childAt.getNativeView() != null) {
                        childAt.getNativeView().forceLayout();
                    }
                }
                measureChildWithMargins(childAt, i10, 0, i11, 0);
                iMax = Math.max(iMax, childAt.getMarginRight() + childAt.getMarginLeft() + childAt.getMeasuredWidth());
                iMax2 = Math.max(iMax2, childAt.getMarginBottom() + childAt.getMarginTop() + childAt.getMeasuredHeight());
                iCombineMeasuredStates = AHEWidgetNode.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                if (!this.isEnableOptimize && z10 && (childAt.layoutWidth == -1 || childAt.layoutHeight == -1)) {
                    this.matchParentChildren.add(childAt);
                }
            }
            i13++;
            i12 = 2;
        }
        int i14 = -1;
        setMeasuredDimension(AHEWidgetNode.resolveSizeAndState(Math.max(getPaddingLeftForMeasure() + getPaddingRightForMeasure() + iMax, getSuggestedMinimumWidth()), i10, iCombineMeasuredStates), AHEWidgetNode.resolveSizeAndState(Math.max(getPaddingTopForMeasure() + getPaddingBottomForMeasure() + iMax2, getSuggestedMinimumHeight()), i11, iCombineMeasuredStates << 16));
        int size = this.matchParentChildren.size();
        if (size > 1) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            int i15 = 0;
            while (i15 < size) {
                AHEWidgetNode aHEWidgetNode = this.matchParentChildren.get(i15);
                aHEWidgetNode.measure(aHEWidgetNode.layoutWidth == i14 ? AHEWidgetNode.AHEMeasureSpec.c(Math.max(0, (((getMeasuredWidth() - paddingLeft) - paddingRight) - aHEWidgetNode.getMarginLeft()) - aHEWidgetNode.getMarginRight()), 1073741824) : AHELayout.getChildMeasureSpec(i10, aHEWidgetNode.getMarginRight() + aHEWidgetNode.getMarginLeft() + paddingLeft + paddingRight, aHEWidgetNode.layoutWidth), aHEWidgetNode.layoutHeight == i14 ? AHEWidgetNode.AHEMeasureSpec.c(Math.max(0, (((getMeasuredHeight() - paddingTop) - paddingBottom) - aHEWidgetNode.getMarginTop()) - aHEWidgetNode.getMarginBottom()), 1073741824) : AHELayout.getChildMeasureSpec(i11, aHEWidgetNode.getMarginBottom() + aHEWidgetNode.getMarginTop() + paddingTop + paddingBottom, aHEWidgetNode.layoutHeight));
                i15++;
                i14 = -1;
            }
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-809905238")) {
            iSurgeon.surgeon$dispatch("-809905238", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
        } else if (9346582897824575L == j10) {
            this.layoutHeight = i10;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void setBackground(View view) {
        View view2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-960753561")) {
            iSurgeon.surgeon$dispatch("-960753561", new Object[]{this, view});
            return;
        }
        if (hasCornerRadius()) {
            AHENativeFrameLayout aHENativeFrameLayout = (AHENativeFrameLayout) view;
            com.ahe.android.hybridengine.view.i iVar = new com.ahe.android.hybridengine.view.i();
            if (getCornerRadius() > 0) {
                iVar.e(view, getCornerRadius());
                view2 = view;
            } else {
                view2 = view;
                iVar.f(view2, getCornerRadiusLeftTop(), getCornerRadiusRightTop(), getCornerRadiusLeftBottom(), getCornerRadiusRightBottom());
            }
            aHENativeFrameLayout.setClipRadiusHandler(iVar);
        } else {
            view2 = view;
            com.ahe.android.hybridengine.view.i cLipRadiusHandler = ((AHENativeFrameLayout) view2).getCLipRadiusHandler();
            if (cLipRadiusHandler != null) {
                cLipRadiusHandler.e(view2, 0.0f);
            }
        }
        super.setBackground(view2);
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout
    public ViewGroup.LayoutParams generateLayoutParams(@NonNull AHELayoutParamAttribute aHELayoutParamAttribute, @NonNull ViewGroup.LayoutParams layoutParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2053381072")) {
            return (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("-2053381072", new Object[]{this, aHELayoutParamAttribute, layoutParams});
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = aHELayoutParamAttribute.layoutGravityAttr;
        }
        layoutParams.width = aHELayoutParamAttribute.widthAttr;
        layoutParams.height = aHELayoutParamAttribute.heightAttr;
        return layoutParams;
    }
}
