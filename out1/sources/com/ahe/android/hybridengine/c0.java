package com.ahe.android.hybridengine;

import android.view.View;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.monitor.AHETraceUtil;
import com.ahe.android.hybridengine.progressive.AHESuspenseView;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k5.a f5045a = new k5.b();

    public final void a(int i10, View view, AHERuntimeContext aHERuntimeContext, AHEWidgetNode aHEWidgetNode, AHEWidgetNode aHEWidgetNode2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1246471475")) {
            iSurgeon.surgeon$dispatch("-1246471475", new Object[]{this, aHERuntimeContext, aHEWidgetNode, aHEWidgetNode2, view, Integer.valueOf(i10)});
            return;
        }
        System.nanoTime();
        AHETraceUtil.b(i10 == 0 ? "AHE-Pipeline-RenderDetail(不含子节点)" : i10 == 1 ? "AHE-SimplePipeline-RenderDetail(不含子节点" : CodeInputView.EMPTY_TEXT);
        if (aHERuntimeContext == null || !aHERuntimeContext.h0()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!(InstrumentAPI.support(iSurgeon2, "788273871") ? ((Boolean) iSurgeon2.surgeon$dispatch("788273871", new Object[]{this, aHEWidgetNode})).booleanValue() : !aHEWidgetNode.isChanged() ? !aHEWidgetNode.getStatInPrivateFlags(256) : false)) {
                aHEWidgetNode.setRealViewLayoutParam(view);
                aHEWidgetNode.bindEvent(aHERuntimeContext.q());
                aHEWidgetNode.setNeedRender(aHERuntimeContext.q());
            }
        } else if (aHEWidgetNode.getStatInPrivateFlags(256)) {
            aHEWidgetNode.setRealViewLayoutParam(view);
            aHEWidgetNode.bindEvent(aHERuntimeContext.q());
            aHEWidgetNode.setNeedRender(aHERuntimeContext.q());
            aHEWidgetNode.unsetStatFlag(256);
            if (aHEWidgetNode.getReferenceNode() != null) {
                aHEWidgetNode.getReferenceNode().unsetStatFlag(256);
            }
        }
        AHETraceUtil.c();
        List<AHEWidgetNode> children = aHEWidgetNode.getChildren();
        if (children != null) {
            for (int i11 = 0; i11 < aHEWidgetNode.getChildrenCount(); i11++) {
                b(aHERuntimeContext, children.get(i11), aHEWidgetNode2, view, i11, i10);
            }
        }
    }

    public final void b(AHERuntimeContext aHERuntimeContext, AHEWidgetNode aHEWidgetNode, AHEWidgetNode aHEWidgetNode2, View view, int i10, int i11) {
        Throwable th2;
        View view2;
        WeakReference<View> wRView;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1981581025")) {
            iSurgeon.surgeon$dispatch("1981581025", new Object[]{this, aHERuntimeContext, aHEWidgetNode, aHEWidgetNode2, view, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        try {
            System.nanoTime();
            boolean zE = AHETraceUtil.e();
            String str2 = CodeInputView.EMPTY_TEXT;
            if (zE && aHEWidgetNode != null) {
                if (i11 == 0) {
                    str = "AHE-Pipeline-RenderFlatten";
                } else {
                    str = i11 == 1 ? "AHE-SimplePipeline-RenderFlatten" : CodeInputView.EMPTY_TEXT;
                }
                AHETraceUtil.b(str, "-", aHEWidgetNode.getClass().getSimpleName());
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "47712542")) {
                view2 = (View) iSurgeon2.surgeon$dispatch("47712542", new Object[]{this, aHEWidgetNode});
            } else {
                view2 = null;
                if (aHEWidgetNode != null && (wRView = aHEWidgetNode.getWRView()) != null) {
                    view2 = wRView.get();
                }
            }
            if (view2 != null) {
                if (!(view2 instanceof AHESuspenseView)) {
                    if (view == null) {
                        view2.setTag(2131362120, aHEWidgetNode2);
                    }
                    view2.setTag(AHEWidgetNode.TAG_WIDGET_NODE, aHEWidgetNode);
                }
                try {
                    a(i11, view2, aHERuntimeContext, aHEWidgetNode, aHEWidgetNode2);
                    aHERuntimeContext = aHERuntimeContext;
                    AHETraceUtil.c();
                } catch (Throwable th3) {
                    th = th3;
                    aHERuntimeContext = aHERuntimeContext;
                    th2 = th;
                    if (aHERuntimeContext != null && aHERuntimeContext.f() != null && aHERuntimeContext.f().f5156c != null) {
                        h.a aVar = new h.a("Render", "Render_Fltten_Crash", 90003);
                        aVar.f5163e = n4.a.a(th2);
                        aHERuntimeContext.f().f5156c.add(aVar);
                    }
                    n4.a.b(th2);
                    AHETraceUtil.c();
                }
            }
            if (i11 == 0) {
                str2 = "AHE-Pipeline-CreateView";
            } else if (i11 == 1) {
                str2 = "AHE-SimplePipeline-CreateView";
            }
            AHETraceUtil.b(str2, "-", aHEWidgetNode.getClass().getSimpleName());
            View viewCreateView = aHEWidgetNode.createView(aHERuntimeContext.q());
            AHETraceUtil.c();
            if (viewCreateView == null && m4.a.w(aHEWidgetNode)) {
                return;
            }
            if (view == null) {
                viewCreateView.setTag(2131362120, aHEWidgetNode2);
            }
            try {
                a(i11, viewCreateView, aHERuntimeContext, aHEWidgetNode, aHEWidgetNode2);
                aHERuntimeContext = aHERuntimeContext;
                if (view != null && (view instanceof ViewGroup)) {
                    ((ViewGroup) view).addView(viewCreateView, i10);
                }
                AHETraceUtil.c();
            } catch (Throwable th4) {
                th = th4;
                aHERuntimeContext = aHERuntimeContext;
                th2 = th;
                if (aHERuntimeContext != null) {
                    h.a aVar2 = new h.a("Render", "Render_Fltten_Crash", 90003);
                    aVar2.f5163e = n4.a.a(th2);
                    aHERuntimeContext.f().f5156c.add(aVar2);
                }
                n4.a.b(th2);
                AHETraceUtil.c();
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final void c(int i10, View view, AHERuntimeContext aHERuntimeContext, AHEWidgetNode aHEWidgetNode, AHEWidgetNode aHEWidgetNode2) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-731341819")) {
            iSurgeon.surgeon$dispatch("-731341819", new Object[]{this, aHEWidgetNode, aHEWidgetNode2, view, aHERuntimeContext, Integer.valueOf(i10)});
            return;
        }
        int i11 = AHEWidgetNode.TAG_LAZY_WIDGET_NODE;
        AHEWidgetNode aHEWidgetNode3 = (AHEWidgetNode) view.getTag(i11);
        long jNanoTime = System.nanoTime();
        if (i10 == 0) {
            str = "AHE-Pipeline-RenderWt-diff";
        } else {
            str = i10 == 1 ? "AHE-SimplePipeline-RenderWt-diff" : null;
        }
        AHETraceUtil.b(str);
        this.f5045a.a(aHEWidgetNode2, aHEWidgetNode3);
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        e(aHERuntimeContext, "Detail_RenderWidget_Diff", jNanoTime2, AHEAppMonitor.c(jNanoTime2));
        AHETraceUtil.c();
        aHEWidgetNode2.setWRView(new WeakReference<>(view));
        long jNanoTime3 = System.nanoTime();
        b(aHERuntimeContext, aHEWidgetNode2, aHEWidgetNode, null, 0, i10);
        if (aHEWidgetNode2.getAccessibility() == 3) {
            view.setImportantForAccessibility(1);
        } else {
            view.setImportantForAccessibility(2);
        }
        view.setTag(i11, aHEWidgetNode2);
        if (aHEWidgetNode3 != null && aHEWidgetNode3.getParentWidget() != null) {
            aHEWidgetNode3.getParentWidget().replaceChild(aHEWidgetNode2, aHEWidgetNode3);
        }
        long jNanoTime4 = System.nanoTime() - jNanoTime3;
        e(aHERuntimeContext, "Detail_RenderWidget_Recursion_Render_WT", jNanoTime4, AHEAppMonitor.c(jNanoTime4));
    }

    public final View d(int i10, View view, AHERuntimeContext aHERuntimeContext, AHEWidgetNode aHEWidgetNode, AHEWidgetNode aHEWidgetNode2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2131795996")) {
            return (View) iSurgeon.surgeon$dispatch("-2131795996", new Object[]{this, aHEWidgetNode, aHEWidgetNode2, view, aHERuntimeContext, Integer.valueOf(i10)});
        }
        String str = null;
        if (aHEWidgetNode == null || aHEWidgetNode2 == null || view == null) {
            return null;
        }
        try {
            if (view instanceof AHESuspenseView) {
                c(i10, view, aHERuntimeContext, aHEWidgetNode, aHEWidgetNode2);
                return view;
            }
            int i11 = AHEWidgetNode.TAG_WIDGET_NODE;
            AHEWidgetNode aHEWidgetNode3 = (AHEWidgetNode) view.getTag(i11);
            long jNanoTime = System.nanoTime();
            if (i10 == 0) {
                str = "AHE-Pipeline-RenderWt-diff";
            } else if (i10 == 1) {
                str = "AHE-SimplePipeline-RenderWt-diff";
            }
            AHETraceUtil.b(str);
            this.f5045a.a(aHEWidgetNode2, aHEWidgetNode3);
            long jNanoTime2 = System.nanoTime() - jNanoTime;
            e(aHERuntimeContext, "Detail_RenderWidget_Diff", jNanoTime2, AHEAppMonitor.c(jNanoTime2));
            AHETraceUtil.c();
            aHEWidgetNode2.setWRView(new WeakReference<>(view));
            long jNanoTime3 = System.nanoTime();
            b(aHERuntimeContext, aHEWidgetNode2, aHEWidgetNode, null, 0, i10);
            if (aHEWidgetNode2.getAccessibility() == 3) {
                view.setImportantForAccessibility(1);
            } else {
                view.setImportantForAccessibility(2);
            }
            view.setTag(i11, aHEWidgetNode2);
            if (aHEWidgetNode3 != null && aHEWidgetNode3.getParentWidget() != null) {
                aHEWidgetNode3.getParentWidget().replaceChild(aHEWidgetNode2, aHEWidgetNode3);
            }
            long jNanoTime4 = System.nanoTime() - jNanoTime3;
            e(aHERuntimeContext, "Detail_RenderWidget_Recursion_Render_WT", jNanoTime4, AHEAppMonitor.c(jNanoTime4));
            return view;
        } catch (Exception e10) {
            n4.a.b(e10);
            if (aHERuntimeContext != null && aHERuntimeContext.f() != null && aHERuntimeContext.f().f5156c != null) {
                h.a aVar = new h.a("Pipeline_Detail", "Pipeline_Detail_Render_Detail", 90001);
                aVar.f5163e = "AHELayoutManager#renderWidget " + n4.a.a(e10);
                aHERuntimeContext.f().f5156c.add(aVar);
            }
            return view;
        }
    }

    public final void e(AHERuntimeContext aHERuntimeContext, String str, long j10, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "67787109")) {
            iSurgeon.surgeon$dispatch("67787109", new Object[]{this, aHERuntimeContext, str, Long.valueOf(j10), map});
            return;
        }
        try {
            AHEAppMonitor.l(3, aHERuntimeContext.m(), "Pipeline_Detail_Render_Detail", str, aHERuntimeContext.k(), map, j10);
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }
}
