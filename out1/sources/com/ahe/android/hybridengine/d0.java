package com.ahe.android.hybridengine;

import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d0 extends AHERenderPipelineBase implements j6.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d5.b f5050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f5051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f5052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c0 f5053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l0 f5054i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final y0 f5055j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final WeakReference<u> f5056k;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j6.a f5057a;

        public a(j6.a aVar) {
            this.f5057a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-798028790")) {
                iSurgeon.surgeon$dispatch("-798028790", new Object[]{this});
            } else {
                d0.this.l(this.f5057a);
            }
        }
    }

    public d0(g gVar, l0 l0Var) {
        super(gVar);
        this.f5051f = new q0();
        this.f5052g = new o();
        this.f5053h = new c0();
        this.f5055j = new y0();
        AHEngine aHEngineE = gVar.e();
        if (aHEngineE == null) {
            return;
        }
        this.f5050e = aHEngineE.f4891p;
        this.f5054i = l0Var;
        WeakReference weakReference = new WeakReference(aHEngineE.f4890o);
        this.f5056k = new WeakReference<>(aHEngineE.f4893r);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-272659243")) {
            iSurgeon.surgeon$dispatch("-272659243", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        j6.b bVar = InstrumentAPI.support(iSurgeon2, "-1240617905") ? (j6.b) iSurgeon2.surgeon$dispatch("-1240617905", new Object[]{this}) : (j6.b) weakReference.get();
        if (bVar != null) {
            bVar.d(this);
        }
    }

    @Override // j6.d
    public final void a(j6.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-269149104")) {
            iSurgeon.surgeon$dispatch("-269149104", new Object[]{this, aVar});
            return;
        }
        if ((aVar instanceof j6.c ? ((j6.c) aVar).f14215e : false) && Thread.currentThread() == Looper.getMainLooper().getThread()) {
            l(aVar);
        } else {
            s5.c.d();
            s5.c.m(new a(aVar));
        }
    }

    public final boolean f(AHERenderOptions aHERenderOptions) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-304138535")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-304138535", new Object[]{this, aHERenderOptions})).booleanValue();
        }
        return aHERenderOptions.f() == 1 && aHERenderOptions.k();
    }

    public final AHEWidgetNode g(View view, AHEWidgetNode aHEWidgetNode, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1325559669")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("1325559669", new Object[]{this, view, aHEWidgetNode, aHERuntimeContext});
        }
        if (view == null) {
            return aHEWidgetNode;
        }
        if (aHEWidgetNode == null) {
            return null;
        }
        Object tag = view.getTag(2131362120);
        if (tag == null || !(tag instanceof AHEWidgetNode)) {
            view.setTag(2131362120, aHEWidgetNode);
            return aHEWidgetNode;
        }
        AHEWidgetNode aHEWidgetNode2 = (AHEWidgetNode) tag;
        aHEWidgetNode2.printTreeStructure();
        aHEWidgetNode.printTreeStructure();
        AHEWidgetNode aHEWidgetNodeB = this.f5055j.b(aHEWidgetNode2, aHEWidgetNode, aHERuntimeContext);
        aHEWidgetNodeB.printTreeStructure();
        view.setTag(2131362120, aHEWidgetNodeB);
        return aHEWidgetNodeB;
    }

    public final void h(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1397377518")) {
            iSurgeon.surgeon$dispatch("1397377518", new Object[]{this, aHERuntimeContext});
            return;
        }
        if (aHERuntimeContext == null) {
            return;
        }
        try {
            AHETemplateItem aHETemplateItemK = aHERuntimeContext.k();
            if (this.f4912a == null || j() == null || aHETemplateItemK == null) {
                return;
            }
            j().d(aHETemplateItemK);
            k(aHERuntimeContext);
        } catch (Exception e10) {
            if (AHEngine.y()) {
                e10.printStackTrace();
            }
        }
    }

    public final u i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1870292057")) {
            return (u) iSurgeon.surgeon$dispatch("-1870292057", new Object[]{this});
        }
        WeakReference<u> weakReference = this.f5056k;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final l0 j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1035859665") ? (l0) iSurgeon.surgeon$dispatch("-1035859665", new Object[]{this}) : this.f5054i;
    }

    public final void k(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-414949858")) {
            iSurgeon.surgeon$dispatch("-414949858", new Object[]{this, aHERuntimeContext, 1000});
            return;
        }
        d5.b bVar = this.f5050e;
        if (bVar == null || aHERuntimeContext == null) {
            return;
        }
        d5.f fVar = new d5.f();
        fVar.f12788a = aHERuntimeContext.k();
        fVar.f12791d = aHERuntimeContext.l();
        fVar.f12789b = aHERuntimeContext.t();
        fVar.f12790c = 1000;
        bVar.e(fVar);
    }

    public final void l(j6.a aVar) {
        AHERuntimeContext aHERuntimeContext;
        AHERootView aHERootViewT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864716136")) {
            iSurgeon.surgeon$dispatch("864716136", new Object[]{this, aVar});
            return;
        }
        if (aVar == null || !(aVar instanceof j6.c)) {
            return;
        }
        j6.c cVar = (j6.c) aVar;
        AHEWidgetNode aHEWidgetNode = aVar.f14208a;
        if (androidx.fragment.app.g0.b(aHEWidgetNode) && aHEWidgetNode != null && (aHERuntimeContext = aHEWidgetNode.getAHERuntimeContext()) != null && aHERuntimeContext.f4874r.f5133c == 0 && (aHERootViewT = aHERuntimeContext.T()) != null && aHERuntimeContext.k().equals(aHERootViewT.mTemplateItem) && aHERuntimeContext.t() == aHERootViewT.data) {
            AHERuntimeContext aHERuntimeContextB = aHEWidgetNode.getAHERuntimeContext().b(aHEWidgetNode);
            aHERuntimeContextB.f4872p = cVar.f14214d;
            AHERenderOptions aHERenderOptionsA = new AHERenderOptions.a().e(true).b(cVar.f14213c).k(aHERuntimeContext.U()).c(aHERuntimeContext.S()).i(8).a();
            if (aHERuntimeContextB.h0()) {
                aHEWidgetNode.updateRefreshType(1);
            }
            n(aHEWidgetNode, aHERootViewT.getFlattenWidgetNode(), aHERootViewT, aHERuntimeContextB, aHERenderOptionsA);
        }
    }

    public final f0<AHERootView> m(AHERootView aHERootView, AHERuntimeContext aHERuntimeContext, int i10, AHERenderOptions aHERenderOptions) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-177242030")) {
            return (f0) iSurgeon.surgeon$dispatch("-177242030", new Object[]{this, aHERootView, aHERuntimeContext, Integer.valueOf(i10), aHERenderOptions});
        }
        if (aHERootView == null) {
            return null;
        }
        b5.b.a("开始渲染 tpl: " + aHERuntimeContext.Z() + " renderType: " + aHERenderOptions.f() + " isControlEvent: " + aHERenderOptions.l());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-228276484")) {
            iSurgeon2.surgeon$dispatch("-228276484", new Object[]{this, aHERootView});
        } else {
            try {
                k4.a bindingXManager = aHERootView.getBindingXManager();
                if (bindingXManager != null) {
                    bindingXManager.k(aHERootView);
                }
            } catch (Exception e10) {
                n4.a.b(e10);
                h hVar = new h(b());
                hVar.f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Reset_Bindingx", 40008, n4.a.a(e10)));
                AHEAppMonitor.h(hVar);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1352653393")) {
            iSurgeon3.surgeon$dispatch("-1352653393", new Object[]{this, aHERootView});
        } else {
            try {
                com.ahe.android.hybridengine.animation.a aHEAnimationManager = aHERootView.getAHEAnimationManager();
                if (aHEAnimationManager != null) {
                    aHEAnimationManager.o(aHERootView);
                }
            } catch (Exception e11) {
                n4.a.b(e11);
                h hVar2 = new h(b());
                hVar2.f5156c.add(new h.a("Pipeline", "AHE_Animation_W3C_Reset_Crash", 121007, n4.a.a(e11)));
                AHEAppMonitor.h(hVar2);
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "138254593")) {
            iSurgeon4.surgeon$dispatch("138254593", new Object[]{this, aHERootView});
        } else {
            aHERootView.clearLazy();
        }
        aHERootView.resetTrackState();
        aHERootView.data = aHERuntimeContext.t();
        aHERootView.setPosition(i10);
        aHERootView.parentWidthSpec = aHERenderOptions.j();
        aHERootView.parentHeightSpec = aHERenderOptions.b();
        aHERootView.mTemplateItem = aHERuntimeContext.k();
        aHERootView.setAHERuntimeContext(aHERuntimeContext);
        View viewN = n(null, aHERootView.getFlattenWidgetNode(), aHERootView, aHERuntimeContext, aHERenderOptions);
        f0<AHERootView> f0Var = new f0<>();
        if (viewN != null && (viewN instanceof AHERootView)) {
            f0Var.f((AHERootView) viewN);
        }
        f0Var.d(aHERuntimeContext.f());
        return f0Var;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 31881. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final android.view.View n(com.ahe.android.hybridengine.widget.AHEWidgetNode r61, com.ahe.android.hybridengine.widget.AHEWidgetNode r62, com.ahe.android.hybridengine.AHERootView r63, com.ahe.android.hybridengine.AHERuntimeContext r64, com.ahe.android.hybridengine.AHERenderOptions r65) {
        /*
            Method dump skipped, instruction units count: 3188
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ahe.android.hybridengine.d0.n(com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.AHERootView, com.ahe.android.hybridengine.AHERuntimeContext, com.ahe.android.hybridengine.AHERenderOptions):android.view.View");
    }

    public final void o(AHERuntimeContext aHERuntimeContext, String str, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1018047574")) {
            iSurgeon.surgeon$dispatch("1018047574", new Object[]{this, aHERuntimeContext, str, Long.valueOf(j10)});
            return;
        }
        if (aHERuntimeContext != null) {
            try {
                if (aHERuntimeContext.L() != null) {
                    aHERuntimeContext.L().setTag(str, Float.valueOf((System.nanoTime() - j10) / 1000000.0f));
                }
            } catch (Throwable th2) {
                n4.a.b(th2);
            }
        }
    }

    public final void p(h hVar, int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1209718977")) {
            iSurgeon.surgeon$dispatch("-1209718977", new Object[]{this, hVar, "Pipeline_Render", Integer.valueOf(i10), str, null, Boolean.FALSE});
        } else {
            if (hVar == null || hVar.f5156c == null) {
                return;
            }
            h.a aVar = new h.a("Pipeline", "Pipeline_Render", i10);
            aVar.f5163e = str;
            hVar.f5156c.add(aVar);
        }
    }

    public final void q(AHERuntimeContext aHERuntimeContext, String str, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "668084944")) {
            iSurgeon.surgeon$dispatch("668084944", new Object[]{this, aHERuntimeContext, str, Long.valueOf(j10), null});
            return;
        }
        try {
            AHEAppMonitor.l(1, aHERuntimeContext.f4874r.f5134d, "Pipeline", str, aHERuntimeContext.k(), AHEAppMonitor.c(j10), j10);
        } catch (Exception e10) {
            if (AHEngine.y()) {
                e10.printStackTrace();
            }
        }
    }

    public final void r(AHERuntimeContext aHERuntimeContext, AHEWidgetNode aHEWidgetNode, AHEWidgetNode aHEWidgetNode2, AHEWidgetNode aHEWidgetNode3) {
        String jSONString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-913502469")) {
            iSurgeon.surgeon$dispatch("-913502469", new Object[]{this, aHERuntimeContext, aHEWidgetNode, aHEWidgetNode2, aHEWidgetNode3});
            return;
        }
        if (aHERuntimeContext == null) {
            return;
        }
        h hVarF = aHERuntimeContext.f();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1670417032") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1670417032", new Object[]{this, hVarF})).booleanValue() : false) {
            String name = Thread.currentThread().getName();
            String str = this.f4913b;
            if (aHEWidgetNode != null) {
                String treeInfo = aHEWidgetNode.toTreeInfo();
                StringBuilder sbC = ag0.i.c("<", str, "|", name, "> originTree: ");
                sbC.append(treeInfo);
                b5.b.a(sbC.toString());
                if (AHEngine.y()) {
                    b5.a.i("ReportMeasureFlattenError", android.taobao.windvane.embed.a.c("originTree: ", treeInfo));
                }
            }
            if (aHEWidgetNode2 != null) {
                String treeInfo2 = aHEWidgetNode2.toTreeInfo();
                StringBuilder sbC2 = ag0.i.c("<", str, "|", name, "> deepCloneOriginTree: ");
                sbC2.append(treeInfo2);
                b5.b.a(sbC2.toString());
                if (AHEngine.y()) {
                    b5.a.i("ReportMeasureFlattenError", android.taobao.windvane.embed.a.c("deepCloneOriginTree: ", treeInfo2));
                }
            }
            if (aHEWidgetNode3 != null) {
                String treeInfo3 = aHEWidgetNode3.toTreeInfo();
                StringBuilder sbC3 = ag0.i.c("<", str, "|", name, "> parsedTree: ");
                sbC3.append(treeInfo3);
                b5.b.a(sbC3.toString());
                if (AHEngine.y()) {
                    b5.a.i("ReportMeasureFlattenError", android.taobao.windvane.embed.a.c("parsedTree: ", treeInfo3));
                }
            }
            AHELongSparseArray<com.ahe.android.hybridengine.widget.u> aHELongSparseArray = aHERuntimeContext.f4874r.f5135e;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-633390745")) {
                jSONString = (String) iSurgeon3.surgeon$dispatch("-633390745", new Object[]{this, aHELongSparseArray});
            } else if (aHELongSparseArray == null) {
                jSONString = null;
            } else {
                JSONObject jSONObject = new JSONObject();
                for (int i10 = 0; i10 < aHELongSparseArray.size(); i10++) {
                    jSONObject.put(String.valueOf(aHELongSparseArray.keyAt(i10)), (Object) aHELongSparseArray.valueAt(i10).getClass().getName());
                }
                jSONString = jSONObject.toJSONString();
            }
            if (TextUtils.isEmpty(jSONString)) {
                return;
            }
            StringBuilder sbC4 = ag0.i.c("<", str, "|", name, "> widgetNodeMapInfo: ");
            sbC4.append(jSONString);
            b5.b.a(sbC4.toString());
            if (AHEngine.y()) {
                b5.a.i("ReportMeasureFlattenError", android.taobao.windvane.embed.a.c("widgetNodeMapInfo: ", jSONString));
            }
        }
    }
}
