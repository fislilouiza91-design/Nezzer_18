package com.ahe.android.hybridengine.eventchain;

import android.text.TextUtils;
import android.view.View;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.FalcoBusinessSpan;
import com.taobao.analysis.v3.FalcoContainerSpan;
import com.taobao.analysis.v3.FalcoStage;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<View> f5080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference<AHERuntimeContext> f5081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference<AKAbilityRuntimeContext> f5082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WeakReference<g> f5083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f5084e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FalcoBusinessSpan f5087h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FalcoContainerSpan f5088i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FalcoStage f5089j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.ahe.android.hybridengine.monitor.i f5092m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.ahe.android.hybridengine.monitor.g f5093n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5085f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5086g = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f5090k = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicInteger f5091l = new AtomicInteger(0);

    public final void A(com.ahe.android.hybridengine.monitor.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1722914335")) {
            iSurgeon.surgeon$dispatch("-1722914335", new Object[]{this, gVar});
        } else {
            this.f5093n = gVar;
        }
    }

    public final void B(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "812041273")) {
            iSurgeon.surgeon$dispatch("812041273", new Object[]{this, str});
        } else {
            this.f5090k = str;
        }
    }

    public final void C(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1143279889")) {
            iSurgeon.surgeon$dispatch("-1143279889", new Object[]{this, fVar});
        } else {
            this.f5084e = fVar;
        }
    }

    public final void D(FalcoStage falcoStage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "377908846")) {
            iSurgeon.surgeon$dispatch("377908846", new Object[]{this, falcoStage});
        } else {
            this.f5089j = falcoStage;
        }
    }

    public final void E(com.ahe.android.hybridengine.monitor.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1024809919")) {
            iSurgeon.surgeon$dispatch("1024809919", new Object[]{this, iVar});
        } else {
            this.f5092m = iVar;
        }
    }

    public final void F(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1497140909")) {
            iSurgeon.surgeon$dispatch("1497140909", new Object[]{this, view});
        } else {
            this.f5080a = new WeakReference<>(view);
        }
    }

    public final void G() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-539497537")) {
            iSurgeon.surgeon$dispatch("-539497537", new Object[]{this});
            return;
        }
        int i10 = this.f5086g;
        if (i10 > 0) {
            this.f5086g = i10 - 1;
        }
        b5.a.g("subReferenceCount ", Integer.valueOf(this.f5086g));
    }

    public final void H() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2098765607")) {
            iSurgeon.surgeon$dispatch("2098765607", new Object[]{this});
            return;
        }
        WeakReference<AHERuntimeContext> weakReference = this.f5081b;
        AHERuntimeContext aHERuntimeContextF = weakReference == null ? null : weakReference.get();
        if (aHERuntimeContextF == null) {
            aHERuntimeContextF = f();
        }
        if (aHERuntimeContextF != null) {
            aHERuntimeContextF.u0(this.f5084e);
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2001346430")) {
            iSurgeon.surgeon$dispatch("2001346430", new Object[]{this});
            return;
        }
        int i10 = this.f5086g + 1;
        this.f5086g = i10;
        b5.a.g("addReferenceCount ", Integer.valueOf(i10));
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1574345267")) {
            iSurgeon.surgeon$dispatch("-1574345267", new Object[]{this});
        } else {
            this.f5085f = true;
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1612889042")) {
            iSurgeon.surgeon$dispatch("1612889042", new Object[]{this});
        } else {
            this.f5086g = 0;
            b5.a.g("clearReferenceCount ", 0);
        }
    }

    public final b d(String str, String str2) {
        c cVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-495194354")) {
            return (b) iSurgeon.surgeon$dispatch("-495194354", new Object[]{this, str, str2});
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            b5.a.f("AHEEventChainContext", "getAtomicNode : eventchain name  or atomic name is null");
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1320293156")) {
            cVarA = (c) iSurgeon2.surgeon$dispatch("1320293156", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                b5.a.f("AHEEventChainContext", "getEventChain : eventchain name is null");
            } else {
                i iVarM = m();
                if (iVarM != null) {
                    cVarA = iVarM.a(str);
                }
            }
            cVarA = null;
        }
        if (cVarA == null) {
            return null;
        }
        return cVarA.a(str2);
    }

    public final AHERuntimeContext e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1484858170")) {
            return (AHERuntimeContext) iSurgeon.surgeon$dispatch("1484858170", new Object[]{this});
        }
        WeakReference<AHERuntimeContext> weakReference = this.f5081b;
        AHERuntimeContext aHERuntimeContextF = weakReference == null ? null : weakReference.get();
        if (aHERuntimeContextF == null) {
            aHERuntimeContextF = f();
        }
        if (aHERuntimeContextF != null && aHERuntimeContextF.x() == null) {
            aHERuntimeContextF.u0(this.f5084e);
        }
        return aHERuntimeContextF;
    }

    public final AHERuntimeContext f() {
        AHEWidgetNode aHEWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1087854510")) {
            return (AHERuntimeContext) iSurgeon.surgeon$dispatch("1087854510", new Object[]{this});
        }
        WeakReference<View> weakReference = this.f5080a;
        if (weakReference == null || weakReference.get() == null || (aHEWidgetNode = (AHEWidgetNode) this.f5080a.get().getTag(AHEWidgetNode.TAG_WIDGET_NODE)) == null || aHEWidgetNode.getReferenceNode() == null) {
            return null;
        }
        return aHEWidgetNode.getReferenceNode().getAHERuntimeContext();
    }

    public final AKAbilityEngine g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404903344")) {
            return (AKAbilityEngine) iSurgeon.surgeon$dispatch("1404903344", new Object[]{this});
        }
        WeakReference<g> weakReference = this.f5083d;
        if (weakReference != null && weakReference.get() != null) {
            return this.f5083d.get().j();
        }
        b5.a.f("AHEEventChainContext", "getAbilityEngine : AHEEventChainManager is null");
        return null;
    }

    public final AKAbilityRuntimeContext h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "121698822")) {
            return (AKAbilityRuntimeContext) iSurgeon.surgeon$dispatch("121698822", new Object[]{this});
        }
        WeakReference<AKAbilityRuntimeContext> weakReference = this.f5082c;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final int i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1575612474") ? ((Integer) iSurgeon.surgeon$dispatch("1575612474", new Object[]{this})).intValue() : this.f5091l.getAndIncrement();
    }

    public final FalcoBusinessSpan j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2131456979") ? (FalcoBusinessSpan) iSurgeon.surgeon$dispatch("-2131456979", new Object[]{this}) : this.f5087h;
    }

    public final FalcoContainerSpan k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "133144131") ? (FalcoContainerSpan) iSurgeon.surgeon$dispatch("133144131", new Object[]{this}) : this.f5088i;
    }

    public final com.ahe.android.hybridengine.monitor.g l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1469875693") ? (com.ahe.android.hybridengine.monitor.g) iSurgeon.surgeon$dispatch("-1469875693", new Object[]{this}) : this.f5093n;
    }

    public final i m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1293892103")) {
            return (i) iSurgeon.surgeon$dispatch("-1293892103", new Object[]{this});
        }
        AHERuntimeContext aHERuntimeContextE = e();
        if (aHERuntimeContextE == null || aHERuntimeContextE.b0() == null || aHERuntimeContextE.b0().queryRootWidgetNode() == null) {
            return null;
        }
        return aHERuntimeContextE.b0().queryRootWidgetNode().getAHEEventChains();
    }

    public final String n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1660282437")) {
            return (String) iSurgeon.surgeon$dispatch("1660282437", new Object[]{this});
        }
        return TextUtils.isEmpty(this.f5090k) ? CodeInputView.EMPTY_TEXT : this.f5090k;
    }

    public final f o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1347100247") ? (f) iSurgeon.surgeon$dispatch("1347100247", new Object[]{this}) : this.f5084e;
    }

    public final FalcoStage p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1496851350") ? (FalcoStage) iSurgeon.surgeon$dispatch("-1496851350", new Object[]{this}) : this.f5089j;
    }

    public final com.ahe.android.hybridengine.monitor.i q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-342947661") ? (com.ahe.android.hybridengine.monitor.i) iSurgeon.surgeon$dispatch("-342947661", new Object[]{this}) : this.f5092m;
    }

    public final int r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-837461326") ? ((Integer) iSurgeon.surgeon$dispatch("-837461326", new Object[]{this})).intValue() : this.f5091l.get();
    }

    public final int s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-69359268")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-69359268", new Object[]{this})).intValue();
        }
        b5.a.g("getReferenceCount ", Integer.valueOf(this.f5086g));
        return this.f5086g;
    }

    public final boolean t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2132661433") ? ((Boolean) iSurgeon.surgeon$dispatch("-2132661433", new Object[]{this})).booleanValue() : this.f5085f;
    }

    public final void u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-894015450")) {
            iSurgeon.surgeon$dispatch("-894015450", new Object[]{this});
        } else {
            this.f5091l.set(0);
        }
    }

    public final void v(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1284607414")) {
            iSurgeon.surgeon$dispatch("-1284607414", new Object[]{this, gVar});
        } else {
            this.f5083d = new WeakReference<>(gVar);
        }
    }

    public final void w(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1787439872")) {
            iSurgeon.surgeon$dispatch("1787439872", new Object[]{this, aHERuntimeContext});
        } else {
            this.f5081b = new WeakReference<>(aHERuntimeContext);
        }
    }

    public final void x(j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1607018322")) {
            iSurgeon.surgeon$dispatch("1607018322", new Object[]{this, jVar});
        } else {
            this.f5082c = new WeakReference<>(jVar);
        }
    }

    public final void y(FalcoBusinessSpan falcoBusinessSpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1041635761")) {
            iSurgeon.surgeon$dispatch("1041635761", new Object[]{this, falcoBusinessSpan});
        } else {
            this.f5087h = falcoBusinessSpan;
        }
    }

    public final void z(FalcoContainerSpan falcoContainerSpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1418372195")) {
            iSurgeon.surgeon$dispatch("1418372195", new Object[]{this, falcoContainerSpan});
        } else {
            this.f5088i = falcoContainerSpan;
        }
    }
}
