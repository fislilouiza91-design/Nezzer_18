package com.ahe.android.hybridengine.progressive;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.h;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.view.AHENativeFrameLayout;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import n4.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHESuspenseView extends AHENativeFrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AHESuspenseView(Context context) {
        super(context);
    }

    @Override // com.ahe.android.hybridengine.view.AHENativeFrameLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        AHERuntimeContext aHERuntimeContext;
        AHEWidgetNode aHEWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1975597985")) {
            iSurgeon.surgeon$dispatch("-1975597985", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        try {
            AHELayout aHELayout = this.layoutNode;
            if (aHELayout != null) {
                if (((AHESuspenseWidgetNode) aHELayout).getLazyComponentState() == 2) {
                    Iterator<AHEWidgetNode> it = this.layoutNode.getChildren().iterator();
                    while (it.hasNext()) {
                        it.next().layout(i10, 0, i12, i13 - i11);
                    }
                    return;
                }
                return;
            }
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = getChildAt(i14);
                if (childAt.getVisibility() != 8 && (aHEWidgetNode = (AHEWidgetNode) childAt.getTag(AHEWidgetNode.TAG_WIDGET_NODE)) != null) {
                    childAt.layout(aHEWidgetNode.getLeft(), aHEWidgetNode.getTop(), aHEWidgetNode.getLeft() + aHEWidgetNode.getMeasuredWidth(), aHEWidgetNode.getTop() + aHEWidgetNode.getMeasuredHeight());
                }
            }
        } catch (Throwable th2) {
            AHELayout aHELayout2 = this.layoutNode;
            if (aHELayout2 == null || (aHERuntimeContext = aHELayout2.getAHERuntimeContext()) == null) {
                return;
            }
            h hVar = new h(aHERuntimeContext.m());
            hVar.f5158e = true;
            h.a aVar = new h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210016);
            if (hVar.f5156c == null) {
                hVar.f5156c = new ArrayList();
            }
            hVar.f5156c.add(aVar);
            aVar.f5163e = a.a(th2);
            hVar.f5155b = aHERuntimeContext.k();
            if (aHERuntimeContext.f() != null) {
                hVar.b(aHERuntimeContext.f().a());
            }
            AHEAppMonitor.h(hVar);
        }
    }

    @Override // com.ahe.android.hybridengine.view.AHENativeFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        AHERuntimeContext aHERuntimeContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1470462317")) {
            iSurgeon.surgeon$dispatch("1470462317", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        try {
            int size = View.MeasureSpec.getSize(i10);
            int size2 = View.MeasureSpec.getSize(i11);
            setMeasuredDimension(size, size2);
            AHELayout aHELayout = this.layoutNode;
            if (aHELayout != null) {
                aHELayout.setMeasuredDimension(size, size2);
                if (((AHESuspenseWidgetNode) this.layoutNode).getLazyComponentState() == 2) {
                    Iterator<AHEWidgetNode> it = this.layoutNode.getChildren().iterator();
                    while (it.hasNext()) {
                        it.next().measure(i10, i11);
                    }
                    return;
                }
                return;
            }
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                childAt.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824));
            }
        } catch (Throwable th2) {
            Object tag = getTag(AHEWidgetNode.TAG_WIDGET_NODE);
            if (!(tag instanceof AHEWidgetNode) || (aHERuntimeContext = ((AHEWidgetNode) tag).getAHERuntimeContext()) == null) {
                h hVar = new h("AEHybridX");
                h.a aVar = new h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210002);
                aVar.f5163e = a.a(th2);
                if (hVar.f5156c == null) {
                    hVar.f5156c = new ArrayList();
                }
                hVar.f5156c.add(aVar);
                AHEAppMonitor.h(hVar);
                return;
            }
            h hVar2 = new h(aHERuntimeContext.m());
            h.a aVar2 = new h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210001);
            if (hVar2.f5156c == null) {
                hVar2.f5156c = new ArrayList();
            }
            hVar2.f5156c.add(aVar2);
            aVar2.f5163e = a.a(th2);
            hVar2.f5155b = aHERuntimeContext.k();
            if (aHERuntimeContext.f() != null) {
                hVar2.b(aHERuntimeContext.f().a());
            }
            AHEAppMonitor.h(hVar2);
        }
    }

    public AHESuspenseView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public AHESuspenseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
