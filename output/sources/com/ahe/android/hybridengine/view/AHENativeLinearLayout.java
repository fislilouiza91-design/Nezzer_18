package com.ahe.android.hybridengine.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENativeLinearLayout extends LinearLayout implements e5.i, j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f7532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f7533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e5.g f7534c;
    protected AHELayout layoutNode;

    public AHENativeLinearLayout(Context context) {
        super(context);
        this.f7534c = null;
    }

    @Override // com.ahe.android.hybridengine.view.j
    public void createBackgroundImageHandler(com.ahe.android.hybridengine.widget.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811544400")) {
            iSurgeon.surgeon$dispatch("811544400", new Object[]{this, dVar});
        } else {
            this.f7533b = a.c(this.f7533b, dVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        AHERuntimeContext aHERuntimeContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1248562254")) {
            iSurgeon.surgeon$dispatch("1248562254", new Object[]{this, canvas});
            return;
        }
        try {
            a.d(this, canvas, this.f7533b);
            i iVar = this.f7532a;
            if (iVar == null) {
                super.dispatchDraw(canvas);
            } else {
                if (iVar.d()) {
                    super.dispatchDraw(canvas);
                    return;
                }
                this.f7532a.b(this, canvas);
                super.dispatchDraw(canvas);
                this.f7532a.a(this, canvas);
            }
        } catch (Throwable th2) {
            n4.a.b(th2);
            Object tag = getTag(AHEWidgetNode.TAG_WIDGET_NODE);
            if (!(tag instanceof AHEWidgetNode) || (aHERuntimeContext = ((AHEWidgetNode) tag).getAHERuntimeContext()) == null) {
                return;
            }
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContext.m());
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("native", "native_crash", 210004);
            if (hVar.f7259c == null) {
                hVar.f7259c = new ArrayList();
            }
            hVar.f7259c.add(aVar);
            aVar.f7266e = n4.a.a(th2);
            hVar.f7258b = aHERuntimeContext.k();
            if (aHERuntimeContext.f() != null) {
                hVar.b(aHERuntimeContext.f().a());
            }
            AHEAppMonitor.h(hVar);
        }
    }

    @Override // e5.i
    public ViewGroup.LayoutParams generateLayoutParams(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1046741203") ? (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("1046741203", new Object[]{this, aHEWidgetNode}) : this.layoutNode.generateLayoutParamsWithOptimize(aHEWidgetNode);
    }

    @Override // com.ahe.android.hybridengine.view.j
    public String getBackgroundImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1356025789") ? (String) iSurgeon.surgeon$dispatch("-1356025789", new Object[]{this}) : a.e(this.f7533b);
    }

    public i getCLipRadiusHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-55123356") ? (i) iSurgeon.surgeon$dispatch("-55123356", new Object[]{this}) : this.f7532a;
    }

    @Override // e5.i
    public e5.g getFlattenHolder() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1760762980")) {
            return (e5.g) iSurgeon.surgeon$dispatch("-1760762980", new Object[]{this});
        }
        if (this.f7534c == null) {
            this.f7534c = new e5.g();
        }
        return this.f7534c;
    }

    public AHEWidgetNode getWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-845871105") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-845871105", new Object[]{this}) : this.layoutNode;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        AHERuntimeContext aHERuntimeContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "823779592")) {
            iSurgeon.surgeon$dispatch("823779592", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        try {
            AHELayout aHELayout = this.layoutNode;
            if (aHELayout != null) {
                aHELayout.dispatchLayout(z12, 0, 0, i14 - i12, i15 - i13);
                return;
            }
        } catch (Throwable th2) {
            AHELayout aHELayout2 = this.layoutNode;
            if (aHELayout2 != null && (aHERuntimeContext = aHELayout2.getAHERuntimeContext()) != null) {
                com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContext.m());
                hVar.f7261e = true;
                com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("native", "native_crash", 210016);
                if (hVar.f7259c == null) {
                    hVar.f7259c = new ArrayList();
                }
                hVar.f7259c.add(aVar);
                aVar.f7266e = n4.a.a(th2);
                hVar.f7258b = aHERuntimeContext.k();
                if (aHERuntimeContext.f() != null) {
                    hVar.b(aHERuntimeContext.f().a());
                }
                AHEAppMonitor.h(hVar);
                return;
            }
        }
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            AHEWidgetNode aHEWidgetNode = (AHEWidgetNode) childAt.getTag(AHEWidgetNode.TAG_WIDGET_NODE);
            if (aHEWidgetNode != null) {
                childAt.layout(aHEWidgetNode.getLeft(), aHEWidgetNode.getTop(), aHEWidgetNode.getMeasuredWidth() + aHEWidgetNode.getLeft(), aHEWidgetNode.getMeasuredHeight() + aHEWidgetNode.getTop());
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-725504938")) {
            iSurgeon.surgeon$dispatch("-725504938", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        try {
            AHELayout aHELayout = this.layoutNode;
            if (aHELayout == null) {
                super.onMeasure(i12, i13);
            } else {
                aHELayout.dispatchMeasure(i12, i13);
                setMeasuredDimension(this.layoutNode.getMeasuredWidthAndState(), this.layoutNode.getMeasuredHeightAndState());
            }
        } catch (Throwable th2) {
            if (this.layoutNode != null) {
                setMeasuredDimension(0, 0);
                AHERuntimeContext aHERuntimeContext = this.layoutNode.getAHERuntimeContext();
                if (aHERuntimeContext != null) {
                    com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContext.m());
                    hVar.f7261e = true;
                    com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("native", "native_crash", 210001);
                    if (hVar.f7259c == null) {
                        hVar.f7259c = new ArrayList();
                    }
                    hVar.f7259c.add(aVar);
                    aVar.f7266e = n4.a.a(th2);
                    hVar.f7258b = aHERuntimeContext.k();
                    if (aHERuntimeContext.f() != null) {
                        hVar.b(aHERuntimeContext.f().a());
                    }
                    AHEAppMonitor.h(hVar);
                    return;
                }
            }
            com.ahe.android.hybridengine.h hVar2 = new com.ahe.android.hybridengine.h("AHE");
            com.ahe.android.hybridengine.h.a aVar2 = new com.ahe.android.hybridengine.h.a("native", "native_crash", 210002);
            aVar2.f7266e = n4.a.a(th2);
            if (hVar2.f7259c == null) {
                hVar2.f7259c = new ArrayList();
            }
            hVar2.f7259c.add(aVar2);
            AHEAppMonitor.h(hVar2);
        }
    }

    @Override // com.ahe.android.hybridengine.view.j
    public void setBackgroundImageBitmap(Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-469215405")) {
            iSurgeon.surgeon$dispatch("-469215405", new Object[]{this, bitmap});
        } else {
            a.f(this.f7533b, bitmap);
        }
    }

    public void setClipRadiusHandler(i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1714083806")) {
            iSurgeon.surgeon$dispatch("-1714083806", new Object[]{this, iVar});
        } else {
            this.f7532a = iVar;
        }
    }

    @Override // e5.i
    public void setWidgetNode(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-200579255")) {
            iSurgeon.surgeon$dispatch("-200579255", new Object[]{this, aHEWidgetNode});
        } else {
            this.layoutNode = (AHELayout) aHEWidgetNode;
        }
    }

    @Override // e5.i
    public boolean updateLayoutParams(ViewGroup.LayoutParams layoutParams, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "82310361") ? ((Boolean) iSurgeon.surgeon$dispatch("82310361", new Object[]{this, layoutParams, aHEWidgetNode})).booleanValue() : this.layoutNode.updateLayoutParamsWithOptimize(layoutParams, aHEWidgetNode);
    }

    public AHENativeLinearLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7534c = null;
    }

    public AHENativeLinearLayout(Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f7534c = null;
    }
}
