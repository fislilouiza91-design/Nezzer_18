package com.ahe.android.hybridengine;

import android.text.TextUtils;
import android.view.View;
import com.ahe.android.hybridengine.widget.AHEFrameLayoutWidgetNode;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHETemplateWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:71:0x0156  */
    public final void a(AHEWidgetNode aHEWidgetNode, int i10, int i11, int i12, int i13, AHEWidgetNode aHEWidgetNode2, boolean z10, boolean z11, boolean z12, int i14, float f10) {
        boolean z13;
        boolean z14;
        int left;
        int top;
        int i15;
        int i16;
        int i17;
        AHEWidgetNode aHEWidgetNode3;
        int i18;
        int i19;
        float f11;
        boolean zBooleanValue;
        int i20 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-707937877")) {
            iSurgeon.surgeon$dispatch("-707937877", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), aHEWidgetNode2, Boolean.valueOf(z10), Boolean.valueOf(z11), Boolean.valueOf(z12), Integer.valueOf(i14), Float.valueOf(f10)});
            return;
        }
        AHEWidgetNode aHEWidgetNode4 = null;
        if (aHEWidgetNode == null || aHEWidgetNode.getVisibility() != 0) {
            aHEWidgetNode.setReferenceNode(null);
            return;
        }
        boolean zHasCornerRadius = aHEWidgetNode.hasCornerRadius();
        int accessibility = aHEWidgetNode.getAccessibility();
        boolean zHasAccessibilityOn = aHEWidgetNode.hasAccessibilityOn();
        boolean z15 = aHEWidgetNode.getChildrenCount() > 0;
        if (!z12 && z15) {
            z13 = zHasCornerRadius || ((AHELayout) aHEWidgetNode).isDisableFlatten() || ((aHEWidgetNode instanceof AHETemplateWidgetNode) && ((AHETemplateWidgetNode) aHEWidgetNode).isSticky());
            if (!z13) {
                int measuredWidth = aHEWidgetNode.getMeasuredWidth();
                int measuredHeight = aHEWidgetNode.getMeasuredHeight();
                for (AHEWidgetNode aHEWidgetNode5 : aHEWidgetNode.getChildren()) {
                    if (aHEWidgetNode5.getLeft() < 0 || aHEWidgetNode5.getTop() < 0 || aHEWidgetNode5.getMeasuredWidth() + aHEWidgetNode5.getLeft() > measuredWidth || aHEWidgetNode5.getMeasuredHeight() + aHEWidgetNode5.getTop() > measuredHeight) {
                        z13 = true;
                        break;
                    }
                }
            }
        } else {
            z13 = z12;
        }
        if (!z15 || z13) {
            z14 = true;
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1531328551")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1531328551", new Object[]{this, Boolean.valueOf(zHasAccessibilityOn)})).booleanValue();
            } else if (m4.a.t()) {
                zBooleanValue = m4.a.x() && zHasAccessibilityOn;
            } else {
                zBooleanValue = zHasAccessibilityOn;
            }
            if (zBooleanValue || aHEWidgetNode.getBackGroundColor() != 0 || !TextUtils.isEmpty(aHEWidgetNode.getNodeBackgroundImageUrl()) || ((aHEWidgetNode.getBorderWidth() > 0 && aHEWidgetNode.getBorderColor() != 0) || ((aHEWidgetNode.getEventHandlersExprNode() != null && aHEWidgetNode.getEventHandlersExprNode().size() > 0) || aHEWidgetNode.getBackgroundGradient() != null))) {
                z14 = true;
            } else {
                z14 = false;
            }
        }
        if (z14) {
            int left2 = aHEWidgetNode.getLeft() + i10;
            int top2 = aHEWidgetNode.getTop() + i11;
            int measuredWidth2 = aHEWidgetNode.getMeasuredWidth() + left2;
            int measuredHeight2 = aHEWidgetNode.getMeasuredHeight() + top2;
            AHEWidgetNode aHEWidgetNode6 = (AHEWidgetNode) aHEWidgetNode.shallowClone(aHEWidgetNode.getAHERuntimeContext(), false);
            aHEWidgetNode.setReferenceNode(aHEWidgetNode6);
            aHEWidgetNode6.setReferenceNode(aHEWidgetNode);
            aHEWidgetNode6.setLeft(left2);
            aHEWidgetNode6.setTop(top2);
            aHEWidgetNode6.setRight(measuredWidth2);
            aHEWidgetNode6.setBottom(measuredHeight2);
            i15 = measuredWidth2;
            i16 = measuredHeight2;
            top = top2;
            left = left2;
            aHEWidgetNode4 = aHEWidgetNode6;
        } else {
            left = aHEWidgetNode.getLeft() + i10;
            top = aHEWidgetNode.getTop() + i11;
            int measuredWidth3 = aHEWidgetNode.getMeasuredWidth() + left;
            int measuredHeight3 = aHEWidgetNode.getMeasuredHeight() + top;
            aHEWidgetNode.setReferenceNode(null);
            i15 = measuredWidth3;
            i16 = measuredHeight3;
        }
        int enabled = i14 & aHEWidgetNode.getEnabled();
        float alpha = aHEWidgetNode.getAlpha() * f10;
        if (z14) {
            aHEWidgetNode4.setFlatten(true);
            aHEWidgetNode2.addChild(aHEWidgetNode4, false);
            aHEWidgetNode4.setEnabled(enabled);
            aHEWidgetNode4.setAlpha(alpha);
            if (z10) {
                aHEWidgetNode4.setAccessibility(2);
            } else if (z11 && accessibility == -1) {
                i17 = 3;
                aHEWidgetNode4.setAccessibility(3);
            }
            i17 = 3;
        } else {
            i17 = 3;
        }
        boolean z16 = (accessibility == 2 || zHasAccessibilityOn) ? true : z10;
        boolean z17 = accessibility == i17 ? true : z11;
        if (z17) {
            aHEWidgetNode2.queryRootWidgetNode().setAccessibility(i17);
        }
        if (z13) {
            aHEWidgetNode3 = aHEWidgetNode4;
            i18 = 0;
            i19 = 0;
            f11 = 1.0f;
        } else {
            aHEWidgetNode3 = aHEWidgetNode2;
            i18 = left;
            i19 = top;
            f11 = alpha;
        }
        if (z15) {
            boolean zIsDisableDarkMode = aHEWidgetNode.isDisableDarkMode();
            while (i20 < aHEWidgetNode.getChildrenCount()) {
                AHEWidgetNode childAt = aHEWidgetNode.getChildAt(i20);
                if (zIsDisableDarkMode) {
                    childAt.setDisableDarkMode(true);
                }
                int i21 = enabled;
                a(childAt, i18, i19, i15, i16, aHEWidgetNode3, z16, z17, z12, i21, f11);
                i20++;
                enabled = i21;
            }
        }
    }

    public final AHEFrameLayoutWidgetNode b(AHEWidgetNode aHEWidgetNode, AHERuntimeContext aHERuntimeContext, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "447794707")) {
            return (AHEFrameLayoutWidgetNode) iSurgeon.surgeon$dispatch("447794707", new Object[]{this, aHEWidgetNode, aHERuntimeContext, Boolean.valueOf(z10)});
        }
        AHEFrameLayoutWidgetNode aHEFrameLayoutWidgetNode = null;
        if (aHEWidgetNode == null) {
            return null;
        }
        try {
            AHEFrameLayoutWidgetNode aHEFrameLayoutWidgetNode2 = new AHEFrameLayoutWidgetNode();
            try {
                aHEFrameLayoutWidgetNode2.setFlatten(true);
                aHEFrameLayoutWidgetNode2.setReferenceNode(aHEFrameLayoutWidgetNode2);
                aHEFrameLayoutWidgetNode2.setAHERuntimeContext(aHERuntimeContext.b(aHEFrameLayoutWidgetNode2));
                if (aHEWidgetNode.getVisibility() != 0) {
                    aHEFrameLayoutWidgetNode2.setMeasuredDimension(0, 0);
                    return aHEFrameLayoutWidgetNode2;
                }
                aHEFrameLayoutWidgetNode2.setLayoutWidth(aHEWidgetNode.getLayoutWidth());
                aHEFrameLayoutWidgetNode2.setLayoutHeight(aHEWidgetNode.getLayoutHeight());
                aHEFrameLayoutWidgetNode2.setMeasuredDimension(aHEWidgetNode.getMeasuredWidthAndState(), aHEWidgetNode.getMeasuredHeightAndState());
                aHEFrameLayoutWidgetNode2.setStatFlag(256);
                a(aHEWidgetNode, 0, 0, aHEWidgetNode.getMeasuredWidth(), aHEWidgetNode.getMeasuredHeight(), aHEFrameLayoutWidgetNode2, false, false, z10, 1, 1.0f);
                return aHEFrameLayoutWidgetNode2;
            } catch (Exception e10) {
                e = e10;
                aHEFrameLayoutWidgetNode = aHEFrameLayoutWidgetNode2;
                if (AHEngine.y()) {
                    e.printStackTrace();
                }
                if (aHERuntimeContext != 0 && aHERuntimeContext.f() != null && aHERuntimeContext.f().f5156c != null) {
                    h.a aVar = new h.a("Pipeline_Detail", "Pipeline_Detail_PerformFlatten", 80004);
                    aVar.f5163e = "AHELayoutManager#performFlatten " + n4.a.a(e);
                    aHERuntimeContext.f().f5156c.add(aVar);
                }
                return aHEFrameLayoutWidgetNode;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final void c(AHEWidgetNode aHEWidgetNode, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1265516402")) {
            iSurgeon.surgeon$dispatch("-1265516402", new Object[]{this, aHEWidgetNode, aHERuntimeContext});
            return;
        }
        if (aHEWidgetNode == null) {
            return;
        }
        try {
            if (aHEWidgetNode.getVisibility() == 0) {
                aHEWidgetNode.layout(0, 0, aHEWidgetNode.getMeasuredWidth(), aHEWidgetNode.getMeasuredHeight());
            }
        } catch (Exception e10) {
            if (AHEngine.y()) {
                e10.printStackTrace();
            }
            if (aHERuntimeContext == null || aHERuntimeContext.f() == null || aHERuntimeContext.f().f5156c == null) {
                return;
            }
            h.a aVar = new h.a("Pipeline_Detail", "Pipeline_Detail_PerformLayout", 80003);
            aVar.f5163e = "AHELayoutManager#performLayout " + n4.a.a(e10);
            aHERuntimeContext.f().f5156c.add(aVar);
        }
    }

    public final void d(AHEWidgetNode aHEWidgetNode, int i10, int i11, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1779057964")) {
            iSurgeon.surgeon$dispatch("-1779057964", new Object[]{this, aHEWidgetNode, Integer.valueOf(i10), Integer.valueOf(i11), aHERuntimeContext});
            return;
        }
        if (aHEWidgetNode != null) {
            try {
                if (aHEWidgetNode instanceof AHELayout) {
                    if (e(i10)) {
                        i10 = o6.d.f();
                    }
                    if (e(i11)) {
                        i11 = o6.d.e();
                    }
                    int childMeasureSpec = AHELayout.getChildMeasureSpec(i10, 0, aHEWidgetNode.getLayoutWidth());
                    int childMeasureSpec2 = AHELayout.getChildMeasureSpec(i11, 0, aHEWidgetNode.getLayoutHeight());
                    if (aHEWidgetNode.getVisibility() == 0) {
                        aHEWidgetNode.measure(childMeasureSpec, childMeasureSpec2);
                        return;
                    }
                    return;
                }
            } catch (Exception e10) {
                if (AHEngine.y()) {
                    e10.printStackTrace();
                }
                if (aHERuntimeContext == null || aHERuntimeContext.f() == null || aHERuntimeContext.f().f5156c == null) {
                    return;
                }
                h.a aVar = new h.a("Pipeline_Detail", "Pipeline_Detail_PerformMeasure", 80002);
                aVar.f5163e = "AHELayoutManager#performMeasure" + n4.a.a(e10);
                aHERuntimeContext.f().f5156c.add(aVar);
                return;
            }
        }
        h.a aVar2 = new h.a("Pipeline_Detail", "Pipeline_Detail_PerformMeasure", 80001);
        aVar2.f5163e = "AHELayoutManager#performMeasure widgetNode == null || !(widgetNode instanceof AHELayout)";
        aHERuntimeContext.f().f5156c.add(aVar2);
    }

    public final boolean e(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1892025742")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1892025742", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        return View.MeasureSpec.getMode(i10) == 0 && View.MeasureSpec.getSize(i10) == 0;
    }
}
