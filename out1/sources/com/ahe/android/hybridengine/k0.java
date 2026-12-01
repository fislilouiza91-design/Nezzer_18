package com.ahe.android.hybridengine;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.monitor.AHETraceUtil;
import com.ahe.android.hybridengine.progressive.AHESuspenseWidgetNode;
import com.ahe.android.hybridengine.view.AHENativeFrameLayout;
import com.ahe.android.hybridengine.view.AHERootNativeFrameLayout;
import com.ahe.android.hybridengine.widget.AHEAbsContainerBaseLayout;
import com.ahe.android.hybridengine.widget.AHETemplateWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k0 extends AHERenderPipelineBase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5194e;

    public k0(@NonNull g gVar, boolean z10) {
        super(gVar);
        e0 e0Var = new e0();
        e0Var.f5059h = new s0();
        e0Var.f5060i = new o();
        j0 j0Var = new j0();
        j0Var.f5045a = new k5.c();
        e0Var.f5061j = j0Var;
        e(e0Var);
        this.f5194e = z10;
    }

    public final View f(@NonNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1474871492")) {
            return (View) iSurgeon.surgeon$dispatch("-1474871492", new Object[]{this, context});
        }
        return this.f5194e ? new AHERootNativeFrameLayout(context) : new AHENativeFrameLayout(context);
    }

    public final View g(AHEWidgetNode aHEWidgetNode, AHESuspenseWidgetNode aHESuspenseWidgetNode, View view, AHERuntimeContext aHERuntimeContext, int i10, int i11, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-738673125") ? (View) iSurgeon.surgeon$dispatch("-738673125", new Object[]{this, aHEWidgetNode, aHESuspenseWidgetNode, view, aHERuntimeContext, 2, 8, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)}) : h(aHEWidgetNode, aHESuspenseWidgetNode, view, aHERuntimeContext, new AHERenderOptions.a().b(2).i(8).k(i10).c(i11).a());
    }

    public final View h(@Nullable AHEWidgetNode aHEWidgetNode, @Nullable AHESuspenseWidgetNode aHESuspenseWidgetNode, @Nullable View view, @NonNull AHERuntimeContext aHERuntimeContext, @NonNull AHERenderOptions aHERenderOptions) {
        int iD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "735803069")) {
            return (View) iSurgeon.surgeon$dispatch("735803069", new Object[]{this, aHEWidgetNode, aHESuspenseWidgetNode, view, aHERuntimeContext, aHERenderOptions});
        }
        AHETraceUtil.b("AHE-SimplePipeline-RenderWt", " : ", aHEWidgetNode.getAHERuntimeContext().Z());
        long jNanoTime = System.nanoTime();
        View viewF = view == null ? f(aHERuntimeContext.q()) : view;
        int iA = aHERenderOptions.a();
        boolean z10 = aHERenderOptions.f() == 1;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "85135065")) {
            iD = ((Integer) iSurgeon2.surgeon$dispatch("85135065", new Object[]{this, aHEWidgetNode, Integer.valueOf(iA), Boolean.valueOf(z10)})).intValue();
        } else if ((aHEWidgetNode instanceof AHETemplateWidgetNode) && ((aHEWidgetNode.getParentWidget() instanceof AHEAbsContainerBaseLayout) || z10)) {
            iD = aHEWidgetNode.getChildrenCount() > 0 ? d(aHEWidgetNode.getChildAt(0), iA) : 2;
        } else {
            iD = d(aHEWidgetNode, iA);
        }
        this.f4842d.f4848f = aHERenderOptions.j();
        this.f4842d.f4849g = aHERenderOptions.b();
        e0 e0Var = this.f4842d;
        e0Var.f4844b = viewF;
        e0Var.f4847e = aHERuntimeContext;
        e0Var.f4845c = aHEWidgetNode;
        e0Var.f4846d = aHESuspenseWidgetNode;
        e0Var.g(iD, aHERenderOptions.h(), aHERenderOptions);
        com.ahe.android.hybridengine.monitor.e.a("AHE-SimplePipeline-RenderWt", System.nanoTime() - jNanoTime, aHERuntimeContext.k());
        AHETraceUtil.c();
        return viewF;
    }
}
