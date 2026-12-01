package com.ahe.android.hybridengine;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.monitor.AHETraceUtil;
import com.ahe.android.hybridengine.widget.AHELayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEOptimizeRootView extends AHERootView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4815k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4816l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4817m;
    boolean useSysMeasureSpec;

    public AHEOptimizeRootView(@NonNull Context context) {
        super(context);
        this.f4815k = true;
        this.f4817m = 0;
    }

    public void cloneWithCacheView(AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "22767214")) {
            iSurgeon.surgeon$dispatch("22767214", new Object[]{this, aHERootView});
            return;
        }
        if (aHERootView != null) {
            AHEWidgetNode widgetNode = aHERootView.getWidgetNode();
            setWidgetNode(widgetNode);
            while (aHERootView.getChildCount() > 0) {
                View childAt = aHERootView.getChildAt(0);
                aHERootView.removeViewAt(0);
                addView(childAt);
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams == null) {
                setLayoutParams(new ViewGroup.LayoutParams(widgetNode.getLayoutWidth(), widgetNode.getLayoutHeight()));
            } else {
                layoutParams.width = widgetNode.getLayoutWidth();
                layoutParams.height = widgetNode.getLayoutHeight();
            }
            this.animationWidgets = aHERootView.animationWidgets;
            aHERootView.animationWidgets = null;
        }
    }

    @Override // com.ahe.android.hybridengine.view.AHENativeFrameLayout, e5.i
    public ViewGroup.LayoutParams generateLayoutParams(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1207849138") ? (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("1207849138", new Object[]{this, aHEWidgetNode}) : new FrameLayout.LayoutParams(aHEWidgetNode.getLayoutWidth(), aHEWidgetNode.getLayoutHeight());
    }

    @Override // com.ahe.android.hybridengine.AHERootView
    public AHEWidgetNode getExpandWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1603228252")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1603228252", new Object[]{this});
        }
        return this.f4816l ? super.getExpandWidgetNode() : this.layoutNode;
    }

    @Override // com.ahe.android.hybridengine.AHERootView
    public AHEWidgetNode getFlattenWidgetNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "508469640")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("508469640", new Object[]{this});
        }
        return this.f4816l ? super.getFlattenWidgetNode() : this.layoutNode;
    }

    public boolean isDowngradePipeline() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-179148821") ? ((Boolean) iSurgeon.surgeon$dispatch("-179148821", new Object[]{this})).booleanValue() : this.f4816l;
    }

    public int measureSpecForChild(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-81969957")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-81969957", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)})).intValue();
        }
        if (i10 == -2) {
            return AHEWidgetNode.AHEMeasureSpec.c(8388607, 0);
        }
        return i10 != -1 ? AHEWidgetNode.AHEMeasureSpec.c(i10, 1073741824) : i11;
    }

    @Override // com.ahe.android.hybridengine.AHERootView
    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "360868227") ? ((Boolean) iSurgeon.surgeon$dispatch("360868227", new Object[]{this})).booleanValue() : this.f4815k & m4.a.u();
    }

    @Override // com.ahe.android.hybridengine.AHERootView, com.ahe.android.hybridengine.view.AHENativeFrameLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        AHEOptimizeRootView aHEOptimizeRootView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "714107175")) {
            iSurgeon.surgeon$dispatch("714107175", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        try {
            long jNanoTime = System.nanoTime();
            if (this.f4816l) {
                super.onLayout(z10, i10, i11, i12, i13);
                return;
            }
            try {
                AHETraceUtil.b("RootView#onLayout");
                AHELayout aHELayout = this.layoutNode;
                if (aHELayout != null && aHELayout.getVisibility() != 2) {
                    if (this.layoutNode.getNativeView() != null) {
                        this.layoutNode.getNativeView().layout(0, 0, i12 - i10, i13 - i11);
                        aHEOptimizeRootView = this;
                    } else {
                        super.onLayout(z10, i10, i11, i12, i13);
                        aHEOptimizeRootView = this;
                    }
                    try {
                        if ((aHEOptimizeRootView.trackState & 2) != 2 && needTrack()) {
                            aHEOptimizeRootView.trackState |= 2;
                            updateConsumeTime(jNanoTime, "nativeLayoutTime", false);
                        }
                        AHETraceUtil.c();
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
        }
    }

    @Override // com.ahe.android.hybridengine.AHERootView, com.ahe.android.hybridengine.view.AHENativeFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "136949813")) {
            iSurgeon.surgeon$dispatch("136949813", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        try {
            if (this.f4816l) {
                super.onMeasure(i10, i11);
                return;
            }
            AHETraceUtil.b("RootView#onMeasure");
            long jNanoTime = System.nanoTime();
            AHELayout aHELayout = this.layoutNode;
            if (aHELayout == null) {
                setMeasuredDimension(0, 0);
                return;
            }
            if (aHELayout.getVisibility() == 2) {
                setMeasuredDimension(0, 0);
                return;
            }
            if (!this.useSysMeasureSpec) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                int childMeasureSpec = AHELayout.getChildMeasureSpec(this.parentWidthSpec, 0, this.layoutNode.getLayoutWidth());
                int childMeasureSpec2 = AHELayout.getChildMeasureSpec(this.parentHeightSpec, 0, this.layoutNode.getLayoutHeight());
                int i12 = layoutParams.width;
                if (i12 != -2 && i12 != -1) {
                    childMeasureSpec = AHELayout.getChildMeasureSpec(AHEWidgetNode.AHEMeasureSpec.c(i12, 1073741824), 0, layoutParams.width);
                }
                int i13 = layoutParams.height;
                if (i13 == -2 || i13 == -1) {
                    i10 = childMeasureSpec;
                    i11 = childMeasureSpec2;
                } else {
                    int i14 = childMeasureSpec;
                    i11 = AHELayout.getChildMeasureSpec(AHEWidgetNode.AHEMeasureSpec.c(i13, 1073741824), 0, layoutParams.height);
                    i10 = i14;
                }
            } else if (this.f4817m == 0) {
                i10 = measureSpecForChild(this.layoutNode.getLayoutWidth(), i10);
            } else {
                i11 = measureSpecForChild(this.layoutNode.getLayoutHeight(), i11);
            }
            if (this.layoutNode.getNativeView() != null) {
                this.layoutNode.getNativeView().measure(i10, i11);
                setMeasuredDimension(this.layoutNode.getMeasuredWidth(), this.layoutNode.getMeasuredHeight());
            } else {
                super.onMeasure(i10, i11);
            }
            if ((this.trackState & 1) != 1 && needTrack()) {
                this.trackState |= 1;
                updateConsumeTime(jNanoTime, "nativeMeasureTime", false);
            }
            AHETraceUtil.c();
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
            hVar2.f5158e = true;
            h.a aVar2 = new h.a(AHEJSConstants.MODULE_NATIVE, "native_crash", 210001);
            aVar2.f5163e = n4.a.a(th2);
            if (hVar2.f5156c == null) {
                hVar2.f5156c = new ArrayList();
            }
            hVar2.f5156c.add(aVar2);
            AHEAppMonitor.h(hVar2);
        }
    }

    public void setDowngradePipeline(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "842767219")) {
            iSurgeon.surgeon$dispatch("842767219", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f4816l = z10;
        }
    }

    public void setLayoutOrientation(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2036816335")) {
            iSurgeon.surgeon$dispatch("-2036816335", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f4817m = i10;
        }
    }

    public void setNeedRecordTrack(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1902927104")) {
            iSurgeon.surgeon$dispatch("-1902927104", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f4815k = z10;
        }
    }

    public void setUseSysMeasureSpec(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1412019663")) {
            iSurgeon.surgeon$dispatch("1412019663", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.useSysMeasureSpec = z10;
        }
    }
}
