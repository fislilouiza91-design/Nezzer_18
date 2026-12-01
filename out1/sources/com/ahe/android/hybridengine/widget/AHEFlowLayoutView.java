package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEFlowLayoutView extends ViewGroup implements e5.i, com.ahe.android.hybridengine.view.j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.ahe.android.hybridengine.view.i f5526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.ahe.android.hybridengine.view.a f5527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e5.g f5528c;
    protected AHELayout layoutNode;

    public AHEFlowLayoutView(Context context) {
        super(context);
        this.f5528c = null;
    }

    @Override // com.ahe.android.hybridengine.view.j
    public void createBackgroundImageHandler(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-984718502")) {
            iSurgeon.surgeon$dispatch("-984718502", new Object[]{this, dVar});
        } else {
            this.f5527b = com.ahe.android.hybridengine.view.a.c(this.f5527b, dVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        AHERuntimeContext aHERuntimeContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "102366852")) {
            iSurgeon.surgeon$dispatch("102366852", new Object[]{this, canvas});
            return;
        }
        try {
            com.ahe.android.hybridengine.view.a.d(this, canvas, this.f5527b);
            com.ahe.android.hybridengine.view.i iVar = this.f5526a;
            if (iVar == null) {
                super.dispatchDraw(canvas);
            } else {
                if (iVar.d()) {
                    super.dispatchDraw(canvas);
                    return;
                }
                this.f5526a.b(this, canvas);
                super.dispatchDraw(canvas);
                this.f5526a.a(this, canvas);
            }
        } catch (Throwable th2) {
            n4.a.b(th2);
            Object tag = getTag(AHEWidgetNode.TAG_WIDGET_NODE);
            if (!(tag instanceof AHEWidgetNode) || (aHERuntimeContext = ((AHEWidgetNode) tag).getAHERuntimeContext()) == null) {
                return;
            }
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContext.m());
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210004);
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
        return InstrumentAPI.support(iSurgeon, "-258162039") ? (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("-258162039", new Object[]{this, aHEWidgetNode}) : this.layoutNode.generateLayoutParamsWithOptimize(aHEWidgetNode);
    }

    @Override // com.ahe.android.hybridengine.view.j
    public String getBackgroundImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1766622413") ? (String) iSurgeon.surgeon$dispatch("1766622413", new Object[]{this}) : com.ahe.android.hybridengine.view.a.e(this.f5527b);
    }

    public com.ahe.android.hybridengine.view.i getCLipRadiusHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1589187694") ? (com.ahe.android.hybridengine.view.i) iSurgeon.surgeon$dispatch("1589187694", new Object[]{this}) : this.f5526a;
    }

    @Override // e5.i
    public e5.g getFlattenHolder() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "473803430")) {
            return (e5.g) iSurgeon.surgeon$dispatch("473803430", new Object[]{this});
        }
        if (this.f5528c == null) {
            this.f5528c = new e5.g();
        }
        return this.f5528c;
    }

    public AHEWidgetNode getWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1548911285") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1548911285", new Object[]{this}) : this.layoutNode;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        AHERuntimeContext aHERuntimeContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460398786")) {
            iSurgeon.surgeon$dispatch("-1460398786", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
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
                com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContext.m());
                hVar.f5158e = true;
                com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210016);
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
            AHEWidgetNode aHEWidgetNode = (AHEWidgetNode) childAt.getTag(AHEWidgetNode.TAG_WIDGET_NODE);
            if (aHEWidgetNode != null) {
                childAt.layout(aHEWidgetNode.getLeft(), aHEWidgetNode.getTop(), aHEWidgetNode.getMeasuredWidth() + aHEWidgetNode.getLeft(), aHEWidgetNode.getMeasuredHeight() + aHEWidgetNode.getTop());
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055356428")) {
            iSurgeon.surgeon$dispatch("1055356428", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        try {
            AHELayout aHELayout = this.layoutNode;
            if (aHELayout == null) {
                super.onMeasure(i10, i11);
            } else {
                aHELayout.dispatchMeasure(i10, i11);
                setMeasuredDimension(this.layoutNode.getMeasuredWidthAndState(), this.layoutNode.getMeasuredHeightAndState());
            }
        } catch (Throwable th2) {
            if (this.layoutNode != null) {
                setMeasuredDimension(0, 0);
                AHERuntimeContext aHERuntimeContext = this.layoutNode.getAHERuntimeContext();
                if (aHERuntimeContext != null) {
                    com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContext.m());
                    hVar.f5158e = true;
                    com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210001);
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
            com.ahe.android.hybridengine.h hVar2 = new com.ahe.android.hybridengine.h("AHE");
            com.ahe.android.hybridengine.h.a aVar2 = new com.ahe.android.hybridengine.h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210002);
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
        if (InstrumentAPI.support(iSurgeon, "859777161")) {
            iSurgeon.surgeon$dispatch("859777161", new Object[]{this, bitmap});
        } else {
            com.ahe.android.hybridengine.view.a.f(this.f5527b, bitmap);
        }
    }

    public void setClipRadiusHandler(com.ahe.android.hybridengine.view.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2014918488")) {
            iSurgeon.surgeon$dispatch("2014918488", new Object[]{this, iVar});
        } else {
            this.f5526a = iVar;
        }
    }

    @Override // e5.i
    public void setWidgetNode(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1023230803")) {
            iSurgeon.surgeon$dispatch("1023230803", new Object[]{this, aHEWidgetNode});
        } else {
            this.layoutNode = (AHELayout) aHEWidgetNode;
        }
    }

    @Override // e5.i
    public boolean updateLayoutParams(ViewGroup.LayoutParams layoutParams, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1068161949") ? ((Boolean) iSurgeon.surgeon$dispatch("-1068161949", new Object[]{this, layoutParams, aHEWidgetNode})).booleanValue() : this.layoutNode.updateLayoutParamsWithOptimize(layoutParams, aHEWidgetNode);
    }

    public AHEFlowLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5528c = null;
    }

    public AHEFlowLayoutView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5528c = null;
    }
}
