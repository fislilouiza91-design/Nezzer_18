package com.ahe.android.hybridengine.widget.flex;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.h;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.view.j;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.d;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import e5.g;
import e5.i;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FlexLayout extends ViewGroup implements i, j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.ahe.android.hybridengine.view.i f5762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.ahe.android.hybridengine.view.a f5763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f5764c;
    protected AHELayout layoutNode;

    public FlexLayout(Context context) {
        super(context);
        this.f5764c = null;
    }

    @Override // com.ahe.android.hybridengine.view.j
    public void createBackgroundImageHandler(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1012608669")) {
            iSurgeon.surgeon$dispatch("1012608669", new Object[]{this, dVar});
        } else {
            this.f5763b = com.ahe.android.hybridengine.view.a.c(this.f5763b, dVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        AHERuntimeContext aHERuntimeContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1789668641")) {
            iSurgeon.surgeon$dispatch("1789668641", new Object[]{this, canvas});
            return;
        }
        try {
            com.ahe.android.hybridengine.view.a.d(this, canvas, this.f5763b);
            com.ahe.android.hybridengine.view.i iVar = this.f5762a;
            if (iVar == null) {
                super.dispatchDraw(canvas);
            } else {
                if (iVar.d()) {
                    super.dispatchDraw(canvas);
                    return;
                }
                this.f5762a.b(this, canvas);
                super.dispatchDraw(canvas);
                this.f5762a.a(this, canvas);
            }
        } catch (Throwable th2) {
            n4.a.b(th2);
            Object tag = getTag(AHEWidgetNode.TAG_WIDGET_NODE);
            if (!(tag instanceof AHEWidgetNode) || (aHERuntimeContext = ((AHEWidgetNode) tag).getAHERuntimeContext()) == null) {
                return;
            }
            h hVar = new h(aHERuntimeContext.m());
            h.a aVar = new h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210004);
            if (hVar.f5156c == null) {
                hVar.f5156c = new ArrayList();
            }
            hVar.f5156c.add(aVar);
            aVar.f5163e = n4.a.a(th2);
            hVar.f5155b = aHERuntimeContext.k();
            if (aHERuntimeContext.f() != null) {
                hVar.b(aHERuntimeContext.f().a());
            }
            AHEAppMonitor.h(hVar);
        }
    }

    @Override // e5.i
    public ViewGroup.LayoutParams generateLayoutParams(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1146003610") ? (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("-1146003610", new Object[]{this, aHEWidgetNode}) : this.layoutNode.generateLayoutParamsWithOptimize(aHEWidgetNode);
    }

    @Override // com.ahe.android.hybridengine.view.j
    public String getBackgroundImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1761596976") ? (String) iSurgeon.surgeon$dispatch("-1761596976", new Object[]{this}) : com.ahe.android.hybridengine.view.a.e(this.f5763b);
    }

    public com.ahe.android.hybridengine.view.i getCLipRadiusHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1204664497") ? (com.ahe.android.hybridengine.view.i) iSurgeon.surgeon$dispatch("1204664497", new Object[]{this}) : this.f5762a;
    }

    @Override // e5.i
    public g getFlattenHolder() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-696457111")) {
            return (g) iSurgeon.surgeon$dispatch("-696457111", new Object[]{this});
        }
        if (this.f5764c == null) {
            this.f5764c = new g();
        }
        return this.f5764c;
    }

    public AHEWidgetNode getWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "102659858") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("102659858", new Object[]{this}) : this.layoutNode;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        AHERuntimeContext aHERuntimeContext;
        AHEWidgetNode aHEWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "892734171")) {
            iSurgeon.surgeon$dispatch("892734171", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        try {
            AHELayout aHELayout = this.layoutNode;
            if (aHELayout != null) {
                aHELayout.dispatchLayout(z10, 0, 0, i12 - i10, i13 - i11);
                return;
            }
        } catch (Throwable th2) {
            AHELayout aHELayout2 = this.layoutNode;
            if (aHELayout2 != null && (aHERuntimeContext = aHELayout2.getAHERuntimeContext()) != null) {
                h hVar = new h(aHERuntimeContext.m());
                hVar.f5158e = true;
                h.a aVar = new h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210016);
                if (hVar.f5156c == null) {
                    hVar.f5156c = new ArrayList();
                }
                hVar.f5156c.add(aVar);
                aVar.f5163e = n4.a.a(th2);
                hVar.f5155b = aHERuntimeContext.k();
                if (aHERuntimeContext.f() != null) {
                    hVar.b(aHERuntimeContext.f().a());
                }
                AHEAppMonitor.h(hVar);
                return;
            }
        }
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8 && (aHEWidgetNode = (AHEWidgetNode) childAt.getTag(AHEWidgetNode.TAG_WIDGET_NODE)) != null) {
                childAt.layout(aHEWidgetNode.getLeft(), aHEWidgetNode.getTop(), aHEWidgetNode.getMeasuredWidth() + aHEWidgetNode.getLeft(), aHEWidgetNode.getMeasuredHeight() + aHEWidgetNode.getTop());
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1150013719")) {
            iSurgeon.surgeon$dispatch("-1150013719", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        try {
            AHELayout aHELayout = this.layoutNode;
            if (aHELayout != null) {
                aHELayout.dispatchMeasure(i10, i11);
                setMeasuredDimension(this.layoutNode.getMeasuredWidthAndState(), this.layoutNode.getMeasuredHeightAndState());
                return;
            }
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() != 8) {
                    measureChild(childAt, i10, i11);
                }
            }
            super.onMeasure(i10, i11);
        } catch (Throwable th2) {
            if (this.layoutNode != null) {
                setMeasuredDimension(0, 0);
                AHERuntimeContext aHERuntimeContext = this.layoutNode.getAHERuntimeContext();
                if (aHERuntimeContext != null) {
                    h hVar = new h(aHERuntimeContext.m());
                    hVar.f5158e = true;
                    h.a aVar = new h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210001);
                    if (hVar.f5156c == null) {
                        hVar.f5156c = new ArrayList();
                    }
                    hVar.f5156c.add(aVar);
                    aVar.f5163e = n4.a.a(th2);
                    hVar.f5155b = aHERuntimeContext.k();
                    if (aHERuntimeContext.f() != null) {
                        hVar.b(aHERuntimeContext.f().a());
                    }
                    AHEAppMonitor.h(hVar);
                    return;
                }
            }
            h hVar2 = new h("AHE");
            h.a aVar2 = new h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210002);
            aVar2.f5163e = n4.a.a(th2);
            if (hVar2.f5156c == null) {
                hVar2.f5156c = new ArrayList();
            }
            hVar2.f5156c.add(aVar2);
            AHEAppMonitor.h(hVar2);
        }
    }

    @Override // com.ahe.android.hybridengine.view.j
    public void setBackgroundImageBitmap(Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "509039526")) {
            iSurgeon.surgeon$dispatch("509039526", new Object[]{this, bitmap});
        } else {
            com.ahe.android.hybridengine.view.a.f(this.f5763b, bitmap);
        }
    }

    public void setCLipRadiusHandler(com.ahe.android.hybridengine.view.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1749188501")) {
            iSurgeon.surgeon$dispatch("1749188501", new Object[]{this, iVar});
        } else {
            this.f5762a = iVar;
        }
    }

    @Override // e5.i
    public void setWidgetNode(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-860890474")) {
            iSurgeon.surgeon$dispatch("-860890474", new Object[]{this, aHEWidgetNode});
        } else {
            this.layoutNode = (AHELayout) aHEWidgetNode;
        }
    }

    @Override // e5.i
    public boolean updateLayoutParams(ViewGroup.LayoutParams layoutParams, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "704313318") ? ((Boolean) iSurgeon.surgeon$dispatch("704313318", new Object[]{this, layoutParams, aHEWidgetNode})).booleanValue() : this.layoutNode.updateLayoutParamsWithOptimize(layoutParams, aHEWidgetNode);
    }

    public FlexLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5764c = null;
    }

    public FlexLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5764c = null;
    }
}
