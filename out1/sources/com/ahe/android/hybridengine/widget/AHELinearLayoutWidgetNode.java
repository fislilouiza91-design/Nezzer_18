package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.model.AHELayoutParamAttribute;
import com.ahe.android.hybridengine.view.AHENativeLinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHELinearLayoutWidgetNode extends AHELayout implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int HORIZONTAL = 0;
    public static final int VERTICAL = 1;
    private int mOrientation;
    int mTotalLength;

    @WidgetNode(id = 5971992526290704869L)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "869372110") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("869372110", new Object[]{this, obj}) : new AHELinearLayoutWidgetNode();
        }
    }

    private void setChildFrame(AHEWidgetNode aHEWidgetNode, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2006750362")) {
            iSurgeon.surgeon$dispatch("-2006750362", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            aHEWidgetNode.layout(i10, i11, i12 + i10, i13 + i11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "669131575") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("669131575", new Object[]{this, obj}) : new AHELinearLayoutWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-464642197")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-464642197", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (aHEWidgetNode instanceof AHELinearLayoutWidgetNode) {
            return basePropertyChanged(aHEWidgetNode);
        }
        return true;
    }

    public void forceUniformHeight(int i10, int i11) {
        int i12;
        int i13 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1412363977")) {
            iSurgeon.surgeon$dispatch("-1412363977", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int iC = AHEWidgetNode.AHEMeasureSpec.c(getMeasuredHeight(), 1073741824);
        while (i13 < i10) {
            AHEWidgetNode virtualChildAt = getVirtualChildAt(i13);
            if (virtualChildAt == null || virtualChildAt.getVisibility() == 2 || virtualChildAt.layoutHeight != -1) {
                i12 = i11;
            } else {
                int i14 = virtualChildAt.layoutWidth;
                virtualChildAt.layoutWidth = virtualChildAt.getMeasuredWidth();
                i12 = i11;
                measureChildWithMargins(virtualChildAt, i12, 0, iC, 0);
                virtualChildAt.layoutWidth = i14;
            }
            i13++;
            i11 = i12;
        }
    }

    public void forceUniformWidth(int i10, int i11) {
        int i12;
        int i13 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-957065210")) {
            iSurgeon.surgeon$dispatch("-957065210", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int iC = AHEWidgetNode.AHEMeasureSpec.c(getMeasuredWidth(), 1073741824);
        while (i13 < i10) {
            AHEWidgetNode virtualChildAt = getVirtualChildAt(i13);
            if (virtualChildAt == null || virtualChildAt.getVisibility() == 2 || virtualChildAt.layoutWidth != -1) {
                i12 = i11;
            } else {
                int i14 = virtualChildAt.layoutHeight;
                virtualChildAt.layoutHeight = virtualChildAt.getMeasuredHeight();
                i12 = i11;
                measureChildWithMargins(virtualChildAt, iC, 0, i12, 0);
                virtualChildAt.layoutHeight = i14;
            }
            i13++;
            i11 = i12;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout
    public ViewGroup.LayoutParams generateLayoutParams(AHELayoutParamAttribute aHELayoutParamAttribute) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2006003135")) {
            return (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("2006003135", new Object[]{this, aHELayoutParamAttribute});
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(aHELayoutParamAttribute.widthAttr, aHELayoutParamAttribute.heightAttr);
        layoutParams.gravity = aHELayoutParamAttribute.layoutGravityAttr;
        return layoutParams;
    }

    public int getChildrenSkipCount(AHEWidgetNode aHEWidgetNode, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "786095756")) {
            return ((Integer) iSurgeon.surgeon$dispatch("786095756", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10)})).intValue();
        }
        return 0;
    }

    public int getLocationOffset(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-563592124")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-563592124", new Object[]{this, aHEWidgetNode})).intValue();
        }
        return 0;
    }

    public int getOrientation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1610870144") ? ((Integer) iSurgeon.surgeon$dispatch("1610870144", new Object[]{this})).intValue() : this.mOrientation;
    }

    public void layoutHorizontal(int i10, int i11, int i12, int i13) {
        int iA;
        int i14;
        int i15;
        int marginTop;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-152432007")) {
            iSurgeon.surgeon$dispatch("-152432007", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        boolean zIsLayoutRtl = isLayoutRtl();
        int paddingTop = getPaddingTop();
        int i16 = i13 - i11;
        int paddingBottom = i16 - getPaddingBottom();
        int paddingBottom2 = (i16 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        switch (AHEWidgetNode.getAbsoluteGravity(this.childGravity, getDirection())) {
            case 3:
            case 4:
            case 5:
                iA = androidx.appcompat.widget.a.a(i12 - i10, this.mTotalLength, 2, getPaddingLeftWithDirection());
                break;
            case 6:
            case 7:
            case 8:
                iA = ((getPaddingLeftWithDirection() + i12) - i10) - this.mTotalLength;
                break;
            default:
                iA = getPaddingLeftWithDirection();
                break;
        }
        if (this.isEnableOptimize && this.isLayoutFlat) {
            iA += i10;
        }
        if (zIsLayoutRtl) {
            i14 = virtualChildCount - 1;
            i15 = -1;
        } else {
            i14 = 0;
            i15 = 1;
        }
        int childrenSkipCount = 0;
        while (childrenSkipCount < virtualChildCount) {
            int i17 = (i15 * childrenSkipCount) + i14;
            AHEWidgetNode virtualChildAt = getVirtualChildAt(i17);
            if (virtualChildAt == null) {
                iA = measureNullChild(i17) + iA;
            } else {
                if (virtualChildAt.getVisibility() != 2) {
                    int measuredWidth = virtualChildAt.getMeasuredWidth();
                    int measuredHeight = virtualChildAt.getMeasuredHeight();
                    int i18 = virtualChildAt.layoutGravity;
                    if ((virtualChildAt.propertyInitFlag & 1) == 0 && i18 == 0) {
                        i18 = this.childGravity;
                    }
                    switch (i18) {
                        case 0:
                        case 3:
                        case 6:
                            marginTop = virtualChildAt.getMarginTop() + paddingTop;
                            break;
                        case 1:
                        case 4:
                        case 7:
                            marginTop = (virtualChildAt.getMarginTop() + androidx.appcompat.widget.a.a(paddingBottom2, measuredHeight, 2, paddingTop)) - virtualChildAt.getMarginBottom();
                            break;
                        case 2:
                        case 5:
                        case 8:
                            marginTop = (paddingBottom - measuredHeight) - virtualChildAt.getMarginBottom();
                            break;
                        default:
                            marginTop = paddingTop;
                            break;
                    }
                    if (this.isEnableOptimize && this.isLayoutFlat) {
                        marginTop += i11;
                    }
                    int leftMarginWithDirection = virtualChildAt.getLeftMarginWithDirection() + iA;
                    setChildFrame(virtualChildAt, getLocationOffset(virtualChildAt) + leftMarginWithDirection, marginTop, measuredWidth, measuredHeight);
                    iA = getNextLocationOffset(virtualChildAt) + virtualChildAt.getRightMarginWithDirection() + measuredWidth + leftMarginWithDirection;
                    childrenSkipCount += getChildrenSkipCount(virtualChildAt, i17);
                }
                childrenSkipCount++;
            }
            childrenSkipCount++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:0x006c  */
    public void layoutVertical(int i10, int i11, int i12, int i13) {
        int iA;
        int leftMarginWithDirection;
        int childrenSkipCount = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1070297319")) {
            iSurgeon.surgeon$dispatch("1070297319", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        int direction = getDirection();
        int i14 = i12 - i10;
        int paddingRightWithDirection = i14 - getPaddingRightWithDirection();
        int paddingLeftWithDirection = (i14 - getPaddingLeftWithDirection()) - getPaddingRightWithDirection();
        int virtualChildCount = getVirtualChildCount();
        int i15 = this.childGravity;
        if (i15 == 1) {
            iA = androidx.appcompat.widget.a.a(i13 - i11, this.mTotalLength, 2, getPaddingTop());
        } else if (i15 == 2) {
            iA = ((getPaddingTop() + i13) - i11) - this.mTotalLength;
        } else if (i15 == 4) {
            iA = androidx.appcompat.widget.a.a(i13 - i11, this.mTotalLength, 2, getPaddingTop());
        } else if (i15 == 5) {
            iA = ((getPaddingTop() + i13) - i11) - this.mTotalLength;
        } else if (i15 == 7) {
            iA = androidx.appcompat.widget.a.a(i13 - i11, this.mTotalLength, 2, getPaddingTop());
        } else if (i15 != 8) {
            iA = getPaddingTop();
        } else {
            iA = ((getPaddingTop() + i13) - i11) - this.mTotalLength;
        }
        if (this.isEnableOptimize && this.isLayoutFlat) {
            iA += i11;
        }
        while (childrenSkipCount < virtualChildCount) {
            AHEWidgetNode virtualChildAt = getVirtualChildAt(childrenSkipCount);
            if (virtualChildAt == null) {
                iA = measureNullChild(childrenSkipCount) + iA;
            } else if (virtualChildAt.getVisibility() != 2) {
                int measuredWidth = virtualChildAt.getMeasuredWidth();
                int measuredHeight = virtualChildAt.getMeasuredHeight();
                int i16 = virtualChildAt.layoutGravity;
                if ((virtualChildAt.propertyInitFlag & 1) == 0 && i16 == 0) {
                    i16 = this.childGravity;
                }
                switch (AHEWidgetNode.getAbsoluteGravity(i16, direction)) {
                    case 3:
                    case 4:
                    case 5:
                        leftMarginWithDirection = (virtualChildAt.getLeftMarginWithDirection() + androidx.appcompat.widget.a.a(paddingLeftWithDirection, measuredWidth, 2, getPaddingLeftWithDirection())) - virtualChildAt.getRightMarginWithDirection();
                        break;
                    case 6:
                    case 7:
                    case 8:
                        leftMarginWithDirection = (paddingRightWithDirection - measuredWidth) - virtualChildAt.getRightMarginWithDirection();
                        break;
                    default:
                        leftMarginWithDirection = virtualChildAt.getLeftMarginWithDirection() + getPaddingLeftWithDirection();
                        break;
                }
                if (this.isEnableOptimize && this.isLayoutFlat) {
                    leftMarginWithDirection += i10;
                }
                int marginTop = virtualChildAt.getMarginTop() + iA;
                setChildFrame(virtualChildAt, leftMarginWithDirection, getLocationOffset(virtualChildAt) + marginTop, measuredWidth, measuredHeight);
                int nextLocationOffset = getNextLocationOffset(virtualChildAt) + virtualChildAt.getMarginBottom() + measuredHeight + marginTop;
                childrenSkipCount += getChildrenSkipCount(virtualChildAt, childrenSkipCount);
                iA = nextLocationOffset;
            }
            childrenSkipCount++;
        }
    }

    public void measureChildBeforeLayout(AHEWidgetNode aHEWidgetNode, int i10, int i11, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634098221")) {
            iSurgeon.surgeon$dispatch("1634098221", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
        } else {
            measureChildWithMargins(aHEWidgetNode, i11, i12, i13, i14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0170  */
    /* JADX WARN: Code duplicated, block: B:64:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0178  */
    /* JADX WARN: Code duplicated, block: B:66:0x017b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0186  */
    /* JADX WARN: Code duplicated, block: B:70:0x0189  */
    public void measureHorizontal(int i10, int i11) {
        int iMax;
        int i12;
        int i13;
        AHEWidgetNode aHEWidgetNode;
        int i14;
        boolean z10;
        int marginBottom;
        int measuredHeight;
        int i15;
        int iMax2;
        int i16;
        int i17 = 2;
        int i18 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1019706879")) {
            iSurgeon.surgeon$dispatch("-1019706879", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int iA = AHEWidgetNode.AHEMeasureSpec.a(i10);
        int iA2 = AHEWidgetNode.AHEMeasureSpec.a(i11);
        boolean z11 = iA == 1073741824;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        float f10 = 0.0f;
        int childrenSkipCount = 0;
        int i19 = 0;
        int iMax3 = 0;
        int iMax4 = 0;
        int i20 = 0;
        boolean z12 = false;
        boolean z13 = true;
        boolean z14 = false;
        while (childrenSkipCount < virtualChildCount) {
            AHEWidgetNode virtualChildAt = getVirtualChildAt(childrenSkipCount);
            if (virtualChildAt == null) {
                this.mTotalLength = measureNullChild(childrenSkipCount) + this.mTotalLength;
            } else {
                if (virtualChildAt.getVisibility() == i17) {
                    childrenSkipCount += getChildrenSkipCount(virtualChildAt, childrenSkipCount);
                } else {
                    z11 = z11;
                    float weight = (float) (virtualChildAt.getWeight() + ((double) f10));
                    if (virtualChildAt.getWeight() > 0.0d) {
                        virtualChildAt.layoutWidth = i18;
                    }
                    boolean z15 = virtualChildAt.layoutWidth == 0 && virtualChildAt.getWeight() > 0.0d;
                    if (iA == 1073741824 && z15) {
                        if (z11) {
                            this.mTotalLength = virtualChildAt.getMarginRight() + virtualChildAt.getMarginLeft() + this.mTotalLength;
                        } else {
                            int i21 = this.mTotalLength;
                            this.mTotalLength = Math.max(i21, virtualChildAt.getMarginRight() + virtualChildAt.getMarginLeft() + i21);
                        }
                        i12 = i19;
                        iMax3 = iMax3;
                        i13 = iMax4;
                        aHEWidgetNode = virtualChildAt;
                        z12 = true;
                    } else {
                        if (z15) {
                            virtualChildAt.layoutWidth = -2;
                        }
                        i12 = i19;
                        iMax3 = iMax3;
                        i13 = iMax4;
                        aHEWidgetNode = virtualChildAt;
                        measureChildBeforeLayout(aHEWidgetNode, childrenSkipCount, i10, weight == 0.0f ? this.mTotalLength : 0, i11, 0);
                        int measuredWidth = aHEWidgetNode.getMeasuredWidth();
                        if (z15) {
                            aHEWidgetNode.layoutWidth = i18;
                            i20 += measuredWidth;
                        }
                        if (z11) {
                            this.mTotalLength = getNextLocationOffset(aHEWidgetNode) + aHEWidgetNode.getMarginRight() + aHEWidgetNode.getMarginLeft() + measuredWidth + this.mTotalLength;
                        } else {
                            int i22 = this.mTotalLength;
                            this.mTotalLength = Math.max(i22, getNextLocationOffset(aHEWidgetNode) + aHEWidgetNode.getMarginRight() + aHEWidgetNode.getMarginLeft() + measuredWidth + i22);
                        }
                    }
                    if (iA2 != 1073741824) {
                        i14 = -1;
                        if (aHEWidgetNode.layoutHeight == -1) {
                            z10 = true;
                            z14 = true;
                        }
                        marginBottom = aHEWidgetNode.getMarginBottom() + aHEWidgetNode.getMarginTop();
                        measuredHeight = aHEWidgetNode.getMeasuredHeight() + marginBottom;
                        iMax4 = Math.max(i13, measuredHeight);
                        if (z13 || aHEWidgetNode.layoutHeight != i14) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        if (aHEWidgetNode.layoutWidth > 0) {
                            if (z10) {
                                i16 = marginBottom;
                            } else {
                                i16 = measuredHeight;
                            }
                            iMax3 = Math.max(iMax3, i16);
                            iMax2 = i12;
                        } else {
                            if (z10) {
                                i15 = marginBottom;
                            } else {
                                i15 = measuredHeight;
                            }
                            iMax2 = Math.max(i12, i15);
                        }
                        childrenSkipCount += getChildrenSkipCount(aHEWidgetNode, childrenSkipCount);
                        f10 = weight;
                    } else {
                        i14 = -1;
                    }
                    z10 = false;
                    marginBottom = aHEWidgetNode.getMarginBottom() + aHEWidgetNode.getMarginTop();
                    measuredHeight = aHEWidgetNode.getMeasuredHeight() + marginBottom;
                    iMax4 = Math.max(i13, measuredHeight);
                    if (z13) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    if (aHEWidgetNode.layoutWidth > 0) {
                        if (z10) {
                            i16 = marginBottom;
                        } else {
                            i16 = measuredHeight;
                        }
                        iMax3 = Math.max(iMax3, i16);
                        iMax2 = i12;
                    } else {
                        if (z10) {
                            i15 = marginBottom;
                        } else {
                            i15 = measuredHeight;
                        }
                        iMax2 = Math.max(i12, i15);
                    }
                    childrenSkipCount += getChildrenSkipCount(aHEWidgetNode, childrenSkipCount);
                    f10 = weight;
                }
                childrenSkipCount++;
                i19 = iMax2;
                iMax3 = iMax3;
                iMax4 = iMax4;
                z11 = z11;
                i17 = 2;
                i18 = 0;
            }
            iMax2 = i19;
            childrenSkipCount++;
            i19 = iMax2;
            iMax3 = iMax3;
            iMax4 = iMax4;
            z11 = z11;
            i17 = 2;
            i18 = 0;
        }
        int i23 = i19;
        int i24 = iMax3;
        int iMax5 = iMax4;
        boolean z16 = z11;
        int i25 = paddingLeft + paddingRight;
        int i26 = this.mTotalLength + i25;
        this.mTotalLength = i26;
        int iResolveSizeAndState = AHEWidgetNode.resolveSizeAndState(Math.max(i26, getSuggestedMinimumWidth()), i10, 0);
        int i27 = ((16777215 & iResolveSizeAndState) - this.mTotalLength) + i20;
        if (z12 || (i27 != 0 && f10 > 0.0f)) {
            this.mTotalLength = 0;
            int i28 = i27;
            int iMax6 = i23;
            int i29 = 0;
            iMax5 = -1;
            while (i29 < virtualChildCount) {
                AHEWidgetNode virtualChildAt2 = getVirtualChildAt(i29);
                if (virtualChildAt2 == null || virtualChildAt2.getVisibility() == 2) {
                    i29 = i29;
                    i28 = i28;
                } else {
                    double weight2 = virtualChildAt2.getWeight();
                    if (weight2 > 0.0d) {
                        double d10 = f10;
                        int i30 = (int) ((((double) i28) * weight2) / d10);
                        int i31 = i28 - i30;
                        virtualChildAt2.measure(AHEWidgetNode.AHEMeasureSpec.c(Math.max(0, i30), 1073741824), AHELayout.getChildMeasureSpec(i11, virtualChildAt2.getMarginBottom() + virtualChildAt2.getMarginTop() + paddingTop + paddingBottom, virtualChildAt2.layoutHeight));
                        f10 = (float) (d10 - weight2);
                        i28 = i31;
                    }
                    if (z16) {
                        this.mTotalLength = getNextLocationOffset(virtualChildAt2) + virtualChildAt2.getMarginRight() + virtualChildAt2.getMarginLeft() + virtualChildAt2.getMeasuredWidth() + this.mTotalLength;
                    } else {
                        int i32 = this.mTotalLength;
                        this.mTotalLength = Math.max(i32, getNextLocationOffset(virtualChildAt2) + virtualChildAt2.getMarginRight() + virtualChildAt2.getMarginLeft() + virtualChildAt2.getMeasuredWidth() + i32);
                    }
                    boolean z17 = iA2 != 1073741824 && virtualChildAt2.layoutHeight == -1;
                    int marginBottom2 = virtualChildAt2.getMarginBottom() + virtualChildAt2.getMarginTop();
                    int measuredHeight2 = virtualChildAt2.getMeasuredHeight() + marginBottom2;
                    iMax5 = Math.max(iMax5, measuredHeight2);
                    if (!z17) {
                        marginBottom2 = measuredHeight2;
                    }
                    iMax6 = Math.max(iMax6, marginBottom2);
                    z13 = z13 && virtualChildAt2.layoutHeight == -1;
                }
                i29++;
            }
            this.mTotalLength += i25;
            iMax = iMax6;
        } else {
            iMax = Math.max(i23, i24);
        }
        if (z13 || iA2 == 1073741824) {
            iMax = iMax5;
        }
        setMeasuredDimension(iResolveSizeAndState, AHEWidgetNode.resolveSizeAndState(Math.max(paddingTop + paddingBottom + iMax, getSuggestedMinimumHeight()), i11, 0));
        if (z14) {
            forceUniformHeight(virtualChildCount, i10);
        }
    }

    public int measureNullChild(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-174188410")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-174188410", new Object[]{this, Integer.valueOf(i10)})).intValue();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x015b  */
    /* JADX WARN: Code duplicated, block: B:56:0x015e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0167 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0169  */
    /* JADX WARN: Code duplicated, block: B:60:0x016c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0235  */
    public void measureVertical(int i10, int i11) {
        int iMax;
        int i12;
        boolean z10;
        int i13;
        int i14;
        int i15;
        int i16;
        AHEWidgetNode aHEWidgetNode;
        boolean z11;
        int i17;
        int i18;
        int childrenSkipCount;
        int i19;
        int i20 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1586884079")) {
            iSurgeon.surgeon$dispatch("1586884079", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int iA = AHEWidgetNode.AHEMeasureSpec.a(i10);
        int iA2 = AHEWidgetNode.AHEMeasureSpec.a(i11);
        this.mTotalLength = 0;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i21 = 0;
        float f10 = 0.0f;
        int iMax2 = 0;
        int iMax3 = 0;
        int i22 = 0;
        int i23 = 0;
        boolean z12 = false;
        boolean z13 = true;
        boolean z14 = false;
        while (i21 < virtualChildCount) {
            int i24 = virtualChildCount;
            AHEWidgetNode childAt = getChildAt(i21);
            if (childAt == null) {
                this.mTotalLength = measureNullChild(i21) + this.mTotalLength;
            }
            if (childAt.getVisibility() == i20) {
                childrenSkipCount = getChildrenSkipCount(childAt, i21) + i21;
                iMax3 = iMax3;
                iA2 = iA2;
                i24 = i24;
            } else {
                float weight = (float) (childAt.getWeight() + ((double) f10));
                if (childAt.getWeight() > 0.0d) {
                    childAt.layoutHeight = 0;
                }
                boolean z15 = childAt.layoutHeight == 0 && childAt.getWeight() > 0.0d;
                if (iA2 == 1073741824 && z15) {
                    int i25 = this.mTotalLength;
                    this.mTotalLength = Math.max(i25, childAt.getMarginBottom() + childAt.getMarginTop() + i25);
                    aHEWidgetNode = childAt;
                    i15 = iMax2;
                    i16 = i22;
                    z12 = true;
                } else {
                    if (z15) {
                        childAt.layoutHeight = -2;
                    }
                    if (weight == 0.0f) {
                        int i26 = i22;
                        i14 = this.mTotalLength;
                        i13 = i26;
                    } else {
                        i13 = i22;
                        i14 = 0;
                    }
                    i15 = iMax2;
                    boolean z16 = z15;
                    i16 = i13;
                    measureChildBeforeLayout(childAt, i21, i10, 0, i11, i14);
                    aHEWidgetNode = childAt;
                    int measuredHeight = aHEWidgetNode.getMeasuredHeight();
                    if (z16) {
                        aHEWidgetNode.layoutHeight = 0;
                        i23 += measuredHeight;
                    }
                    int i27 = this.mTotalLength;
                    this.mTotalLength = Math.max(i27, aHEWidgetNode.getMarginBottom() + aHEWidgetNode.getMarginTop() + measuredHeight + i27);
                }
                if (iA == 1073741824 || aHEWidgetNode.layoutWidth != -1) {
                    z11 = false;
                } else {
                    z11 = true;
                    z14 = true;
                }
                int marginRight = aHEWidgetNode.getMarginRight() + aHEWidgetNode.getMarginLeft();
                int measuredWidth = aHEWidgetNode.getMeasuredWidth() + marginRight;
                int iMax4 = Math.max(i16, measuredWidth);
                boolean z17 = z11;
                if (z13) {
                    i17 = measuredWidth;
                    z13 = aHEWidgetNode.layoutWidth == -1;
                    if (aHEWidgetNode.getWeight() > 0.0d) {
                        if (z17) {
                            i19 = marginRight;
                        } else {
                            i19 = i17;
                        }
                        iMax3 = Math.max(iMax3, i19);
                        iMax2 = i15;
                    } else {
                        if (z17) {
                            i18 = marginRight;
                        } else {
                            i18 = i17;
                        }
                        iMax2 = Math.max(i15, i18);
                    }
                    childrenSkipCount = i21 + getChildrenSkipCount(aHEWidgetNode, i21);
                    i22 = iMax4;
                    f10 = weight;
                } else {
                    i17 = measuredWidth;
                }
                if (aHEWidgetNode.getWeight() > 0.0d) {
                    if (z17) {
                        i19 = marginRight;
                    } else {
                        i19 = i17;
                    }
                    iMax3 = Math.max(iMax3, i19);
                    iMax2 = i15;
                } else {
                    if (z17) {
                        i18 = marginRight;
                    } else {
                        i18 = i17;
                    }
                    iMax2 = Math.max(i15, i18);
                }
                childrenSkipCount = i21 + getChildrenSkipCount(aHEWidgetNode, i21);
                i22 = iMax4;
                f10 = weight;
            }
            i21 = childrenSkipCount + 1;
            iMax3 = iMax3;
            virtualChildCount = i24;
            iA2 = iA2;
            i20 = 2;
        }
        int i28 = virtualChildCount;
        int iMax5 = iMax2;
        int i29 = iMax3;
        int iMax6 = i22;
        int i30 = paddingTop + paddingBottom;
        int i31 = this.mTotalLength + i30;
        this.mTotalLength = i31;
        int iResolveSizeAndState = AHEWidgetNode.resolveSizeAndState(Math.max(i31, getSuggestedMinimumHeight()), i11, 0);
        int i32 = ((16777215 & iResolveSizeAndState) - this.mTotalLength) + i23;
        if (z12 || (i32 != 0 && f10 > 0.0f)) {
            this.mTotalLength = 0;
            int i33 = i32;
            float f11 = f10;
            int i34 = 0;
            while (i34 < i28) {
                AHEWidgetNode virtualChildAt = getVirtualChildAt(i34);
                int i35 = i34;
                if (virtualChildAt.getVisibility() != 2) {
                    double weight2 = virtualChildAt.getWeight();
                    if (weight2 > 0.0d) {
                        double d10 = f11;
                        int i36 = (int) ((((double) i33) * weight2) / d10);
                        f11 = (float) (d10 - weight2);
                        i33 -= i36;
                        virtualChildAt.measure(AHELayout.getChildMeasureSpec(i10, virtualChildAt.getMarginRight() + virtualChildAt.getMarginLeft() + paddingLeft + paddingRight, virtualChildAt.layoutWidth), AHEWidgetNode.AHEMeasureSpec.c(Math.max(0, i36), 1073741824));
                    }
                    int marginRight2 = virtualChildAt.getMarginRight() + virtualChildAt.getMarginLeft();
                    int measuredWidth2 = virtualChildAt.getMeasuredWidth() + marginRight2;
                    iMax6 = Math.max(iMax6, measuredWidth2);
                    if (iA != 1073741824) {
                        i12 = -1;
                        if (virtualChildAt.layoutWidth != -1) {
                        }
                        iMax5 = Math.max(iMax5, marginRight2);
                        if (z13 || virtualChildAt.layoutWidth != i12) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        int i37 = this.mTotalLength;
                        this.mTotalLength = Math.max(i37, getNextLocationOffset(virtualChildAt) + virtualChildAt.getMarginBottom() + virtualChildAt.getMarginTop() + virtualChildAt.getMeasuredHeight() + i37);
                        z13 = z10;
                    } else {
                        i12 = -1;
                    }
                    marginRight2 = measuredWidth2;
                    iMax5 = Math.max(iMax5, marginRight2);
                    if (z13) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    int i38 = this.mTotalLength;
                    this.mTotalLength = Math.max(i38, getNextLocationOffset(virtualChildAt) + virtualChildAt.getMarginBottom() + virtualChildAt.getMarginTop() + virtualChildAt.getMeasuredHeight() + i38);
                    z13 = z10;
                }
                i34 = i35 + 1;
                i30 = i30;
            }
            this.mTotalLength += i30;
            iMax = iMax5;
        } else {
            iMax = Math.max(iMax5, i29);
        }
        int i39 = iMax6;
        if (z13 || iA == 1073741824) {
            iMax = i39;
        }
        setMeasuredDimension(AHEWidgetNode.resolveSizeAndState(Math.max(paddingLeft + paddingRight + iMax, getSuggestedMinimumWidth()), i10, 0), iResolveSizeAndState);
        if (z14) {
            forceUniformWidth(i28, i11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-602182397")) {
            iSurgeon.surgeon$dispatch("-602182397", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        if (aHEWidgetNode instanceof AHELinearLayoutWidgetNode) {
            this.mOrientation = ((AHELinearLayoutWidgetNode) aHEWidgetNode).mOrientation;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1899244483") ? (View) iSurgeon.surgeon$dispatch("1899244483", new Object[]{this, context}) : new AHENativeLinearLayout(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "614595830")) {
            iSurgeon.surgeon$dispatch("614595830", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
        } else if (this.mOrientation == 1) {
            layoutVertical(i10, i11, i12, i13);
        } else {
            layoutHorizontal(i10, i11, i12, i13);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1512313916")) {
            iSurgeon.surgeon$dispatch("-1512313916", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else if (this.mOrientation == 1) {
            measureVertical(i10, i11);
        } else {
            measureHorizontal(i10, i11);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "729731735")) {
            iSurgeon.surgeon$dispatch("729731735", new Object[]{this, context, view});
            return;
        }
        if (view != null && (view instanceof LinearLayout)) {
            ((LinearLayout) view).setOrientation(this.mOrientation);
        }
        super.onRenderView(context, view);
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1739932110")) {
            iSurgeon.surgeon$dispatch("-1739932110", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
        } else if (-7199229155167727177L == j10) {
            this.mOrientation = i10;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void setBackground(View view) {
        View view2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "541754079")) {
            iSurgeon.surgeon$dispatch("541754079", new Object[]{this, view});
            return;
        }
        if (!(view instanceof AHENativeLinearLayout)) {
            view2 = view;
        } else if (hasCornerRadius()) {
            AHENativeLinearLayout aHENativeLinearLayout = (AHENativeLinearLayout) view;
            com.ahe.android.hybridengine.view.i iVar = new com.ahe.android.hybridengine.view.i();
            int cornerRadius = getCornerRadius();
            if (cornerRadius > 0) {
                iVar.e(view, cornerRadius);
                view2 = view;
            } else {
                view2 = view;
                iVar.f(view2, getCornerRadiusLeftTop(), getCornerRadiusRightTop(), getCornerRadiusLeftBottom(), getCornerRadiusRightBottom());
            }
            aHENativeLinearLayout.setClipRadiusHandler(iVar);
        } else {
            view2 = view;
            com.ahe.android.hybridengine.view.i cLipRadiusHandler = ((AHENativeLinearLayout) view2).getCLipRadiusHandler();
            if (cLipRadiusHandler != null) {
                cLipRadiusHandler.e(view2, 0.0f);
            }
        }
        super.setBackground(view2);
    }

    public void setOrientation(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-682569590")) {
            iSurgeon.surgeon$dispatch("-682569590", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.mOrientation = i10;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout
    public ViewGroup.LayoutParams generateLayoutParams(@NonNull AHELayoutParamAttribute aHELayoutParamAttribute, @NonNull ViewGroup.LayoutParams layoutParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1177270088")) {
            return (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("-1177270088", new Object[]{this, aHELayoutParamAttribute, layoutParams});
        }
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).gravity = aHELayoutParamAttribute.layoutGravityAttr;
        }
        layoutParams.width = aHELayoutParamAttribute.widthAttr;
        layoutParams.height = aHELayoutParamAttribute.heightAttr;
        return layoutParams;
    }
}
