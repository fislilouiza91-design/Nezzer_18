package com.ahe.android.hybridengine.widget.flex;

import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AHEFlexBoxWidgetNode f5780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f5781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f5782c;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList f5783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5784b;

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1938101783")) {
                iSurgeon.surgeon$dispatch("1938101783", new Object[]{this});
            } else {
                this.f5783a = null;
                this.f5784b = 0;
            }
        }
    }

    public static class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5786b;

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1756155153")) {
                iSurgeon.surgeon$dispatch("1756155153", new Object[]{this});
            } else {
                this.f5785a = 0;
                this.f5786b = 0;
            }
        }
    }

    public c(AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode) {
        b bVar = new b();
        bVar.f5785a = 0;
        bVar.f5786b = 0;
        this.f5782c = bVar;
        this.f5780a = aHEFlexBoxWidgetNode;
    }

    public final boolean A(AHEWidgetNode aHEWidgetNode, int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1054038569")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1054038569", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Boolean.valueOf(z10)})).booleanValue();
        }
        return !C(i10) ? aHEWidgetNode.getFlexTop() == Integer.MIN_VALUE : !z10 ? aHEWidgetNode.getFlexLeft() != Integer.MIN_VALUE : aHEWidgetNode.getFlexRight() != Integer.MIN_VALUE;
    }

    public final boolean B(int i10, int i11, com.ahe.android.hybridengine.widget.flex.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1975351548")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1975351548", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), bVar})).booleanValue();
        }
        return i10 == i11 - 1 && bVar.c() != 0;
    }

    public final boolean C(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "236375856")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("236375856", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        return i10 == 0 || i10 == 1;
    }

    public final void D(AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode, AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode2, boolean z10, int i10, int i11) {
        c cVar = this;
        boolean z11 = z10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1220618582")) {
            iSurgeon.surgeon$dispatch("1220618582", new Object[]{cVar, aHEFlexBoxWidgetNode, aHEFlexBoxWidgetNode2, Boolean.valueOf(z11), Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int flexItemCount = aHEFlexBoxWidgetNode.getFlexItemCount();
        int i12 = 0;
        while (i12 < flexItemCount) {
            AHEWidgetNode flexItemAt = aHEFlexBoxWidgetNode.getFlexItemAt(i12);
            if (flexItemAt.getVisibility() != 2) {
                if (flexItemAt.getPositionType() == 2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "544988163")) {
                        iSurgeon2.surgeon$dispatch("544988163", new Object[]{cVar, aHEFlexBoxWidgetNode, flexItemAt, aHEFlexBoxWidgetNode2, Boolean.valueOf(z11), Integer.valueOf(i10), Integer.valueOf(i11)});
                    } else if (flexItemAt.getPositionType() == 2 && flexItemAt.getVisibility() != 8) {
                        int I = cVar.I(aHEFlexBoxWidgetNode.getFlexDirection(), z11);
                        int iH = cVar.H(I, z11);
                        int measuredWidth = flexItemAt.getMeasuredWidth();
                        int measuredHeight = flexItemAt.getMeasuredHeight();
                        int iB = cVar.b(flexItemAt, aHEFlexBoxWidgetNode2, z11, I, true);
                        int iB2 = b(flexItemAt, aHEFlexBoxWidgetNode2, z10, iH, false);
                        if (C(I)) {
                            if (y(flexItemAt.getFlexLeft()) || y(flexItemAt.getFlexRight())) {
                                iB -= i10;
                            }
                            if (y(flexItemAt.getFlexTop()) || y(flexItemAt.getFlexBottom())) {
                                iB2 -= i11;
                            }
                        } else {
                            if (y(flexItemAt.getFlexLeft()) || y(flexItemAt.getFlexRight())) {
                                iB2 -= i10;
                            }
                            if (y(flexItemAt.getFlexTop()) || y(flexItemAt.getFlexBottom())) {
                                iB -= i11;
                            }
                            int i13 = iB;
                            iB = iB2;
                            iB2 = i13;
                        }
                        if (aHEFlexBoxWidgetNode.isEnableOptimize() && aHEFlexBoxWidgetNode.isLayoutFlat()) {
                            iB = aHEFlexBoxWidgetNode2.getLeft() + iB;
                            iB2 += aHEFlexBoxWidgetNode2.getTop();
                        }
                        int i14 = iB;
                        flexItemAt.layout(i14, iB2, i14 + measuredWidth, iB2 + measuredHeight);
                    }
                } else if (flexItemAt.getPositionType() == 0 && (flexItemAt instanceof AHEFlexBoxWidgetNode)) {
                    cVar.D((AHEFlexBoxWidgetNode) flexItemAt, aHEFlexBoxWidgetNode2, z10, flexItemAt.getLeft() + i10, flexItemAt.getTop() + i11);
                }
            }
            i12++;
            cVar = this;
            z11 = z10;
        }
    }

    public final void E(AHEWidgetNode aHEWidgetNode, com.ahe.android.hybridengine.widget.flex.b bVar, boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-533152038")) {
            iSurgeon.surgeon$dispatch("-533152038", new Object[]{this, aHEWidgetNode, bVar, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode = this.f5780a;
        int alignItems = aHEFlexBoxWidgetNode.getAlignItems();
        if (aHEWidgetNode.getAlignSelf() != -1) {
            alignItems = aHEWidgetNode.getAlignSelf();
        }
        int i14 = alignItems;
        int i15 = bVar.f5770f;
        w(aHEWidgetNode, this.f5782c, aHEFlexBoxWidgetNode.getFlexDirection(), z10, i12 - i10, i13 - i11);
        b bVar2 = this.f5782c;
        if (i14 != 0) {
            if (i14 == 1) {
                if (aHEFlexBoxWidgetNode.getFlexWrap() == 2) {
                    aHEWidgetNode.layout(i10 + bVar2.f5785a, aHEWidgetNode.getMarginTop() + aHEWidgetNode.getMeasuredHeight() + (i11 - i15) + bVar2.f5786b, i12 + bVar2.f5785a, aHEWidgetNode.getMarginTop() + aHEWidgetNode.getMeasuredHeight() + (i13 - i15) + bVar2.f5786b);
                    return;
                } else {
                    int i16 = i11 + i15;
                    aHEWidgetNode.layout(i10 + bVar2.f5785a, ((i16 - aHEWidgetNode.getMeasuredHeight()) - aHEWidgetNode.getMarginBottom()) + bVar2.f5786b, i12 + bVar2.f5785a, (i16 - aHEWidgetNode.getMarginBottom()) + bVar2.f5786b);
                    return;
                }
            }
            if (i14 == 2) {
                int marginTop = ((aHEWidgetNode.getMarginTop() + (i15 - aHEWidgetNode.getMeasuredHeight())) - aHEWidgetNode.getMarginBottom()) / 2;
                if (aHEFlexBoxWidgetNode.getFlexWrap() != 2) {
                    int i17 = bVar2.f5785a;
                    int i18 = i11 + marginTop;
                    aHEWidgetNode.layout(i10 + i17, bVar2.f5786b + i18, i12 + i17, aHEWidgetNode.getMeasuredHeight() + i18 + bVar2.f5786b);
                    return;
                } else {
                    int i19 = bVar2.f5785a;
                    int i20 = i11 - marginTop;
                    aHEWidgetNode.layout(i10 + i19, bVar2.f5786b + i20, i12 + i19, aHEWidgetNode.getMeasuredHeight() + i20 + bVar2.f5786b);
                    return;
                }
            }
            if (i14 == 3) {
                if (aHEFlexBoxWidgetNode.getFlexWrap() != 2) {
                    int iMax = Math.max(0, aHEWidgetNode.getMarginTop());
                    int i21 = bVar2.f5785a;
                    int i22 = bVar2.f5786b;
                    aHEWidgetNode.layout(i10 + i21, i11 + iMax + i22, i12 + i21, i13 + iMax + i22);
                    return;
                }
                int iMax2 = Math.max(0 - aHEWidgetNode.getMeasuredHeight(), aHEWidgetNode.getMarginBottom());
                int i23 = bVar2.f5785a;
                int i24 = bVar2.f5786b;
                aHEWidgetNode.layout(i10 + i23, (i11 - iMax2) + i24, i12 + i23, (i13 - iMax2) + i24);
                return;
            }
            if (i14 != 4) {
                return;
            }
        }
        if (aHEFlexBoxWidgetNode.getFlexWrap() != 2) {
            aHEWidgetNode.layout(i10 + bVar2.f5785a, aHEWidgetNode.getMarginTop() + i11 + bVar2.f5786b, i12 + bVar2.f5785a, aHEWidgetNode.getMarginTop() + i13 + bVar2.f5786b);
        } else {
            aHEWidgetNode.layout(i10 + bVar2.f5785a, (i11 - aHEWidgetNode.getMarginBottom()) + bVar2.f5786b, i12 + bVar2.f5785a, (i13 - aHEWidgetNode.getMarginBottom()) + bVar2.f5786b);
        }
    }

    public final void F(AHEWidgetNode aHEWidgetNode, com.ahe.android.hybridengine.widget.flex.b bVar, boolean z10, int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1196922708")) {
            iSurgeon.surgeon$dispatch("-1196922708", new Object[]{this, aHEWidgetNode, bVar, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode = this.f5780a;
        int alignItems = aHEFlexBoxWidgetNode.getAlignItems();
        if (aHEWidgetNode.getAlignSelf() != -1) {
            alignItems = aHEWidgetNode.getAlignSelf();
        }
        int i14 = alignItems;
        int i15 = bVar.f5770f;
        int marginRight = z10 ? aHEWidgetNode.getMarginRight() : aHEWidgetNode.getMarginLeft();
        int marginLeft = z10 ? aHEWidgetNode.getMarginLeft() : aHEWidgetNode.getMarginRight();
        w(aHEWidgetNode, this.f5782c, aHEFlexBoxWidgetNode.getFlexDirection(), z10, i12 - i10, i13 - i11);
        b bVar2 = this.f5782c;
        if (i14 != 0) {
            if (i14 == 1) {
                if (z10) {
                    aHEWidgetNode.layout(aHEWidgetNode.getMeasuredWidth() + (i10 - i15) + marginRight + bVar2.f5785a, i11 + bVar2.f5786b, aHEWidgetNode.getMeasuredWidth() + (i12 - i15) + marginRight + bVar2.f5785a, i13 + bVar2.f5786b);
                    return;
                } else {
                    aHEWidgetNode.layout((((i10 + i15) - aHEWidgetNode.getMeasuredWidth()) - marginLeft) + bVar2.f5785a, i11 + bVar2.f5786b, (((i12 + i15) - aHEWidgetNode.getMeasuredWidth()) - marginLeft) + bVar2.f5785a, i13 + bVar2.f5786b);
                    return;
                }
            }
            if (i14 == 2) {
                int measuredWidth = (((i15 - aHEWidgetNode.getMeasuredWidth()) - marginRight) - marginLeft) / 2;
                if (z10) {
                    int i16 = bVar2.f5785a;
                    int i17 = bVar2.f5786b;
                    aHEWidgetNode.layout(((i10 - marginLeft) - measuredWidth) + i16, i11 + i17, ((i12 - marginLeft) - measuredWidth) + i16, i13 + i17);
                    return;
                } else {
                    int i18 = bVar2.f5785a;
                    int i19 = bVar2.f5786b;
                    aHEWidgetNode.layout(i10 + marginRight + measuredWidth + i18, i11 + i19, i12 + marginRight + measuredWidth + i18, i13 + i19);
                    return;
                }
            }
            if (i14 != 3 && i14 != 4) {
                return;
            }
        }
        if (z10) {
            int i20 = bVar2.f5785a;
            int i21 = bVar2.f5786b;
            aHEWidgetNode.layout((i10 - marginLeft) + i20, i11 + i21, (i12 - marginLeft) + i20, i13 + i21);
        } else {
            int i22 = bVar2.f5785a;
            int i23 = bVar2.f5786b;
            aHEWidgetNode.layout(i10 + marginRight + i22, i11 + i23, i12 + marginRight + i22, i13 + i23);
        }
    }

    public final void G(AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode) {
        AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode2;
        int iC;
        int iC2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1969215442")) {
            iSurgeon.surgeon$dispatch("-1969215442", new Object[]{this, aHEFlexBoxWidgetNode});
            return;
        }
        for (int i10 = 0; i10 < aHEFlexBoxWidgetNode.getChildrenCount(); i10++) {
            AHEWidgetNode childAt = aHEFlexBoxWidgetNode.getChildAt(i10);
            if (childAt.getVisibility() != 2 && childAt.getPositionType() == 2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (!InstrumentAPI.support(iSurgeon2, "679138109")) {
                    aHEFlexBoxWidgetNode2 = aHEFlexBoxWidgetNode;
                    while (true) {
                        if (aHEFlexBoxWidgetNode2 == null) {
                            aHEFlexBoxWidgetNode2 = null;
                            break;
                        } else {
                            if (aHEFlexBoxWidgetNode2.getPositionType() != 0) {
                                break;
                            }
                            AHEWidgetNode parentWidget = aHEFlexBoxWidgetNode2.getParentWidget();
                            if (!(parentWidget instanceof AHEFlexBoxWidgetNode)) {
                                break;
                            } else {
                                aHEFlexBoxWidgetNode2 = (AHEFlexBoxWidgetNode) parentWidget;
                            }
                        }
                    }
                } else {
                    aHEFlexBoxWidgetNode2 = (AHEFlexBoxWidgetNode) iSurgeon2.surgeon$dispatch("679138109", new Object[]{this, aHEFlexBoxWidgetNode});
                }
                if (aHEFlexBoxWidgetNode2 == null) {
                    aHEFlexBoxWidgetNode2 = aHEFlexBoxWidgetNode;
                }
                childAt.preProcessCssPercentProp(aHEFlexBoxWidgetNode2.getOldWidthMeasureSpec(), aHEFlexBoxWidgetNode2.getOldHeightMeasureSpec(), true);
                if (childAt.getLayoutWidth() >= 0) {
                    int layoutWidth = childAt.getLayoutWidth();
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    iC = AHEWidgetNode.AHEMeasureSpec.c(InstrumentAPI.support(iSurgeon3, "1283398249") ? ((Integer) iSurgeon3.surgeon$dispatch("1283398249", new Object[]{this, childAt, Integer.valueOf(layoutWidth)})).intValue() : Math.max(layoutWidth, childAt.getMinWidth()), 1073741824);
                } else if (childAt.getLayoutWidth() == -1) {
                    iC = AHEWidgetNode.AHEMeasureSpec.c(Math.max(0, aHEFlexBoxWidgetNode2.getMeasuredWidth() - (childAt.getMarginRight() + (childAt.getMarginLeft() + (aHEFlexBoxWidgetNode2.getContainerPaddingRight() + aHEFlexBoxWidgetNode2.getContainerPaddingLeft())))), 1073741824);
                } else {
                    iC = (y(childAt.getFlexLeft()) && y(childAt.getFlexRight())) ? AHEWidgetNode.AHEMeasureSpec.c(Math.max(0, (((((aHEFlexBoxWidgetNode2.getMeasuredWidth() - childAt.getFlexLeft()) - childAt.getFlexRight()) - aHEFlexBoxWidgetNode2.getPaddingLeft()) - aHEFlexBoxWidgetNode2.getPaddingRight()) - childAt.getMarginLeft()) - childAt.getMarginRight()), 1073741824) : AHEWidgetNode.AHEMeasureSpec.c(8388607, 0);
                }
                if (childAt.getLayoutHeight() >= 0) {
                    int layoutHeight = childAt.getLayoutHeight();
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    iC2 = AHEWidgetNode.AHEMeasureSpec.c(InstrumentAPI.support(iSurgeon4, "-1616615948") ? ((Integer) iSurgeon4.surgeon$dispatch("-1616615948", new Object[]{this, childAt, Integer.valueOf(layoutHeight)})).intValue() : Math.max(layoutHeight, childAt.getMinHeight()), 1073741824);
                } else if (childAt.getLayoutHeight() == -1) {
                    iC2 = AHEWidgetNode.AHEMeasureSpec.c(Math.max(0, aHEFlexBoxWidgetNode2.getMeasuredHeight() - (childAt.getMarginBottom() + (childAt.getMarginTop() + (aHEFlexBoxWidgetNode2.getContainerPaddingBottom() + aHEFlexBoxWidgetNode2.getContainerPaddingTop())))), 1073741824);
                } else {
                    iC2 = (y(childAt.getFlexTop()) && y(childAt.getFlexBottom())) ? AHEWidgetNode.AHEMeasureSpec.c(Math.max(0, (((((aHEFlexBoxWidgetNode2.getMeasuredHeight() - childAt.getFlexTop()) - childAt.getFlexBottom()) - aHEFlexBoxWidgetNode2.getPaddingTop()) - aHEFlexBoxWidgetNode2.getPaddingBottom()) - childAt.getMarginTop()) - childAt.getMarginBottom()), 1073741824) : AHEWidgetNode.AHEMeasureSpec.c(8388607, 0);
                }
                childAt.measure(iC, iC2);
                f(childAt, 0);
            }
        }
    }

    public final int H(int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1812436448")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1812436448", new Object[]{this, Integer.valueOf(i10), Boolean.valueOf(z10)})).intValue();
        }
        if (i10 == 2 || i10 == 3) {
            return I(0, z10);
        }
        return 2;
    }

    public final int I(int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1869155596")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1869155596", new Object[]{this, Integer.valueOf(i10), Boolean.valueOf(z10)})).intValue();
        }
        if (z10) {
            if (i10 == 0) {
                return 1;
            }
            if (i10 == 1) {
                return 0;
            }
        }
        return i10;
    }

    public final int J(AHEWidgetNode aHEWidgetNode, int i10, boolean z10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "434964353")) {
            return ((Integer) iSurgeon.surgeon$dispatch("434964353", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Boolean.valueOf(z10), Integer.valueOf(i11)})).intValue();
        }
        if (aHEWidgetNode.getPositionType() != 0) {
            if (A(aHEWidgetNode, i10, z10)) {
                return l(aHEWidgetNode, i10, z10, i11);
            }
            if (z(aHEWidgetNode, i10, z10)) {
                return j(aHEWidgetNode, i10, z10, i11) * (-1);
            }
        }
        return 0;
    }

    public final void K(int i10, int i11, com.ahe.android.hybridengine.widget.flex.b bVar, int i12, int i13, boolean z10) {
        int iMax;
        int i14 = 2;
        int i15 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-352985338")) {
            iSurgeon.surgeon$dispatch("-352985338", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), bVar, Integer.valueOf(i12), Integer.valueOf(i13), Boolean.valueOf(z10)});
            return;
        }
        int i16 = bVar.f5769e;
        double d10 = bVar.f5774j;
        if (d10 <= 0.0d || i12 > i16) {
            return;
        }
        double d11 = ((double) (i16 - i12)) / d10;
        bVar.f5769e = i13;
        if (!z10) {
            bVar.f5770f = Integer.MIN_VALUE;
        }
        double d12 = 0.0d;
        boolean z11 = false;
        int i17 = 0;
        while (i15 < bVar.f5771g) {
            int i18 = bVar.f5777m + i15;
            AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode = this.f5780a;
            AHEWidgetNode flexItemAt = aHEFlexBoxWidgetNode.getFlexItemAt(i18);
            if (flexItemAt == null || flexItemAt.getVisibility() == i14) {
                i15 = i15;
                z11 = z11;
            } else {
                int flexDirection = aHEFlexBoxWidgetNode.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    boolean z12 = z11;
                    int measuredWidth = flexItemAt.getMeasuredWidth();
                    int measuredHeight = flexItemAt.getMeasuredHeight();
                    boolean[] zArr = this.f5781b;
                    if (zArr == null || zArr[i18] || flexItemAt.getFlexShrink() <= 0.0d) {
                        z11 = z12;
                    } else {
                        double flexShrink = ((double) measuredWidth) - (flexItemAt.getFlexShrink() * d11);
                        if (i15 == bVar.f5771g - 1) {
                            flexShrink += d12;
                            d12 = 0.0d;
                        }
                        int iRound = (int) Math.round(flexShrink);
                        if (iRound < flexItemAt.getMinWidth()) {
                            iRound = flexItemAt.getMinWidth();
                            this.f5781b[i18] = true;
                            bVar.f5774j -= flexItemAt.getFlexShrink();
                            z11 = true;
                        } else {
                            double d13 = (flexShrink - ((double) iRound)) + d12;
                            if (d13 > 1.0d) {
                                iRound++;
                                d13 -= 1.0d;
                            } else if (d13 < -1.0d) {
                                iRound--;
                                d13 += 1.0d;
                            }
                            d12 = d13;
                            z11 = z12;
                        }
                        flexItemAt.measure(AHEWidgetNode.AHEMeasureSpec.c(iRound, 1073741824), p(i11, bVar.f5775k, flexItemAt));
                        measuredWidth = flexItemAt.getMeasuredWidth();
                        measuredHeight = flexItemAt.getMeasuredHeight();
                    }
                    iMax = Math.max(i17, flexItemAt.getMarginBottom() + flexItemAt.getMarginTop() + measuredHeight);
                    bVar.f5769e = flexItemAt.getMarginRight() + flexItemAt.getMarginLeft() + measuredWidth + bVar.f5769e;
                } else {
                    int measuredHeight2 = flexItemAt.getMeasuredHeight();
                    int measuredWidth2 = flexItemAt.getMeasuredWidth();
                    boolean[] zArr2 = this.f5781b;
                    if (zArr2 == null || zArr2[i18] || flexItemAt.getFlexShrink() <= 0.0d) {
                        z11 = z11;
                    } else {
                        boolean z13 = z11;
                        double flexShrink2 = ((double) measuredHeight2) - (flexItemAt.getFlexShrink() * d11);
                        if (i15 == bVar.f5771g - 1) {
                            flexShrink2 += d12;
                            d12 = 0.0d;
                        }
                        double d14 = flexShrink2;
                        int iRound2 = (int) Math.round(d14);
                        if (iRound2 < flexItemAt.getMinHeight()) {
                            iRound2 = flexItemAt.getMinHeight();
                            this.f5781b[i18] = true;
                            bVar.f5774j -= flexItemAt.getFlexShrink();
                            z11 = true;
                        } else {
                            double d15 = (d14 - ((double) iRound2)) + d12;
                            if (d15 > 1.0d) {
                                iRound2++;
                                d15 -= 1.0d;
                            } else if (d15 < -1.0d) {
                                iRound2--;
                                d15 += 1.0d;
                            }
                            z11 = z13;
                            d12 = d15;
                        }
                        flexItemAt.measure(q(i10, bVar.f5775k, flexItemAt), AHEWidgetNode.AHEMeasureSpec.c(iRound2, 1073741824));
                        measuredWidth2 = flexItemAt.getMeasuredWidth();
                        measuredHeight2 = flexItemAt.getMeasuredHeight();
                    }
                    iMax = Math.max(i17, flexItemAt.getMarginRight() + flexItemAt.getMarginLeft() + measuredWidth2);
                    bVar.f5769e = flexItemAt.getMarginBottom() + flexItemAt.getMarginTop() + measuredHeight2 + bVar.f5769e;
                    i15 = i15;
                }
                bVar.f5770f = Math.max(bVar.f5770f, iMax);
                i17 = iMax;
            }
            i15++;
            i14 = 2;
        }
        if (!z11 || i16 == bVar.f5769e) {
            return;
        }
        K(i10, i11, bVar, i12, i13, true);
    }

    public final void L(int i10, int i11, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671068630")) {
            iSurgeon.surgeon$dispatch("-1671068630", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            aHEWidgetNode.measure(AHEWidgetNode.AHEMeasureSpec.c(aHEWidgetNode.getLayoutWidth() == -2 ? Math.max((i10 - aHEWidgetNode.getMarginLeft()) - aHEWidgetNode.getMarginRight(), aHEWidgetNode.getMinWidth()) : aHEWidgetNode.getLayoutWidth(), 1073741824), AHEWidgetNode.AHEMeasureSpec.c(aHEWidgetNode.getMeasuredHeight(), 1073741824));
        }
    }

    public final void M(int i10, int i11, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1445755644")) {
            iSurgeon.surgeon$dispatch("1445755644", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            aHEWidgetNode.measure(AHEWidgetNode.AHEMeasureSpec.c(aHEWidgetNode.getMeasuredWidth(), 1073741824), AHEWidgetNode.AHEMeasureSpec.c(aHEWidgetNode.getLayoutHeight() == -2 ? Math.max((i10 - aHEWidgetNode.getMarginTop()) - aHEWidgetNode.getMarginBottom(), aHEWidgetNode.getMinHeight()) : aHEWidgetNode.getLayoutHeight(), 1073741824));
        }
    }

    public final void N() {
        AHEWidgetNode flexItemAt;
        com.ahe.android.hybridengine.widget.flex.b next;
        List<Integer> listB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "876675738")) {
            iSurgeon.surgeon$dispatch("876675738", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1407173545")) {
            iSurgeon2.surgeon$dispatch("1407173545", new Object[]{this, 0});
            return;
        }
        AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode = this.f5780a;
        if (aHEFlexBoxWidgetNode.getFlexItemCount() <= 0) {
            return;
        }
        int flexDirection = aHEFlexBoxWidgetNode.getFlexDirection();
        if (aHEFlexBoxWidgetNode.getAlignItems() != 4 && aHEFlexBoxWidgetNode.getAlignContent() != 5) {
            Iterator<com.ahe.android.hybridengine.widget.flex.b> it = aHEFlexBoxWidgetNode.getFlexLinesInternal().iterator();
            while (it.hasNext() && (listB = (next = it.next()).b()) != null) {
                for (Integer num : listB) {
                    AHEWidgetNode flexItemAt2 = aHEFlexBoxWidgetNode.getFlexItemAt(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        M(next.f5770f, num.intValue(), flexItemAt2);
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(flexDirection, "Invalid flex direction: "));
                        }
                        L(next.f5770f, num.intValue(), flexItemAt2);
                    }
                }
            }
            return;
        }
        List<com.ahe.android.hybridengine.widget.flex.b> flexLinesInternal = aHEFlexBoxWidgetNode.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i10 = 0; i10 < size; i10++) {
            com.ahe.android.hybridengine.widget.flex.b bVar = flexLinesInternal.get(i10);
            int i11 = bVar.f5771g;
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = bVar.f5777m + i12;
                if (i12 < aHEFlexBoxWidgetNode.getFlexItemCount() && (flexItemAt = aHEFlexBoxWidgetNode.getFlexItemAt(i13)) != null && flexItemAt.getVisibility() != 2 && (flexItemAt.getLayoutHeight() == -2 || flexItemAt.getLayoutWidth() == -2)) {
                    if (flexDirection == 0 || flexDirection == 1) {
                        M(bVar.f5770f, i13, flexItemAt);
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(flexDirection, "Invalid flex direction: "));
                        }
                        L(bVar.f5770f, i13, flexItemAt);
                    }
                }
            }
        }
    }

    public final void a(ArrayList arrayList, com.ahe.android.hybridengine.widget.flex.b bVar, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "821866605")) {
            iSurgeon.surgeon$dispatch("821866605", new Object[]{this, arrayList, bVar, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        bVar.f5775k = i11;
        this.f5780a.onNewFlexLineAdded(bVar);
        arrayList.add(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0169  */
    public final int b(AHEWidgetNode aHEWidgetNode, AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode, boolean z10, int i10, boolean z11) {
        int alignSelf;
        int i11 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1564426656")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1564426656", new Object[]{this, aHEWidgetNode, aHEFlexBoxWidgetNode, Boolean.valueOf(z10), Integer.valueOf(i10), Boolean.valueOf(z11)})).intValue();
        }
        boolean zC = C(i10);
        int measuredWidth = zC ? aHEFlexBoxWidgetNode.getMeasuredWidth() : aHEFlexBoxWidgetNode.getMeasuredHeight();
        int measuredWidth2 = zC ? aHEWidgetNode.getMeasuredWidth() : aHEWidgetNode.getMeasuredHeight();
        if (A(aHEWidgetNode, i10, z10)) {
            return k(aHEWidgetNode, i10, z10) + l(aHEWidgetNode, i10, z10, measuredWidth);
        }
        if (z(aHEWidgetNode, i10, z10)) {
            return ((measuredWidth - measuredWidth2) - j(aHEWidgetNode, i10, z10, measuredWidth)) - i(aHEWidgetNode, i10, z10);
        }
        if (z11) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1721449933")) {
                return ((Integer) iSurgeon2.surgeon$dispatch("1721449933", new Object[]{this, aHEWidgetNode, aHEFlexBoxWidgetNode, Integer.valueOf(i10), Boolean.valueOf(z10)})).intValue();
            }
            int measuredWidth3 = aHEFlexBoxWidgetNode.getMeasuredWidth();
            int measuredHeight = aHEFlexBoxWidgetNode.getMeasuredHeight();
            int measuredWidth4 = aHEWidgetNode.getMeasuredWidth();
            int measuredHeight2 = aHEWidgetNode.getMeasuredHeight();
            if (!C(i10)) {
                measuredWidth3 = measuredHeight;
            }
            if (!C(i10)) {
                measuredWidth4 = measuredHeight2;
            }
            int justifyContent = aHEFlexBoxWidgetNode.getJustifyContent();
            if (justifyContent != 1) {
                return (justifyContent == 2 || justifyContent == 4 || justifyContent == 5) ? h(aHEWidgetNode, i10) + ((measuredWidth3 - (k(aHEWidgetNode, i10, z10) + (i(aHEWidgetNode, i10, z10) + measuredWidth4))) / 2) : h(aHEWidgetNode, i10);
            }
            return g(aHEWidgetNode, i10);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "502052072")) {
            return ((Integer) iSurgeon3.surgeon$dispatch("502052072", new Object[]{this, aHEWidgetNode, aHEFlexBoxWidgetNode, Integer.valueOf(i10), Boolean.valueOf(z10)})).intValue();
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1472376883")) {
            alignSelf = ((Integer) iSurgeon4.surgeon$dispatch("1472376883", new Object[]{this, aHEFlexBoxWidgetNode, aHEWidgetNode})).intValue();
        } else {
            alignSelf = aHEWidgetNode.getAlignSelf() != -1 ? aHEWidgetNode.getAlignSelf() : aHEFlexBoxWidgetNode.getAlignItems();
        }
        int measuredWidth5 = aHEFlexBoxWidgetNode.getMeasuredWidth();
        int measuredHeight3 = aHEFlexBoxWidgetNode.getMeasuredHeight();
        int measuredWidth6 = aHEWidgetNode.getMeasuredWidth();
        int measuredHeight4 = aHEWidgetNode.getMeasuredHeight();
        if (!C(i10)) {
            measuredWidth5 = measuredHeight3;
        }
        if (!C(i10)) {
            measuredWidth6 = measuredHeight4;
        }
        if (aHEFlexBoxWidgetNode.getFlexWrap() != 2) {
            i11 = alignSelf;
        } else if (alignSelf != 1) {
            if (alignSelf != 2) {
                i11 = 1;
            } else {
                i11 = alignSelf;
            }
        }
        if (i11 != 1) {
            return i11 != 2 ? h(aHEWidgetNode, i10) : h(aHEWidgetNode, i10) + ((measuredWidth5 - (k(aHEWidgetNode, i10, z10) + (i(aHEWidgetNode, i10, z10) + measuredWidth6))) / 2);
        }
        return (measuredWidth5 - measuredWidth6) - g(aHEWidgetNode, i10);
    }

    /* JADX WARN: Code duplicated, block: B:141:0x03dc  */
    public final void c(a aVar, int i10, int i11) {
        int containerPaddingStart;
        int containerPaddingEnd;
        char c10;
        int containerPaddingTop;
        int i12;
        int containerPaddingBottom;
        int i13;
        int i14;
        ArrayList arrayList;
        int layoutWidth;
        boolean z10;
        int childHeightMeasureSpec;
        int maxLine;
        boolean zBooleanValue;
        int i15;
        int measuredHeight;
        a aVar2 = aVar;
        int i16 = i10;
        int i17 = i11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-333625392")) {
            iSurgeon.surgeon$dispatch("-333625392", new Object[]{this, aVar2, Integer.valueOf(i16), Integer.valueOf(i17)});
            return;
        }
        AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode = this.f5780a;
        boolean zIsMainAxisDirectionHorizontal = aHEFlexBoxWidgetNode.isMainAxisDirectionHorizontal();
        aHEFlexBoxWidgetNode.setHasFlexProperty(false);
        int iA = AHEWidgetNode.AHEMeasureSpec.a(i16);
        int iB = AHEWidgetNode.AHEMeasureSpec.b(i16);
        ArrayList arrayList2 = new ArrayList();
        aVar2.f5783a = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        ISurgeon iSurgeon2 = $surgeonFlag;
        char c11 = 1;
        if (InstrumentAPI.support(iSurgeon2, "194346432")) {
            containerPaddingStart = ((Integer) iSurgeon2.surgeon$dispatch("194346432", new Object[]{this, Boolean.valueOf(zIsMainAxisDirectionHorizontal)})).intValue();
        } else {
            containerPaddingStart = zIsMainAxisDirectionHorizontal ? aHEFlexBoxWidgetNode.getContainerPaddingStart() : aHEFlexBoxWidgetNode.getContainerPaddingTop();
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1444175367")) {
            containerPaddingEnd = ((Integer) iSurgeon3.surgeon$dispatch("-1444175367", new Object[]{this, Boolean.valueOf(zIsMainAxisDirectionHorizontal)})).intValue();
        } else {
            containerPaddingEnd = zIsMainAxisDirectionHorizontal ? aHEFlexBoxWidgetNode.getContainerPaddingEnd() : aHEFlexBoxWidgetNode.getContainerPaddingBottom();
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-866493891")) {
            c10 = 0;
            containerPaddingTop = ((Integer) iSurgeon4.surgeon$dispatch("-866493891", new Object[]{this, Boolean.valueOf(zIsMainAxisDirectionHorizontal)})).intValue();
        } else {
            c10 = 0;
            containerPaddingTop = zIsMainAxisDirectionHorizontal ? aHEFlexBoxWidgetNode.getContainerPaddingTop() : aHEFlexBoxWidgetNode.getContainerPaddingStart();
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-121062108")) {
            Boolean boolValueOf = Boolean.valueOf(zIsMainAxisDirectionHorizontal);
            i12 = containerPaddingEnd;
            Object[] objArr = new Object[2];
            objArr[c10] = this;
            objArr[1] = boolValueOf;
            containerPaddingBottom = ((Integer) iSurgeon5.surgeon$dispatch("-121062108", objArr)).intValue();
        } else {
            i12 = containerPaddingEnd;
            containerPaddingBottom = zIsMainAxisDirectionHorizontal ? aHEFlexBoxWidgetNode.getContainerPaddingBottom() : aHEFlexBoxWidgetNode.getContainerPaddingEnd();
        }
        com.ahe.android.hybridengine.widget.flex.b bVar = new com.ahe.android.hybridengine.widget.flex.b();
        bVar.f5777m = 0;
        int i18 = containerPaddingStart + i12;
        bVar.f5769e = i18;
        int flexItemCount = aHEFlexBoxWidgetNode.getFlexItemCount();
        int i19 = containerPaddingBottom;
        int i20 = containerPaddingTop;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = Integer.MIN_VALUE;
        while (i22 < flexItemCount) {
            int i25 = iA;
            AHEWidgetNode flexItemAt = aHEFlexBoxWidgetNode.getFlexItemAt(i22);
            if (flexItemAt == null) {
                if (B(i22, flexItemCount, bVar)) {
                    a(arrayList2, bVar, i22, i23);
                }
                i13 = i18;
            } else {
                i13 = i18;
                if (flexItemAt.getVisibility() == 2) {
                    bVar.f5772h++;
                    bVar.f5771g++;
                    if (B(i22, flexItemCount, bVar)) {
                        a(arrayList2, bVar, i22, i23);
                    }
                } else {
                    if (flexItemAt.getPositionType() == 2) {
                        bVar.f5771g++;
                        if (B(i22, flexItemCount, bVar)) {
                            a(arrayList2, bVar, i22, i23);
                        }
                        arrayList3.add(flexItemAt);
                    } else {
                        if (C(aHEFlexBoxWidgetNode.getFlexDirection())) {
                            flexItemAt.preProcessCssPercentProp(i16, i17, false);
                        } else {
                            flexItemAt.preProcessCssPercentProp(i17, i16, false);
                        }
                        if (flexItemAt.getAlignSelf() == 4) {
                            bVar.a(i22);
                        }
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "2090110748")) {
                            Boolean boolValueOf2 = Boolean.valueOf(zIsMainAxisDirectionHorizontal);
                            i14 = i23;
                            arrayList = arrayList3;
                            Object[] objArr2 = new Object[3];
                            objArr2[0] = this;
                            objArr2[c11] = flexItemAt;
                            objArr2[2] = boolValueOf2;
                            layoutWidth = ((Integer) iSurgeon6.surgeon$dispatch("2090110748", objArr2)).intValue();
                        } else {
                            i14 = i23;
                            arrayList = arrayList3;
                            layoutWidth = zIsMainAxisDirectionHorizontal ? flexItemAt.getLayoutWidth() : flexItemAt.getLayoutHeight();
                            if (flexItemAt.isBasicNode() && layoutWidth == -2) {
                                layoutWidth = 0;
                            }
                        }
                        if (flexItemAt.getFlexBasis() != -1) {
                            layoutWidth = flexItemAt.getFlexBasis();
                        }
                        if (aHEFlexBoxWidgetNode.getFlexWrap() == 0 && flexItemAt.getFlexGrow() != 0.0d && bVar.e() == 0.0d && bVar.d() == 0.0d && B(i22, flexItemCount, bVar)) {
                            layoutWidth = Math.max(iB - bVar.f5769e, 0);
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        if (zIsMainAxisDirectionHorizontal) {
                            childHeightMeasureSpec = aHEFlexBoxWidgetNode.getChildWidthMeasureSpec(i16, s(flexItemAt, true) + u(flexItemAt, true) + i13, layoutWidth);
                            flexItemAt.measure(childHeightMeasureSpec, aHEFlexBoxWidgetNode.getChildHeightMeasureSpec(i17, r(flexItemAt, true) + t(flexItemAt, true) + i20 + i19 + i14, v(flexItemAt, true)));
                        } else {
                            int childWidthMeasureSpec = aHEFlexBoxWidgetNode.getChildWidthMeasureSpec(i17, r(flexItemAt, false) + t(flexItemAt, false) + i20 + i19 + i14, v(flexItemAt, false));
                            childHeightMeasureSpec = aHEFlexBoxWidgetNode.getChildHeightMeasureSpec(i16, s(flexItemAt, false) + u(flexItemAt, false) + i13, layoutWidth);
                            flexItemAt.measure(childWidthMeasureSpec, childHeightMeasureSpec);
                        }
                        f(flexItemAt, i22);
                        int iCombineMeasuredStates = AHEWidgetNode.combineMeasuredStates(i21, flexItemAt.getMeasuredState());
                        int i26 = bVar.f5769e;
                        int iS = s(flexItemAt, zIsMainAxisDirectionHorizontal) + u(flexItemAt, zIsMainAxisDirectionHorizontal) + x(flexItemAt, zIsMainAxisDirectionHorizontal);
                        int size = arrayList2.size();
                        ISurgeon iSurgeon7 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon7, "1291948887")) {
                            zBooleanValue = ((Boolean) iSurgeon7.surgeon$dispatch("1291948887", new Object[]{this, Integer.valueOf(i25), Integer.valueOf(iB), Integer.valueOf(i26), Integer.valueOf(iS), Integer.valueOf(size)})).booleanValue();
                        } else {
                            zBooleanValue = (aHEFlexBoxWidgetNode.getFlexWrap() == 0 || i25 == 0 || ((maxLine = aHEFlexBoxWidgetNode.getMaxLine()) != -1 && maxLine <= size + 1) || iB >= i26 + iS) ? false : true;
                        }
                        if (zBooleanValue) {
                            if (bVar.c() > 0) {
                                int i27 = i14;
                                a(arrayList2, bVar, i22 > 0 ? i22 - 1 : 0, i27);
                                i23 = i27 + bVar.f5770f;
                            } else {
                                i23 = i14;
                            }
                            if (zIsMainAxisDirectionHorizontal) {
                                if (flexItemAt.getLayoutHeight() == -1) {
                                    flexItemAt.measure(childHeightMeasureSpec, aHEFlexBoxWidgetNode.getChildHeightMeasureSpec(i17, flexItemAt.getMarginBottom() + flexItemAt.getMarginTop() + aHEFlexBoxWidgetNode.getContainerPaddingBottom() + aHEFlexBoxWidgetNode.getContainerPaddingTop() + i23, flexItemAt.getLayoutHeight()));
                                    f(flexItemAt, i22);
                                }
                            } else if (flexItemAt.getLayoutWidth() == -1) {
                                flexItemAt.measure(aHEFlexBoxWidgetNode.getChildWidthMeasureSpec(i17, flexItemAt.getMarginRight() + flexItemAt.getMarginLeft() + aHEFlexBoxWidgetNode.getContainerPaddingRight() + aHEFlexBoxWidgetNode.getContainerPaddingLeft() + i23, flexItemAt.getLayoutWidth()), childHeightMeasureSpec);
                                f(flexItemAt, i22);
                            }
                            bVar = new com.ahe.android.hybridengine.widget.flex.b();
                            bVar.f5771g = 1;
                            i18 = i13;
                            bVar.f5769e = i18;
                            bVar.f5777m = i22;
                            i15 = Integer.MIN_VALUE;
                        } else {
                            i18 = i13;
                            bVar.f5771g++;
                            i23 = i14;
                            i15 = i24;
                        }
                        bVar.f5769e = s(flexItemAt, zIsMainAxisDirectionHorizontal) + u(flexItemAt, zIsMainAxisDirectionHorizontal) + x(flexItemAt, zIsMainAxisDirectionHorizontal) + bVar.f5769e;
                        if (z10) {
                            bVar.f5773i = flexItemAt.getFlexGrow() + bVar.f5773i;
                            bVar.f5774j = flexItemAt.getFlexShrink() + bVar.f5774j;
                            bVar.f5778n |= flexItemAt.getFlexGrow() != 0.0d;
                            boolean z11 = bVar.f5779o | (flexItemAt.getFlexShrink() != 0.0d);
                            bVar.f5779o = z11;
                            if (bVar.f5778n || z11) {
                                aHEFlexBoxWidgetNode.setHasFlexProperty(true);
                            }
                        }
                        ISurgeon iSurgeon8 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon8, "-1331996970")) {
                            measuredHeight = ((Integer) iSurgeon8.surgeon$dispatch("-1331996970", new Object[]{this, flexItemAt, Boolean.valueOf(zIsMainAxisDirectionHorizontal)})).intValue();
                        } else {
                            measuredHeight = zIsMainAxisDirectionHorizontal ? flexItemAt.getMeasuredHeight() : flexItemAt.getMeasuredWidth();
                        }
                        int iMax = Math.max(i15, r(flexItemAt, zIsMainAxisDirectionHorizontal) + t(flexItemAt, zIsMainAxisDirectionHorizontal) + measuredHeight);
                        bVar.f5770f = Math.max(bVar.f5770f, iMax);
                        if (B(i22, flexItemCount, bVar)) {
                            a(arrayList2, bVar, i22, i23);
                            i23 += bVar.f5770f;
                        }
                        i24 = iMax;
                        i21 = iCombineMeasuredStates;
                        c11 = 1;
                    }
                    i22++;
                    aVar2 = aVar;
                    i16 = i10;
                    i17 = i11;
                    iA = i25;
                    arrayList3 = arrayList;
                }
            }
            arrayList = arrayList3;
            i18 = i13;
            i22++;
            aVar2 = aVar;
            i16 = i10;
            i17 = i11;
            iA = i25;
            arrayList3 = arrayList;
        }
        aVar2.f5784b = i21;
    }

    public final void d(a aVar, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1939864596")) {
            iSurgeon.surgeon$dispatch("1939864596", new Object[]{this, aVar, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            c(aVar, i10, i11);
        }
    }

    public final void e(a aVar, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-43148570")) {
            iSurgeon.surgeon$dispatch("-43148570", new Object[]{this, aVar, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            c(aVar, i11, i10);
        }
    }

    public final void f(AHEWidgetNode aHEWidgetNode, int i10) {
        boolean z10 = true;
        boolean z11 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-446201181")) {
            iSurgeon.surgeon$dispatch("-446201181", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10)});
            return;
        }
        int measuredWidth = aHEWidgetNode.getMeasuredWidth();
        int measuredHeight = aHEWidgetNode.getMeasuredHeight();
        if (measuredWidth < aHEWidgetNode.getMinWidth()) {
            measuredWidth = aHEWidgetNode.getMinWidth();
            z11 = true;
        }
        if (measuredHeight < aHEWidgetNode.getMinHeight()) {
            measuredHeight = aHEWidgetNode.getMinHeight();
        } else {
            z10 = z11;
        }
        if (z10) {
            aHEWidgetNode.measure(AHEWidgetNode.AHEMeasureSpec.c(measuredWidth, 1073741824), AHEWidgetNode.AHEMeasureSpec.c(measuredHeight, 1073741824));
        }
    }

    public final int g(AHEWidgetNode aHEWidgetNode, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-666858774")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-666858774", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10)})).intValue();
        }
        if (i10 == 0) {
            return aHEWidgetNode.getMarginRight();
        }
        if (i10 == 1) {
            return aHEWidgetNode.getMarginLeft();
        }
        if (i10 != 2) {
            return i10 != 3 ? aHEWidgetNode.getMarginRight() : aHEWidgetNode.getMarginTop();
        }
        return aHEWidgetNode.getMarginBottom();
    }

    public final int h(AHEWidgetNode aHEWidgetNode, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-622133949")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-622133949", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10)})).intValue();
        }
        if (i10 == 0) {
            return aHEWidgetNode.getMarginLeft();
        }
        if (i10 == 1) {
            return aHEWidgetNode.getMarginRight();
        }
        if (i10 != 2) {
            return i10 != 3 ? aHEWidgetNode.getMarginLeft() : aHEWidgetNode.getMarginBottom();
        }
        return aHEWidgetNode.getMarginTop();
    }

    public final int i(AHEWidgetNode aHEWidgetNode, int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1303641424")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1303641424", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Boolean.valueOf(z10)})).intValue();
        }
        if (C(i10)) {
            return z10 ? aHEWidgetNode.getMarginLeft() : aHEWidgetNode.getMarginRight();
        }
        return aHEWidgetNode.getMarginBottom();
    }

    public final int j(AHEWidgetNode aHEWidgetNode, int i10, boolean z10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-299422370")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-299422370", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Boolean.valueOf(z10), Integer.valueOf(i11)})).intValue();
        }
        if (C(i10)) {
            if (z10) {
                if (y(aHEWidgetNode.getFlexLeft())) {
                    return aHEWidgetNode.getFlexLeft();
                }
            } else if (y(aHEWidgetNode.getFlexRight())) {
                return aHEWidgetNode.getFlexRight();
            }
        } else if (y(aHEWidgetNode.getFlexBottom())) {
            return aHEWidgetNode.getFlexBottom();
        }
        return 0;
    }

    public final int k(AHEWidgetNode aHEWidgetNode, int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1315656169")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1315656169", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Boolean.valueOf(z10)})).intValue();
        }
        if (C(i10)) {
            return z10 ? aHEWidgetNode.getMarginRight() : aHEWidgetNode.getMarginLeft();
        }
        return aHEWidgetNode.getMarginTop();
    }

    public final int l(AHEWidgetNode aHEWidgetNode, int i10, boolean z10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-828181705")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-828181705", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Boolean.valueOf(z10), Integer.valueOf(i11)})).intValue();
        }
        if (C(i10)) {
            if (z10) {
                if (y(aHEWidgetNode.getFlexRight())) {
                    return aHEWidgetNode.getFlexRight();
                }
            } else if (y(aHEWidgetNode.getFlexLeft())) {
                return aHEWidgetNode.getFlexLeft();
            }
        } else if (y(aHEWidgetNode.getFlexTop())) {
            return aHEWidgetNode.getFlexTop();
        }
        return 0;
    }

    public final List m(int i10, int i11, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-978307438")) {
            return (List) iSurgeon.surgeon$dispatch("-978307438", new Object[]{this, list, Integer.valueOf(i10), Integer.valueOf(i11)});
        }
        int i12 = (i10 - i11) / 2;
        ArrayList arrayList = new ArrayList();
        com.ahe.android.hybridengine.widget.flex.b bVar = new com.ahe.android.hybridengine.widget.flex.b();
        bVar.f5770f = i12;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            if (i13 == 0) {
                arrayList.add(bVar);
            }
            arrayList.add((com.ahe.android.hybridengine.widget.flex.b) list.get(i13));
            if (i13 == list.size() - 1) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    public final void n(int i10, int i11, int i12) {
        int iA;
        int iB;
        int i13 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1476101998")) {
            iSurgeon.surgeon$dispatch("1476101998", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            return;
        }
        AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode = this.f5780a;
        int flexDirection = aHEFlexBoxWidgetNode.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            iA = AHEWidgetNode.AHEMeasureSpec.a(i11);
            iB = AHEWidgetNode.AHEMeasureSpec.b(i11);
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(flexDirection, "Invalid flex direction: "));
            }
            iA = AHEWidgetNode.AHEMeasureSpec.a(i10);
            iB = AHEWidgetNode.AHEMeasureSpec.b(i10);
        }
        List<com.ahe.android.hybridengine.widget.flex.b> flexLinesInternal = aHEFlexBoxWidgetNode.getFlexLinesInternal();
        if (iA == 1073741824) {
            int sumOfCrossSize = aHEFlexBoxWidgetNode.getSumOfCrossSize() + i12;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f5770f = iB - i12;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = aHEFlexBoxWidgetNode.getAlignContent();
                if (alignContent == 1) {
                    com.ahe.android.hybridengine.widget.flex.b bVar = new com.ahe.android.hybridengine.widget.flex.b();
                    bVar.f5770f = iB - sumOfCrossSize;
                    flexLinesInternal.add(0, bVar);
                    return;
                }
                if (alignContent == 2) {
                    aHEFlexBoxWidgetNode.setFlexLines(m(iB, sumOfCrossSize, flexLinesInternal));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= iB) {
                        return;
                    }
                    float size = (iB - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size2 = flexLinesInternal.size();
                    float f10 = 0.0f;
                    while (i13 < size2) {
                        arrayList.add(flexLinesInternal.get(i13));
                        if (i13 != flexLinesInternal.size() - 1) {
                            com.ahe.android.hybridengine.widget.flex.b bVar2 = new com.ahe.android.hybridengine.widget.flex.b();
                            if (i13 == flexLinesInternal.size() - 2) {
                                bVar2.f5770f = Math.round(f10 + size);
                                f10 = 0.0f;
                            } else {
                                bVar2.f5770f = Math.round(size);
                            }
                            int i14 = bVar2.f5770f;
                            float f11 = (size - i14) + f10;
                            if (f11 > 1.0f) {
                                bVar2.f5770f = i14 + 1;
                                f11 -= 1.0f;
                            } else if (f11 < -1.0f) {
                                bVar2.f5770f = i14 - 1;
                                f11 += 1.0f;
                            }
                            f10 = f11;
                            arrayList.add(bVar2);
                        }
                        i13++;
                    }
                    aHEFlexBoxWidgetNode.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= iB) {
                        aHEFlexBoxWidgetNode.setFlexLines(m(iB, sumOfCrossSize, flexLinesInternal));
                        return;
                    }
                    int size3 = (iB - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    com.ahe.android.hybridengine.widget.flex.b bVar3 = new com.ahe.android.hybridengine.widget.flex.b();
                    bVar3.f5770f = size3;
                    for (com.ahe.android.hybridengine.widget.flex.b bVar4 : flexLinesInternal) {
                        arrayList2.add(bVar3);
                        arrayList2.add(bVar4);
                        arrayList2.add(bVar3);
                    }
                    aHEFlexBoxWidgetNode.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < iB) {
                    float size4 = (iB - sumOfCrossSize) / flexLinesInternal.size();
                    int size5 = flexLinesInternal.size();
                    float f12 = 0.0f;
                    while (i13 < size5) {
                        com.ahe.android.hybridengine.widget.flex.b bVar5 = flexLinesInternal.get(i13);
                        float f13 = bVar5.f5770f + size4;
                        if (i13 == flexLinesInternal.size() - 1) {
                            f13 += f12;
                            f12 = 0.0f;
                        }
                        int iRound = Math.round(f13);
                        float f14 = (f13 - iRound) + f12;
                        if (f14 > 1.0f) {
                            iRound++;
                            f14 -= 1.0f;
                        } else if (f14 < -1.0f) {
                            iRound--;
                            f14 += 1.0f;
                        }
                        f12 = f14;
                        bVar5.f5770f = iRound;
                        i13++;
                    }
                }
            }
        }
    }

    public final void o(int i10, int i11) {
        int iB;
        int containerPaddingLeft;
        int containerPaddingRight;
        int i12;
        int i13;
        int i14;
        int iMax;
        c cVar = this;
        char c10 = 3;
        int i15 = 2;
        char c11 = 0;
        char c12 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744961018")) {
            iSurgeon.surgeon$dispatch("1744961018", new Object[]{cVar, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1740753847")) {
            iSurgeon2.surgeon$dispatch("-1740753847", new Object[]{cVar, Integer.valueOf(i10), Integer.valueOf(i11), 0});
            return;
        }
        AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode = cVar.f5780a;
        int flexItemCount = aHEFlexBoxWidgetNode.getFlexItemCount();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-731292003")) {
            iSurgeon3.surgeon$dispatch("-731292003", new Object[]{cVar, Integer.valueOf(flexItemCount)});
        } else if (aHEFlexBoxWidgetNode.hasFlexProperty()) {
            boolean[] zArr = cVar.f5781b;
            if (zArr == null) {
                cVar.f5781b = new boolean[Math.max(flexItemCount, 10)];
            } else if (zArr.length < flexItemCount) {
                cVar.f5781b = new boolean[Math.max(zArr.length * 2, flexItemCount)];
            } else {
                Arrays.fill(zArr, false);
            }
        } else {
            cVar.f5781b = null;
        }
        if (aHEFlexBoxWidgetNode.getFlexItemCount() <= 0) {
            return;
        }
        int flexDirection = aHEFlexBoxWidgetNode.getFlexDirection();
        int flexDirection2 = aHEFlexBoxWidgetNode.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int iA = AHEWidgetNode.AHEMeasureSpec.a(i10);
            iB = AHEWidgetNode.AHEMeasureSpec.b(i10);
            int largestMainSize = aHEFlexBoxWidgetNode.getLargestMainSize();
            if (iA != 1073741824) {
                iB = Math.min(largestMainSize, iB);
            }
            containerPaddingLeft = aHEFlexBoxWidgetNode.getContainerPaddingLeft();
            containerPaddingRight = aHEFlexBoxWidgetNode.getContainerPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(flexDirection, "Invalid flex direction: "));
            }
            int iA2 = AHEWidgetNode.AHEMeasureSpec.a(i11);
            iB = AHEWidgetNode.AHEMeasureSpec.b(i11);
            if (iA2 != 1073741824) {
                iB = aHEFlexBoxWidgetNode.getLargestMainSize();
            }
            containerPaddingLeft = aHEFlexBoxWidgetNode.getContainerPaddingTop();
            containerPaddingRight = aHEFlexBoxWidgetNode.getContainerPaddingBottom();
        }
        int i16 = iB;
        int i17 = containerPaddingRight + containerPaddingLeft;
        List<com.ahe.android.hybridengine.widget.flex.b> flexLinesInternal = aHEFlexBoxWidgetNode.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        int i18 = 0;
        while (i18 < size) {
            com.ahe.android.hybridengine.widget.flex.b bVar = flexLinesInternal.get(i18);
            int i19 = bVar.f5769e;
            if (i19 >= i16 || !bVar.f5778n) {
                i12 = i18;
                i13 = i17;
                flexLinesInternal = flexLinesInternal;
                if (i19 > i16 && bVar.f5779o) {
                    cVar.K(i10, i11, bVar, i16, i13, false);
                }
            } else {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "844676887")) {
                    Integer numValueOf = Integer.valueOf(i10);
                    Integer numValueOf2 = Integer.valueOf(i11);
                    Integer numValueOf3 = Integer.valueOf(i16);
                    Integer numValueOf4 = Integer.valueOf(i17);
                    Object[] objArr = new Object[7];
                    objArr[c11] = cVar;
                    objArr[c12] = numValueOf;
                    objArr[i15] = numValueOf2;
                    objArr[c10] = bVar;
                    objArr[4] = numValueOf3;
                    objArr[5] = numValueOf4;
                    objArr[6] = Boolean.FALSE;
                    iSurgeon4.surgeon$dispatch("844676887", objArr);
                } else {
                    double d10 = bVar.f5773i;
                    if (d10 > 0.0d && i16 >= (i14 = bVar.f5769e)) {
                        double d11 = ((double) (i16 - i14)) / d10;
                        bVar.f5769e = i17;
                        bVar.f5770f = Integer.MIN_VALUE;
                        double d12 = 0.0d;
                        int i20 = 0;
                        int i21 = 0;
                        while (i20 < bVar.f5771g) {
                            int i22 = bVar.f5777m + i20;
                            AHEWidgetNode flexItemAt = aHEFlexBoxWidgetNode.getFlexItemAt(i22);
                            int i23 = i18;
                            if (flexItemAt == null || flexItemAt.getVisibility() == i15) {
                                i17 = i17;
                            } else {
                                int flexDirection3 = aHEFlexBoxWidgetNode.getFlexDirection();
                                if (flexDirection3 == 0 || flexDirection3 == 1) {
                                    int measuredWidth = flexItemAt.getMeasuredWidth();
                                    int measuredHeight = flexItemAt.getMeasuredHeight();
                                    boolean[] zArr2 = cVar.f5781b;
                                    if (zArr2 != null && !zArr2[i22] && flexItemAt.getFlexGrow() > 0.0d) {
                                        double flexGrow = (flexItemAt.getFlexGrow() * d11) + ((double) measuredWidth);
                                        if (i20 == bVar.f5771g - 1) {
                                            flexGrow += d12;
                                            d12 = 0.0d;
                                        }
                                        int iRound = (int) Math.round(flexGrow);
                                        double d13 = (flexGrow - ((double) iRound)) + d12;
                                        if (d13 > 1.0d) {
                                            iRound++;
                                            d13 -= 1.0d;
                                        } else if (d13 < -1.0d) {
                                            iRound--;
                                            d13 += 1.0d;
                                        }
                                        d12 = d13;
                                        flexItemAt.measure(AHEWidgetNode.AHEMeasureSpec.c(iRound, 1073741824), cVar.p(i11, bVar.f5775k, flexItemAt));
                                        measuredWidth = flexItemAt.getMeasuredWidth();
                                        measuredHeight = flexItemAt.getMeasuredHeight();
                                    }
                                    iMax = Math.max(i21, flexItemAt.getMarginBottom() + flexItemAt.getMarginTop() + measuredHeight);
                                    bVar.f5769e = flexItemAt.getMarginRight() + flexItemAt.getMarginLeft() + measuredWidth + bVar.f5769e;
                                } else {
                                    int measuredHeight2 = flexItemAt.getMeasuredHeight();
                                    int measuredWidth2 = flexItemAt.getMeasuredWidth();
                                    boolean[] zArr3 = cVar.f5781b;
                                    if (zArr3 != null && !zArr3[i22] && flexItemAt.getFlexGrow() > 0.0d) {
                                        double flexGrow2 = (flexItemAt.getFlexGrow() * d11) + ((double) measuredHeight2);
                                        if (i20 == bVar.f5771g - 1) {
                                            flexGrow2 += d12;
                                            d12 = 0.0d;
                                        }
                                        int iRound2 = (int) Math.round(flexGrow2);
                                        double d14 = (flexGrow2 - ((double) iRound2)) + d12;
                                        if (d14 > 1.0d) {
                                            iRound2++;
                                            d14 -= 1.0d;
                                        } else if (d14 < -1.0d) {
                                            iRound2--;
                                            d14 += 1.0d;
                                        }
                                        d12 = d14;
                                        flexItemAt.measure(cVar.q(i10, bVar.f5775k, flexItemAt), AHEWidgetNode.AHEMeasureSpec.c(iRound2, 1073741824));
                                        measuredWidth2 = flexItemAt.getMeasuredWidth();
                                        measuredHeight2 = flexItemAt.getMeasuredHeight();
                                    }
                                    iMax = Math.max(i21, flexItemAt.getMarginRight() + flexItemAt.getMarginLeft() + measuredWidth2);
                                    bVar.f5769e = flexItemAt.getMarginBottom() + flexItemAt.getMarginTop() + measuredHeight2 + bVar.f5769e;
                                }
                                i21 = iMax;
                                bVar.f5770f = Math.max(bVar.f5770f, i21);
                            }
                            i20++;
                            i18 = i23;
                            i17 = i17;
                            i15 = 2;
                        }
                        i12 = i18;
                        i13 = i17;
                    }
                }
                i12 = i18;
                i13 = i17;
            }
            i18 = i12 + 1;
            cVar = this;
            flexLinesInternal = flexLinesInternal;
            i17 = i13;
            c10 = 3;
            i15 = 2;
            c11 = 0;
            c12 = 1;
        }
    }

    public final int p(int i10, int i11, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1783940635")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1783940635", new Object[]{this, Integer.valueOf(i10), aHEWidgetNode, Integer.valueOf(i11)})).intValue();
        }
        AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode = this.f5780a;
        int childHeightMeasureSpec = aHEFlexBoxWidgetNode.getChildHeightMeasureSpec(i10, aHEWidgetNode.getMarginBottom() + aHEWidgetNode.getMarginTop() + aHEFlexBoxWidgetNode.getContainerPaddingBottom() + aHEFlexBoxWidgetNode.getContainerPaddingTop() + i11, aHEWidgetNode.getLayoutHeight());
        return AHEWidgetNode.AHEMeasureSpec.b(childHeightMeasureSpec) < aHEWidgetNode.getMinHeight() ? AHEWidgetNode.AHEMeasureSpec.c(aHEWidgetNode.getMinHeight(), AHEWidgetNode.AHEMeasureSpec.a(childHeightMeasureSpec)) : childHeightMeasureSpec;
    }

    public final int q(int i10, int i11, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "639066902")) {
            return ((Integer) iSurgeon.surgeon$dispatch("639066902", new Object[]{this, Integer.valueOf(i10), aHEWidgetNode, Integer.valueOf(i11)})).intValue();
        }
        AHEFlexBoxWidgetNode aHEFlexBoxWidgetNode = this.f5780a;
        int childWidthMeasureSpec = aHEFlexBoxWidgetNode.getChildWidthMeasureSpec(i10, aHEWidgetNode.getMarginRight() + aHEWidgetNode.getMarginLeft() + aHEFlexBoxWidgetNode.getContainerPaddingRight() + aHEFlexBoxWidgetNode.getContainerPaddingLeft() + i11, aHEWidgetNode.getLayoutWidth());
        return AHEWidgetNode.AHEMeasureSpec.b(childWidthMeasureSpec) < aHEWidgetNode.getMinWidth() ? AHEWidgetNode.AHEMeasureSpec.c(aHEWidgetNode.getMinWidth(), AHEWidgetNode.AHEMeasureSpec.a(childWidthMeasureSpec)) : childWidthMeasureSpec;
    }

    public final int r(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1421725795")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1421725795", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)})).intValue();
        }
        return z10 ? aHEWidgetNode.getMarginBottom() : aHEWidgetNode.getMarginRight();
    }

    public final int s(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1553742896")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1553742896", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)})).intValue();
        }
        return z10 ? aHEWidgetNode.getMarginRight() : aHEWidgetNode.getMarginBottom();
    }

    public final int t(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716582122")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1716582122", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)})).intValue();
        }
        return z10 ? aHEWidgetNode.getMarginTop() : aHEWidgetNode.getMarginLeft();
    }

    public final int u(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "39233737")) {
            return ((Integer) iSurgeon.surgeon$dispatch("39233737", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)})).intValue();
        }
        return z10 ? aHEWidgetNode.getMarginLeft() : aHEWidgetNode.getMarginTop();
    }

    public final int v(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "869260023")) {
            return ((Integer) iSurgeon.surgeon$dispatch("869260023", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)})).intValue();
        }
        int layoutHeight = z10 ? aHEWidgetNode.getLayoutHeight() : aHEWidgetNode.getLayoutWidth();
        if (aHEWidgetNode.isBasicNode() && layoutHeight == -2) {
            return 0;
        }
        return layoutHeight;
    }

    public final void w(AHEWidgetNode aHEWidgetNode, b bVar, int i10, boolean z10, int i11, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-919302425")) {
            iSurgeon.surgeon$dispatch("-919302425", new Object[]{this, aHEWidgetNode, bVar, Integer.valueOf(i10), Boolean.valueOf(z10), Integer.valueOf(i11), Integer.valueOf(i12)});
            return;
        }
        bVar.a();
        if (aHEWidgetNode.getPositionType() != 1) {
            return;
        }
        if (y(aHEWidgetNode.getFlexLeft()) || y(aHEWidgetNode.getFlexTop()) || y(aHEWidgetNode.getFlexRight()) || y(aHEWidgetNode.getFlexBottom())) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-342228494")) {
                iSurgeon2.surgeon$dispatch("-342228494", new Object[]{this, aHEWidgetNode, bVar, Integer.valueOf(i10), Boolean.valueOf(z10), Integer.valueOf(i11), Integer.valueOf(i12)});
                return;
            }
            int I = I(i10, z10);
            int iH = H(I, z10);
            int iJ = J(aHEWidgetNode, I, z10, C(i10) ? i11 : i12);
            int iJ2 = J(aHEWidgetNode, iH, z10, C(i10) ? i11 : i12);
            if (z10 && C(I)) {
                iJ = -iJ;
            }
            if (C(I)) {
                bVar.f5785a = iJ;
                bVar.f5786b = iJ2;
            } else {
                bVar.f5785a = iJ2;
                bVar.f5786b = iJ;
            }
        }
    }

    public final int x(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1049271133")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1049271133", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)})).intValue();
        }
        return z10 ? aHEWidgetNode.getMeasuredWidth() : aHEWidgetNode.getMeasuredHeight();
    }

    public final boolean y(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-42170711")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-42170711", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        return i10 != Integer.MIN_VALUE;
    }

    public final boolean z(AHEWidgetNode aHEWidgetNode, int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-960875312")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-960875312", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Boolean.valueOf(z10)})).booleanValue();
        }
        return !C(i10) ? aHEWidgetNode.getFlexBottom() == Integer.MIN_VALUE : !z10 ? aHEWidgetNode.getFlexRight() != Integer.MIN_VALUE : aHEWidgetNode.getFlexLeft() != Integer.MIN_VALUE;
    }
}
