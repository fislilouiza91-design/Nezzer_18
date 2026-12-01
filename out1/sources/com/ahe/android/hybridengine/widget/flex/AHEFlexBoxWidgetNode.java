package com.ahe.android.hybridengine.widget.flex;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.view.i;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEFlexBoxWidgetNode extends AHELayout implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEFLEXLAYOUT_ALIGNCONTENT = 720034277666524146L;
    public static final long AHEFLEXLAYOUT_ALIGNITEMS = 3194409445967639319L;
    public static final long AHEFLEXLAYOUT_FLEXDIRECTION = -1159078162250419875L;
    public static final long AHEFLEXLAYOUT_FLEXWRAP = 2636217293361580369L;
    public static final long AHEFLEXLAYOUT_JUSTIFYCONTENT = 1498822212199586295L;
    public static final long AHE_WIDGET_FLEXLAYOUT = -5003415656744293609L;
    private int mAlignContent;
    private int mAlignItems;
    private int mFlexDirection;
    private List<b> mFlexLines;
    private int mFlexWrap;
    private int mJustifyContent;
    private int mMaxLine = -1;
    private final c mFlexboxHelper = new c(this);
    private final c.a mFlexLinesResult = new c.a();
    private boolean hasFlexProperty = false;
    private boolean hasContainingBlock = false;

    @WidgetNode(id = AHEFlexBoxWidgetNode.AHE_WIDGET_FLEXLAYOUT)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "232212298") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("232212298", new Object[]{this, obj}) : new AHEFlexBoxWidgetNode();
        }
    }

    private boolean allFlexLinesAreDummyBefore(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2019994260")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2019994260", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.mFlexLines.get(i11).c() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean allViewsAreGoneBefore(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1740648354")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1740648354", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)})).booleanValue();
        }
        for (int i12 = 1; i12 <= i11; i12++) {
            AHEWidgetNode flexItemAt = getFlexItemAt(i10 - i12);
            if (flexItemAt != null && flexItemAt.getVisibility() != 2) {
                return false;
            }
        }
        return true;
    }

    private void checkHasContainingBlock() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "620159314")) {
            iSurgeon.surgeon$dispatch("620159314", new Object[]{this});
            return;
        }
        setHasContainingBlock(false);
        if (getParentWidget() instanceof AHEFlexBoxWidgetNode) {
            AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode = (AHEFlexBoxWidgetNode) getParentWidget();
            if (aHEFlexBoxWidgetNode.hasContainingBlock() || aHEFlexBoxWidgetNode.getPositionType() != 0) {
                setHasContainingBlock(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0111  */
    /* JADX WARN: Code duplicated, block: B:57:0x0126  */
    private void layoutHorizontal(boolean z10, int i10, int i11, int i12, int i13) {
        float measuredWidth;
        int i14;
        float measuredWidth2;
        float f10;
        int i15;
        AHEWidgetNode flexItemAt;
        b bVar;
        int i16 = 5;
        int i17 = 4;
        int i18 = 3;
        int i19 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1749903497")) {
            iSurgeon.surgeon$dispatch("-1749903497", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        int containerPaddingStart = getContainerPaddingStart();
        int containerPaddingEnd = getContainerPaddingEnd();
        int i20 = i12 - i10;
        int paddingBottom = (i13 - i11) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        if (this.isEnableOptimize && this.isLayoutFlat) {
            paddingTop += i11;
        }
        int size = this.mFlexLines.size();
        int i21 = paddingBottom;
        int i22 = paddingTop;
        int i23 = 0;
        while (i23 < size) {
            b bVar2 = this.mFlexLines.get(i23);
            int i24 = this.mJustifyContent;
            if (i24 != 0) {
                if (i24 == i19) {
                    int i25 = bVar2.f5769e;
                    measuredWidth = (i20 - i25) + containerPaddingStart;
                    i14 = i25 - containerPaddingStart;
                } else if (i24 == 2) {
                    float f11 = (i20 - bVar2.f5769e) / 2.0f;
                    measuredWidth = f11 + containerPaddingStart;
                    measuredWidth2 = (i20 - containerPaddingEnd) - f11;
                    f10 = 0.0f;
                } else if (i24 == i18) {
                    measuredWidth = containerPaddingStart;
                    int iC = bVar2.c();
                    f10 = (i20 - bVar2.f5769e) / (iC != i19 ? iC - i19 : 1.0f);
                    measuredWidth2 = i20 - containerPaddingEnd;
                } else if (i24 == i17) {
                    int iC2 = bVar2.c();
                    f10 = iC2 != 0 ? (i20 - bVar2.f5769e) / iC2 : 0.0f;
                    float f12 = f10 / 2.0f;
                    float f13 = (i20 - containerPaddingEnd) - f12;
                    measuredWidth = containerPaddingStart + f12;
                    measuredWidth2 = f13;
                } else {
                    if (i24 != i16) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.mJustifyContent);
                    }
                    int iC3 = bVar2.c();
                    f10 = iC3 != 0 ? (i20 - bVar2.f5769e) / (iC3 + i19) : 0.0f;
                    measuredWidth = containerPaddingStart + f10;
                    measuredWidth2 = (i20 - containerPaddingEnd) - f10;
                }
                float fMax = Math.max(f10, 0.0f);
                if (this.isEnableOptimize && this.isLayoutFlat) {
                    float f14 = i10;
                    measuredWidth += f14;
                    measuredWidth2 += f14;
                }
                for (i15 = 0; i15 < bVar2.f5771g; i15++) {
                    flexItemAt = getFlexItemAt(bVar2.f5777m + i15);
                    if (flexItemAt == null && flexItemAt.getVisibility() != 2 && flexItemAt.getPositionType() != 2) {
                        float marginRight = z10 ? flexItemAt.getMarginRight() : flexItemAt.getMarginLeft();
                        float f15 = measuredWidth + marginRight;
                        float marginLeft = z10 ? flexItemAt.getMarginLeft() : flexItemAt.getMarginRight();
                        float f16 = measuredWidth2 - marginLeft;
                        if (this.mFlexWrap != 2) {
                            b bVar3 = bVar2;
                            if (z10) {
                                bVar = bVar3;
                                this.mFlexboxHelper.E(flexItemAt, bVar, z10, Math.round(f16) - flexItemAt.getMeasuredWidth(), i22, Math.round(f16), flexItemAt.getMeasuredHeight() + i22);
                            } else {
                                bVar = bVar3;
                                this.mFlexboxHelper.E(flexItemAt, bVar, z10, Math.round(f15), i22, flexItemAt.getMeasuredWidth() + Math.round(f15), flexItemAt.getMeasuredHeight() + i22);
                            }
                            bVar2 = bVar;
                        } else if (z10) {
                            this.mFlexboxHelper.E(flexItemAt, bVar2, z10, Math.round(f16) - flexItemAt.getMeasuredWidth(), i21 - flexItemAt.getMeasuredHeight(), Math.round(f16), i21);
                        } else {
                            b bVar4 = bVar2;
                            this.mFlexboxHelper.E(flexItemAt, bVar4, z10, Math.round(f15), i21 - flexItemAt.getMeasuredHeight(), flexItemAt.getMeasuredWidth() + Math.round(f15), i21);
                            bVar2 = bVar4;
                        }
                        measuredWidth = flexItemAt.getMeasuredWidth() + fMax + marginLeft + f15;
                        measuredWidth2 = f16 - ((flexItemAt.getMeasuredWidth() + fMax) + marginRight);
                        if (z10) {
                            bVar2.f(flexItemAt);
                        } else {
                            bVar2.f(flexItemAt);
                        }
                    }
                }
                int i26 = bVar2.f5770f;
                i22 += i26;
                i21 -= i26;
                i23++;
                i16 = 5;
                i17 = 4;
                i18 = 3;
                i19 = 1;
            } else {
                measuredWidth = containerPaddingStart;
                i14 = i20 - containerPaddingEnd;
            }
            measuredWidth2 = i14;
            f10 = 0.0f;
            float fMax2 = Math.max(f10, 0.0f);
            if (this.isEnableOptimize) {
                float f17 = i10;
                measuredWidth += f17;
                measuredWidth2 += f17;
            }
            while (i15 < bVar2.f5771g) {
                flexItemAt = getFlexItemAt(bVar2.f5777m + i15);
                if (flexItemAt == null) {
                }
            }
            int i27 = bVar2.f5770f;
            i22 += i27;
            i21 -= i27;
            i23++;
            i16 = 5;
            i17 = 4;
            i18 = 3;
            i19 = 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0127  */
    private void layoutVertical(boolean z10, boolean z11, int i10, int i11, int i12, int i13) {
        float measuredHeight;
        int i14;
        float measuredHeight2;
        float f10;
        int i15;
        AHEWidgetNode flexItemAt;
        int i16 = 5;
        int i17 = 4;
        int i18 = 3;
        int i19 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "940582315")) {
            iSurgeon.surgeon$dispatch("940582315", new Object[]{this, Boolean.valueOf(z10), Boolean.valueOf(z11), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingLeft = z10 ? getPaddingLeft() : getPaddingRight();
        int paddingRight = z10 ? getPaddingRight() : getPaddingLeft();
        int i20 = i13 - i11;
        int i21 = (i12 - i10) - paddingLeft;
        if (this.isEnableOptimize && this.isLayoutFlat) {
            paddingRight += i10;
            i21 += i10;
        }
        int size = this.mFlexLines.size();
        int i22 = paddingRight;
        int i23 = i21;
        int i24 = 0;
        while (i24 < size) {
            b bVar = this.mFlexLines.get(i24);
            int i25 = this.mJustifyContent;
            if (i25 != 0) {
                if (i25 == 1) {
                    int i26 = bVar.f5769e;
                    measuredHeight = (i20 - i26) + paddingTop;
                    i14 = i26 - paddingBottom;
                } else if (i25 == i19) {
                    float f11 = (i20 - bVar.f5769e) / 2.0f;
                    measuredHeight = f11 + paddingTop;
                    measuredHeight2 = (i20 - paddingBottom) - f11;
                    f10 = 0.0f;
                } else if (i25 == i18) {
                    measuredHeight = paddingTop;
                    int iC = bVar.c();
                    f10 = (i20 - bVar.f5769e) / (iC != 1 ? iC - 1 : 1.0f);
                    measuredHeight2 = i20 - paddingBottom;
                } else if (i25 == i17) {
                    int iC2 = bVar.c();
                    f10 = iC2 != 0 ? (i20 - bVar.f5769e) / iC2 : 0.0f;
                    float f12 = f10 / 2.0f;
                    float f13 = (i20 - paddingBottom) - f12;
                    measuredHeight = paddingTop + f12;
                    measuredHeight2 = f13;
                } else {
                    if (i25 != i16) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.mJustifyContent);
                    }
                    int iC3 = bVar.c();
                    f10 = iC3 != 0 ? (i20 - bVar.f5769e) / (iC3 + 1) : 0.0f;
                    measuredHeight = paddingTop + f10;
                    measuredHeight2 = (i20 - paddingBottom) - f10;
                }
                float fMax = Math.max(f10, 0.0f);
                if (this.isEnableOptimize && this.isLayoutFlat) {
                    measuredHeight += i11;
                }
                i15 = 0;
                while (i15 < bVar.f5771g) {
                    flexItemAt = getFlexItemAt(bVar.f5777m + i15);
                    if (flexItemAt == null && flexItemAt.getVisibility() != i19 && flexItemAt.getPositionType() != i19) {
                        float marginTop = flexItemAt.getMarginTop();
                        float f14 = measuredHeight + marginTop;
                        float marginBottom = flexItemAt.getMarginBottom();
                        float f15 = measuredHeight2 - marginBottom;
                        if (!z10) {
                            b bVar2 = bVar;
                            if (z11) {
                                this.mFlexboxHelper.F(flexItemAt, bVar2, false, i22, Math.round(f15) - flexItemAt.getMeasuredHeight(), flexItemAt.getMeasuredWidth() + i22, Math.round(f15));
                            } else {
                                this.mFlexboxHelper.F(flexItemAt, bVar2, false, i22, Math.round(f14), flexItemAt.getMeasuredWidth() + i22, flexItemAt.getMeasuredHeight() + Math.round(f14));
                            }
                            bVar = bVar2;
                        } else if (z11) {
                            this.mFlexboxHelper.F(flexItemAt, bVar, true, i23 - flexItemAt.getMeasuredWidth(), Math.round(f15) - flexItemAt.getMeasuredHeight(), i23, Math.round(f15));
                        } else {
                            b bVar3 = bVar;
                            this.mFlexboxHelper.F(flexItemAt, bVar3, true, i23 - flexItemAt.getMeasuredWidth(), Math.round(f14), i23, flexItemAt.getMeasuredHeight() + Math.round(f14));
                            bVar = bVar3;
                        }
                        measuredHeight = flexItemAt.getMeasuredHeight() + fMax + marginBottom + f14;
                        measuredHeight2 = f15 - ((flexItemAt.getMeasuredHeight() + fMax) + marginTop);
                        if (z11) {
                            bVar.f(flexItemAt);
                        } else {
                            bVar.f(flexItemAt);
                        }
                    }
                    i15++;
                    i19 = 2;
                }
                int i27 = bVar.f5770f;
                i22 += i27;
                i23 -= i27;
                i24++;
                i16 = 5;
                i17 = 4;
                i18 = 3;
                i19 = 2;
            } else {
                measuredHeight = paddingTop;
                i14 = i20 - paddingBottom;
            }
            measuredHeight2 = i14;
            f10 = 0.0f;
            float fMax2 = Math.max(f10, 0.0f);
            if (this.isEnableOptimize) {
                measuredHeight += i11;
            }
            i15 = 0;
            while (i15 < bVar.f5771g) {
                flexItemAt = getFlexItemAt(bVar.f5777m + i15);
                if (flexItemAt == null) {
                }
                i15++;
                i19 = 2;
            }
            int i28 = bVar.f5770f;
            i22 += i28;
            i23 -= i28;
            i24++;
            i16 = 5;
            i17 = 4;
            i18 = 3;
            i19 = 2;
        }
    }

    private void measureVertical(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1752333205")) {
            iSurgeon.surgeon$dispatch("-1752333205", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        this.mFlexLinesResult.a();
        this.mFlexboxHelper.e(this.mFlexLinesResult, i10, i11);
        this.mFlexLines = this.mFlexLinesResult.f5783a;
        this.mFlexboxHelper.o(i10, i11);
        this.mFlexboxHelper.n(i10, i11, getPaddingRight() + getPaddingLeft());
        this.mFlexboxHelper.N();
        setMeasuredDimensionForFlex(this.mFlexDirection, i10, i11, this.mFlexLinesResult.f5784b);
        this.mFlexboxHelper.G(this);
    }

    private void setMeasuredDimensionForFlex(int i10, int i11, int i12, int i13) {
        int paddingBottom;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1544253829")) {
            iSurgeon.surgeon$dispatch("-1544253829", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        int iA = AHEWidgetNode.AHEMeasureSpec.a(i11);
        int iB = AHEWidgetNode.AHEMeasureSpec.b(i11);
        int iA2 = AHEWidgetNode.AHEMeasureSpec.a(i12);
        int iB2 = AHEWidgetNode.AHEMeasureSpec.b(i12);
        if (i10 == 0 || i10 == 1) {
            paddingBottom = getPaddingBottom() + getPaddingTop() + getSumOfCrossSize();
            largestMainSize = getLargestMainSize();
        } else {
            if (i10 != 2 && i10 != 3) {
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i10, "Invalid flex direction: "));
            }
            paddingBottom = getLargestMainSize();
            largestMainSize = getPaddingRight() + getPaddingLeft() + getSumOfCrossSize();
        }
        if (iA == Integer.MIN_VALUE) {
            if (iB < largestMainSize) {
                i13 = AHEWidgetNode.combineMeasuredStates(i13, AHEWidgetNode.MEASURED_STATE_TOO_SMALL);
            } else {
                iB = largestMainSize;
            }
            iResolveSizeAndState = AHEWidgetNode.resolveSizeAndState(iB, i11, i13);
        } else if (iA == 0) {
            iResolveSizeAndState = AHEWidgetNode.resolveSizeAndState(largestMainSize, i11, i13);
        } else {
            if (iA != 1073741824) {
                throw new IllegalStateException(androidx.appcompat.view.menu.c.a(iA, "Unknown width mode is set: "));
            }
            if (iB < largestMainSize) {
                i13 = AHEWidgetNode.combineMeasuredStates(i13, AHEWidgetNode.MEASURED_STATE_TOO_SMALL);
            }
            iResolveSizeAndState = AHEWidgetNode.resolveSizeAndState(iB, i11, i13);
        }
        if (iA2 == Integer.MIN_VALUE) {
            if (iB2 < paddingBottom) {
                i13 = AHEWidgetNode.combineMeasuredStates(i13, 256);
            } else {
                iB2 = paddingBottom;
            }
            iResolveSizeAndState2 = AHEWidgetNode.resolveSizeAndState(iB2, i12, i13);
        } else if (iA2 == 0) {
            iResolveSizeAndState2 = AHEWidgetNode.resolveSizeAndState(paddingBottom, i12, i13);
        } else {
            if (iA2 != 1073741824) {
                throw new IllegalStateException(androidx.appcompat.view.menu.c.a(iA2, "Unknown height mode is set: "));
            }
            if (iB2 < paddingBottom) {
                i13 = AHEWidgetNode.combineMeasuredStates(i13, 256);
            }
            iResolveSizeAndState2 = AHEWidgetNode.resolveSizeAndState(iB2, i12, i13);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "13899187") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("13899187", new Object[]{this, obj}) : new AHEFlexBoxWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public boolean changed(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-815987601")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-815987601", new Object[]{this, aHEWidgetNode})).booleanValue();
        }
        if (!(aHEWidgetNode instanceof AHEFlexBoxWidgetNode)) {
            return true;
        }
        AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode = (AHEFlexBoxWidgetNode) aHEWidgetNode;
        return (aHEFlexBoxWidgetNode.getAlignItems() != 4 && aHEFlexBoxWidgetNode.getAlignContent() != 5 && aHEFlexBoxWidgetNode.getJustifyContent() == this.mJustifyContent && aHEFlexBoxWidgetNode.getFlexWrap() == this.mFlexWrap && aHEFlexBoxWidgetNode.getAlignContent() == this.mAlignContent && aHEFlexBoxWidgetNode.getFlexDirection() == this.mFlexDirection && aHEFlexBoxWidgetNode.getAlignItems() == this.mAlignItems && !basePropertyChanged(aHEWidgetNode)) ? false : true;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void defaultPreProcessCssPercentProp(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "40602125")) {
            iSurgeon.surgeon$dispatch("40602125", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        }
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public int getAlignContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1347649080") ? ((Integer) iSurgeon.surgeon$dispatch("-1347649080", new Object[]{this})).intValue() : this.mAlignContent;
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public int getAlignItems() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1547648865") ? ((Integer) iSurgeon.surgeon$dispatch("1547648865", new Object[]{this})).intValue() : this.mAlignItems;
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public int getChildHeightMeasureSpec(int i10, int i11, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1902838595") ? ((Integer) iSurgeon.surgeon$dispatch("1902838595", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)})).intValue() : AHELayout.getChildMeasureSpec(i10, i11, i12);
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public int getChildWidthMeasureSpec(int i10, int i11, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2001607716") ? ((Integer) iSurgeon.surgeon$dispatch("2001607716", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)})).intValue() : AHELayout.getChildMeasureSpec(i10, i11, i12);
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public int getContainerPaddingBottom() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1085250943") ? ((Integer) iSurgeon.surgeon$dispatch("-1085250943", new Object[]{this})).intValue() : getPaddingBottom();
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public int getContainerPaddingEnd() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1748385289")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1748385289", new Object[]{this})).intValue();
        }
        return getDirection() == 1 ? getPaddingLeft() : getPaddingRight();
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public int getContainerPaddingLeft() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "29374501") ? ((Integer) iSurgeon.surgeon$dispatch("29374501", new Object[]{this})).intValue() : getPaddingLeft();
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public int getContainerPaddingRight() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2052393512") ? ((Integer) iSurgeon.surgeon$dispatch("2052393512", new Object[]{this})).intValue() : getPaddingRight();
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public int getContainerPaddingStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "510302754")) {
            return ((Integer) iSurgeon.surgeon$dispatch("510302754", new Object[]{this})).intValue();
        }
        return getDirection() == 1 ? getPaddingRight() : getPaddingLeft();
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public int getContainerPaddingTop() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2115863729") ? ((Integer) iSurgeon.surgeon$dispatch("-2115863729", new Object[]{this})).intValue() : getPaddingTop();
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public int getFlexDirection() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1525301234") ? ((Integer) iSurgeon.surgeon$dispatch("-1525301234", new Object[]{this})).intValue() : this.mFlexDirection;
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public AHEWidgetNode getFlexItemAt(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2042662687")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("2042662687", new Object[]{this, Integer.valueOf(i10)});
        }
        int childrenCount = getChildrenCount();
        if (i10 < 0 || i10 >= childrenCount) {
            return null;
        }
        return getChildAt(i10);
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public int getFlexItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2073323697") ? ((Integer) iSurgeon.surgeon$dispatch("2073323697", new Object[]{this})).intValue() : getChildrenCount();
    }

    public List<b> getFlexLines() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-716864052")) {
            return (List) iSurgeon.surgeon$dispatch("-716864052", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList(this.mFlexLines.size());
        for (b bVar : this.mFlexLines) {
            if (bVar.c() != 0) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public List<b> getFlexLinesInternal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1974688105") ? (List) iSurgeon.surgeon$dispatch("1974688105", new Object[]{this}) : this.mFlexLines;
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public int getFlexWrap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1324523321") ? ((Integer) iSurgeon.surgeon$dispatch("1324523321", new Object[]{this})).intValue() : this.mFlexWrap;
    }

    public int getJustifyContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1278398099") ? ((Integer) iSurgeon.surgeon$dispatch("1278398099", new Object[]{this})).intValue() : this.mJustifyContent;
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public int getLargestMainSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-754151874")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-754151874", new Object[]{this})).intValue();
        }
        Iterator<b> it = this.mFlexLines.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().f5769e);
        }
        return iMax;
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public int getMaxLine() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-176497700") ? ((Integer) iSurgeon.surgeon$dispatch("-176497700", new Object[]{this})).intValue() : this.mMaxLine;
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public int getSumOfCrossSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "29654429")) {
            return ((Integer) iSurgeon.surgeon$dispatch("29654429", new Object[]{this})).intValue();
        }
        int size = this.mFlexLines.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += this.mFlexLines.get(i11).f5770f;
        }
        return i10;
    }

    public boolean hasContainingBlock() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-676081238") ? ((Boolean) iSurgeon.surgeon$dispatch("-676081238", new Object[]{this})).booleanValue() : this.hasContainingBlock;
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public boolean hasFlexProperty() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "226986139") ? ((Boolean) iSurgeon.surgeon$dispatch("226986139", new Object[]{this})).booleanValue() : this.hasFlexProperty;
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public boolean isMainAxisDirectionHorizontal() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1501187652")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1501187652", new Object[]{this})).booleanValue();
        }
        int i10 = this.mFlexDirection;
        return i10 == 0 || i10 == 1;
    }

    public void measureHorizontal(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1666946691")) {
            iSurgeon.surgeon$dispatch("-1666946691", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        this.mFlexLinesResult.a();
        this.mFlexboxHelper.d(this.mFlexLinesResult, i10, i11);
        this.mFlexLines = this.mFlexLinesResult.f5783a;
        this.mFlexboxHelper.o(i10, i11);
        if (this.mAlignItems == 3) {
            for (b bVar : this.mFlexLines) {
                int iMax = Integer.MIN_VALUE;
                for (int i12 = 0; i12 < bVar.f5771g; i12++) {
                    AHEWidgetNode flexItemAt = getFlexItemAt(bVar.f5777m + i12);
                    if (flexItemAt != null && flexItemAt.getVisibility() != 2 && flexItemAt.getPositionType() != 2) {
                        int marginTop = flexItemAt.getMarginTop();
                        iMax = this.mFlexWrap != 2 ? Math.max(iMax, flexItemAt.getMeasuredHeight() + Math.max(0, marginTop) + marginTop) : Math.max(iMax, flexItemAt.getMeasuredHeight() + marginTop + Math.max(0 - flexItemAt.getMeasuredHeight(), marginTop));
                    }
                }
                bVar.f5770f = iMax;
            }
        }
        this.mFlexboxHelper.n(i10, i11, getPaddingBottom() + getPaddingTop());
        this.mFlexboxHelper.N();
        setMeasuredDimensionForFlex(this.mFlexDirection, i10, i11, this.mFlexLinesResult.f5784b);
        this.mFlexboxHelper.G(this);
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1391011967")) {
            iSurgeon.surgeon$dispatch("1391011967", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        if (aHEWidgetNode instanceof AHEFlexBoxWidgetNode) {
            AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode = (AHEFlexBoxWidgetNode) aHEWidgetNode;
            this.mJustifyContent = aHEFlexBoxWidgetNode.getJustifyContent();
            this.mFlexWrap = aHEFlexBoxWidgetNode.getFlexWrap();
            this.mAlignContent = aHEFlexBoxWidgetNode.getAlignContent();
            this.mFlexDirection = aHEFlexBoxWidgetNode.getFlexDirection();
            this.mAlignItems = aHEFlexBoxWidgetNode.getAlignItems();
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "641926463") ? (View) iSurgeon.surgeon$dispatch("641926463", new Object[]{this, context}) : new FlexLayout(context);
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-654298766")) {
            iSurgeon.surgeon$dispatch("-654298766", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        setFrame(i10, i11, i12, i13);
        int direction = getDirection();
        checkHasContainingBlock();
        int i14 = this.mFlexDirection;
        if (i14 == 0) {
            z11 = direction == 1;
            layoutHorizontal(z11, i10, i11, i12, i13);
        } else if (i14 == 1) {
            z11 = direction != 1;
            layoutHorizontal(z11, i10, i11, i12, i13);
        } else if (i14 == 2) {
            boolean z12 = direction == 1;
            if (this.mFlexWrap == 2) {
                z12 = !z12;
            }
            z11 = z12;
            layoutVertical(z11, false, i10, i11, i12, i13);
        } else {
            if (i14 != 3) {
                throw new IllegalStateException("Invalid flex direction is set: " + this.mFlexDirection);
            }
            boolean z13 = direction == 1;
            if (this.mFlexWrap == 2) {
                z13 = !z13;
            }
            z11 = z13;
            layoutVertical(z11, true, i10, i11, i12, i13);
        }
        boolean z14 = z11;
        AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode = (getPositionType() != 0 || getParentWidget() == null || (getPositionType() == 0 && !this.hasContainingBlock)) ? this : null;
        if (aHEFlexBoxWidgetNode != null) {
            this.mFlexboxHelper.D(this, aHEFlexBoxWidgetNode, z14, 0, 0);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2079657792")) {
            iSurgeon.surgeon$dispatch("2079657792", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int i12 = this.mFlexDirection;
        if (i12 == 0 || i12 == 1) {
            measureHorizontal(i10, i11);
        } else if (i12 == 2 || i12 == 3) {
            measureVertical(i10, i11);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.mFlexDirection);
        }
    }

    public void onNewFlexItemAdded(int i10, int i11, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1153732865")) {
            iSurgeon.surgeon$dispatch("-1153732865", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), bVar});
        }
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public void onNewFlexLineAdded(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1466216414")) {
            iSurgeon.surgeon$dispatch("1466216414", new Object[]{this, bVar});
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "407578779")) {
            iSurgeon.surgeon$dispatch("407578779", new Object[]{this, context, view});
        } else {
            super.onRenderView(context, view);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHELayout, com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1907795374")) {
            iSurgeon.surgeon$dispatch("1907795374", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == AHEFLEXLAYOUT_FLEXDIRECTION) {
            this.mFlexDirection = i10;
            return;
        }
        if (j10 == AHEFLEXLAYOUT_ALIGNITEMS) {
            this.mAlignItems = i10;
            return;
        }
        if (j10 == AHEFLEXLAYOUT_FLEXWRAP) {
            this.mFlexWrap = i10;
            return;
        }
        if (j10 == AHEFLEXLAYOUT_ALIGNCONTENT) {
            this.mAlignContent = i10;
        } else if (j10 == AHEFLEXLAYOUT_JUSTIFYCONTENT) {
            this.mJustifyContent = i10;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    public void removeAllViews() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-756659238")) {
            iSurgeon.surgeon$dispatch("-756659238", new Object[]{this});
        }
    }

    public void removeViewAt(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1431017684")) {
            iSurgeon.surgeon$dispatch("1431017684", new Object[]{this, Integer.valueOf(i10)});
        }
    }

    public void setAlignContent(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-371146534")) {
            iSurgeon.surgeon$dispatch("-371146534", new Object[]{this, Integer.valueOf(i10)});
        }
    }

    public void setAlignItems(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-207648415")) {
            iSurgeon.surgeon$dispatch("-207648415", new Object[]{this, Integer.valueOf(i10)});
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void setBackground(View view) {
        View view2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1256479517")) {
            iSurgeon.surgeon$dispatch("-1256479517", new Object[]{this, view});
            return;
        }
        if (!(view instanceof FlexLayout)) {
            view2 = view;
        } else if (hasCornerRadius()) {
            FlexLayout flexLayout = (FlexLayout) view;
            i iVar = new i();
            int cornerRadius = getCornerRadius();
            if (cornerRadius > 0) {
                iVar.e(view, cornerRadius);
                view2 = view;
            } else {
                view2 = view;
                iVar.f(view2, getCornerRadiusLeftTop(), getCornerRadiusRightTop(), getCornerRadiusLeftBottom(), getCornerRadiusRightBottom());
            }
            flexLayout.setCLipRadiusHandler(iVar);
        } else {
            view2 = view;
            i cLipRadiusHandler = ((FlexLayout) view2).getCLipRadiusHandler();
            if (cLipRadiusHandler != null) {
                cLipRadiusHandler.e(view2, 0.0f);
            }
        }
        super.setBackground(view2);
    }

    public void setFlexDirection(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-650591556")) {
            iSurgeon.surgeon$dispatch("-650591556", new Object[]{this, Integer.valueOf(i10)});
        }
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public void setFlexLines(List<b> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1458655976")) {
            iSurgeon.surgeon$dispatch("-1458655976", new Object[]{this, list});
        } else {
            this.mFlexLines = list;
        }
    }

    public void setFlexWrap(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-978667639")) {
            iSurgeon.surgeon$dispatch("-978667639", new Object[]{this, Integer.valueOf(i10)});
        }
    }

    public void setHasContainingBlock(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1248139548")) {
            iSurgeon.surgeon$dispatch("1248139548", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.hasContainingBlock = z10;
        }
    }

    @Override // com.ahe.android.hybridengine.widget.flex.a
    public void setHasFlexProperty(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1254573905")) {
            iSurgeon.surgeon$dispatch("-1254573905", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.hasFlexProperty = z10;
        }
    }

    public void setJustifyContent(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-783091089")) {
            iSurgeon.surgeon$dispatch("-783091089", new Object[]{this, Integer.valueOf(i10)});
        }
    }

    public void setMaxLine(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1346799534")) {
            iSurgeon.surgeon$dispatch("1346799534", new Object[]{this, Integer.valueOf(i10)});
        }
    }
}
