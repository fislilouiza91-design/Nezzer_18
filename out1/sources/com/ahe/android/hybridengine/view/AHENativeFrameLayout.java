package com.ahe.android.hybridengine.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENativeFrameLayout extends FrameLayout implements e5.i, j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f5422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f5423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e5.g f5425d;
    protected AHELayout layoutNode;

    public AHENativeFrameLayout(@NonNull Context context) {
        super(context);
        this.f5424c = false;
        this.f5425d = null;
    }

    @Override // com.ahe.android.hybridengine.view.j
    public void createBackgroundImageHandler(com.ahe.android.hybridengine.widget.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-237193080")) {
            iSurgeon.surgeon$dispatch("-237193080", new Object[]{this, dVar});
        } else {
            this.f5423b = a.c(this.f5423b, dVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        AHERuntimeContext aHERuntimeContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "54347286")) {
            iSurgeon.surgeon$dispatch("54347286", new Object[]{this, canvas});
            return;
        }
        try {
            a.d(this, canvas, this.f5423b);
            i iVar = this.f5422a;
            if (iVar == null) {
                super.dispatchDraw(canvas);
            } else {
                if (iVar.d()) {
                    super.dispatchDraw(canvas);
                    return;
                }
                this.f5422a.b(this, canvas);
                super.dispatchDraw(canvas);
                this.f5422a.a(this, canvas);
            }
        } catch (Throwable th2) {
            n4.a.b(th2);
            Object tag = getTag(AHEWidgetNode.TAG_WIDGET_NODE);
            if (!(tag instanceof AHEWidgetNode) || (aHERuntimeContext = ((AHEWidgetNode) tag).getAHERuntimeContext()) == null) {
                return;
            }
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContext.m());
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210003);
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

    public ViewGroup.LayoutParams generateLayoutParams(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1562576027") ? (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("1562576027", new Object[]{this, aHEWidgetNode}) : this.layoutNode.generateLayoutParamsWithOptimize(aHEWidgetNode);
    }

    @Override // com.ahe.android.hybridengine.view.j
    public String getBackgroundImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "278015867") ? (String) iSurgeon.surgeon$dispatch("278015867", new Object[]{this}) : a.e(this.f5423b);
    }

    public i getCLipRadiusHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-882469988") ? (i) iSurgeon.surgeon$dispatch("-882469988", new Object[]{this}) : this.f5422a;
    }

    @Override // e5.i
    public e5.g getFlattenHolder() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1207300308")) {
            return (e5.g) iSurgeon.surgeon$dispatch("1207300308", new Object[]{this});
        }
        if (this.f5425d == null) {
            this.f5425d = new e5.g();
        }
        return this.f5425d;
    }

    public AHEWidgetNode getWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1885956153") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1885956153", new Object[]{this}) : this.layoutNode;
    }

    public boolean isV2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "968341707") ? ((Boolean) iSurgeon.surgeon$dispatch("968341707", new Object[]{this})).booleanValue() : this.f5424c;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        AHERuntimeContext aHERuntimeContext;
        AHEWidgetNode aHEWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "814904016")) {
            iSurgeon.surgeon$dispatch("814904016", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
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
        if (this.f5424c) {
            super.onLayout(z10, i10, i11, i12, i13);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1291451042")) {
            iSurgeon2.surgeon$dispatch("-1291451042", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Boolean.FALSE});
            return;
        }
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8 && (aHEWidgetNode = (AHEWidgetNode) childAt.getTag(AHEWidgetNode.TAG_WIDGET_NODE)) != null) {
                childAt.layout(aHEWidgetNode.getLeft(), aHEWidgetNode.getTop(), aHEWidgetNode.getMeasuredWidth() + aHEWidgetNode.getLeft(), aHEWidgetNode.getMeasuredHeight() + aHEWidgetNode.getTop());
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        AHERuntimeContext aHERuntimeContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1799622686")) {
            iSurgeon.surgeon$dispatch("1799622686", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        try {
            AHELayout aHELayout = this.layoutNode;
            if (aHELayout != null) {
                aHELayout.dispatchMeasure(i10, i11);
                setMeasuredDimension(this.layoutNode.getMeasuredWidthAndState(), this.layoutNode.getMeasuredHeightAndState());
                return;
            }
            if (this.f5424c) {
                super.onMeasure(i10, i11);
                return;
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            setMeasuredDimension(layoutParams.width, layoutParams.height);
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                childAt.measure(View.MeasureSpec.makeMeasureSpec(layoutParams2.width, 1073741824), View.MeasureSpec.makeMeasureSpec(layoutParams2.height, 1073741824));
            }
        } catch (Throwable th2) {
            Object tag = getTag(AHEWidgetNode.TAG_WIDGET_NODE);
            if (!(tag instanceof AHEWidgetNode) || (aHERuntimeContext = ((AHEWidgetNode) tag).getAHERuntimeContext()) == null) {
                com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("AEHybridX");
                com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210002);
                aVar.f5163e = n4.a.a(th2);
                if (hVar.f5156c == null) {
                    hVar.f5156c = new ArrayList();
                }
                hVar.f5156c.add(aVar);
                AHEAppMonitor.h(hVar);
                return;
            }
            com.ahe.android.hybridengine.h hVar2 = new com.ahe.android.hybridengine.h(aHERuntimeContext.m());
            com.ahe.android.hybridengine.h.a aVar2 = new com.ahe.android.hybridengine.h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210001);
            if (hVar2.f5156c == null) {
                hVar2.f5156c = new ArrayList();
            }
            hVar2.f5156c.add(aVar2);
            aVar2.f5163e = n4.a.a(th2);
            hVar2.f5155b = aHERuntimeContext.k();
            if (aHERuntimeContext.f() != null) {
                hVar2.b(aHERuntimeContext.f().a());
            }
            AHEAppMonitor.h(hVar2);
        }
    }

    @Override // com.ahe.android.hybridengine.view.j
    public void setBackgroundImageBitmap(Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-244734693")) {
            iSurgeon.surgeon$dispatch("-244734693", new Object[]{this, bitmap});
        } else {
            a.f(this.f5423b, bitmap);
        }
    }

    public void setClipRadiusHandler(i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1592025622")) {
            iSurgeon.surgeon$dispatch("-1592025622", new Object[]{this, iVar});
        } else {
            this.f5422a = iVar;
        }
    }

    public void setV2(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "939423701")) {
            iSurgeon.surgeon$dispatch("939423701", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5424c = z10;
        }
    }

    @Override // e5.i
    public void setWidgetNode(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1916522625")) {
            iSurgeon.surgeon$dispatch("1916522625", new Object[]{this, aHEWidgetNode});
        } else {
            this.layoutNode = (AHELayout) aHEWidgetNode;
        }
    }

    @Override // e5.i
    public boolean updateLayoutParams(ViewGroup.LayoutParams layoutParams, AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1009428463") ? ((Boolean) iSurgeon.surgeon$dispatch("-1009428463", new Object[]{this, layoutParams, aHEWidgetNode})).booleanValue() : this.layoutNode.updateLayoutParamsWithOptimize(layoutParams, aHEWidgetNode);
    }

    public AHENativeFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5424c = false;
        this.f5425d = null;
    }

    public AHENativeFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5424c = false;
        this.f5425d = null;
    }
}
