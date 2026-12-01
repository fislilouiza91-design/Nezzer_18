package com.aliexpress.android.globalhouyi.layermanager;

import aj1.j;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.UiThread;
import androidx.core.app.q;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.Domain;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.factory.view.base.PopLayerBaseView;
import com.aliexpress.android.globalhouyi.layermanager.view.Canvas;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements c.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public LayerInfoOrderList a;
    public Canvas b;

    public final synchronized void a(ArrayList<PopRequest> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1421491347")) {
            iSurgeon.surgeon$dispatch("-1421491347", new Object[]{this, arrayList});
            return;
        }
        k30.a<c, PopRequest> aVarB = b(arrayList);
        for (c cVar : aVarB.b().keySet()) {
            cVar.b(aVarB.a(cVar));
        }
        i();
    }

    public final k30.a<c, PopRequest> b(ArrayList<PopRequest> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1002568534")) {
            return (k30.a) iSurgeon.surgeon$dispatch("-1002568534", new Object[]{this, arrayList});
        }
        k30.a<c, PopRequest> aVar = new k30.a<>();
        for (PopRequest popRequest : arrayList) {
            aVar.c(this.a.findLayerInfoByLevel(((b) popRequest.j()).e), popRequest);
        }
        return aVar;
    }

    public final synchronized void c(ArrayList<PopRequest> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1201873545")) {
            iSurgeon.surgeon$dispatch("1201873545", new Object[]{this, arrayList});
            return;
        }
        k30.a<c, PopRequest> aVarB = b(arrayList);
        for (c cVar : aVarB.b().keySet()) {
            cVar.l(aVarB.a(cVar).get(0));
        }
        i();
    }

    public final int d(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1114324252") ? ((Integer) iSurgeon.surgeon$dispatch("1114324252", new Object[]{this, popRequest})).intValue() : this.a.findLayerInfoByLevel(((b) popRequest.j()).e).o();
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "595398241")) {
            iSurgeon.surgeon$dispatch("595398241", new Object[]{this});
            return;
        }
        Iterator<c> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().p();
        }
    }

    public final void f(PopRequest popRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "14166004")) {
            iSurgeon.surgeon$dispatch("14166004", new Object[]{this, popRequest});
        }
    }

    public final synchronized void g(ArrayList<PopRequest> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-417589527")) {
            iSurgeon.surgeon$dispatch("-417589527", new Object[]{this, arrayList});
            return;
        }
        k30.a<c, PopRequest> aVarB = b(arrayList);
        for (c cVar : aVarB.b().keySet()) {
            cVar.r(aVarB.a(cVar));
        }
        i();
    }

    public final void h(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "835204648")) {
            iSurgeon.surgeon$dispatch("835204648", new Object[]{this, canvas});
        } else {
            this.b = canvas;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0235  */
    /* JADX WARN: Code duplicated, block: B:110:0x020c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:97:0x022e  */
    @UiThread
    public final void i() {
        boolean zBooleanValue;
        ViewGroup viewGroupX;
        ViewGroup viewGroup;
        ISurgeon iSurgeon;
        BaseConfigItem baseConfigItem;
        BaseConfigItem baseConfigItemW;
        BaseConfigItem baseConfigItemW2;
        a aVar = this;
        int i = 2;
        char c = 0;
        boolean z = true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2021356712")) {
            iSurgeon2.surgeon$dispatch("2021356712", new Object[]{aVar});
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        Canvas canvas = InstrumentAPI.support(iSurgeon3, "442354258") ? (Canvas) iSurgeon3.surgeon$dispatch("442354258", new Object[]{aVar}) : aVar.b;
        if (canvas == null) {
            f.f("%s. updateCanvas ,but lose canvas.", aVar.toString());
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "2094972494")) {
            zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("2094972494", new Object[0])).booleanValue();
        } else {
            try {
                zBooleanValue = PopLayer.m() != null && PopLayer.m().z();
            } catch (Throwable th) {
                f.h("CanvasViewModel.isRemoveOnlyOwnLayerViewEnabled.error.", th);
            }
        }
        for (c cVar : aVar.a) {
            if (cVar.n()) {
                View viewTryRemoveView = canvas.tryRemoveView(cVar.j(), cVar.i());
                cVar.t(null);
                if (cVar.e().g() == null) {
                    cVar.e().r(viewTryRemoveView);
                }
            } else if (cVar.m()) {
                if (zBooleanValue) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-2101261776")) {
                        Object[] objArr = new Object[3];
                        objArr[c] = aVar;
                        objArr[z ? 1 : 0] = canvas;
                        objArr[i] = cVar;
                        iSurgeon5.surgeon$dispatch("-2101261776", objArr);
                    } else {
                        PopRequest popRequestE = cVar.e();
                        if (popRequestE == null || popRequestE.g() == null) {
                            canvas.tryRemoveViewIfMatch(cVar.j(), cVar.i(), cVar.d());
                        } else {
                            canvas.tryRemoveView(cVar.j(), cVar.i());
                        }
                        cVar.s(null);
                    }
                } else {
                    canvas.tryRemoveView(cVar.j(), cVar.i());
                }
                cVar.t(null);
                if (cVar.e() == null || cVar.e().g() == null) {
                    cVar.c();
                    aVar = this;
                    i = 2;
                    c = 0;
                    z = true;
                } else {
                    View viewG = cVar.e().g();
                    if (viewG != null) {
                        PopRequest popRequestE2 = cVar.e();
                        if ((popRequestE2 instanceof k) && (baseConfigItemW2 = ((k) popRequestE2).w()) != null && "level4".equals(baseConfigItemW2.layerType)) {
                            baseConfigItemW2.enableFullScreenInImmersive = z;
                        }
                        boolean z2 = t30.k.l(popRequestE2.f.get()) && !popRequestE2.a();
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "-1487062647")) {
                            Object[] objArr2 = new Object[i];
                            objArr2[0] = aVar;
                            objArr2[1] = cVar;
                            viewGroup = (ViewGroup) iSurgeon6.surgeon$dispatch("-1487062647", objArr2);
                        } else {
                            PopRequest popRequestE3 = cVar.e();
                            if (popRequestE3 instanceof k) {
                                viewGroupX = ((k) popRequestE3).x();
                                if (viewGroupX == null) {
                                    try {
                                        String str = ((k) popRequestE3).w().embedToContainer;
                                        if (!TextUtils.isEmpty(str)) {
                                            Activity activity = popRequestE3.f.get();
                                            View viewFindViewById = activity.findViewById(activity.getResources().getIdentifier(str, "id", activity.getPackageName()));
                                            if (viewFindViewById instanceof ViewGroup) {
                                                ((k) popRequestE3).G((ViewGroup) viewFindViewById);
                                                viewGroup = (ViewGroup) viewFindViewById;
                                            }
                                        }
                                    } catch (Exception e) {
                                        HashMap mapB = androidx.appcompat.widget.k.b("popTrackTag", "true");
                                        q.d(e, new StringBuilder(), InitSecurityBridge.BLANK_STRING, mapB, "errorMsg");
                                        j.g("CanvasViewModel_tryGetEmbedContainer_Error", mapB);
                                    }
                                    viewGroupX = null;
                                }
                            } else {
                                viewGroupX = null;
                            }
                            cVar.t(viewGroupX);
                            int iJ = cVar.j();
                            iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-62676361")) {
                                baseConfigItemW = (BaseConfigItem) iSurgeon.surgeon$dispatch("-62676361", new Object[]{this, popRequestE2});
                            } else {
                                try {
                                    baseConfigItemW = ((k) popRequestE2).w();
                                } catch (Exception e2) {
                                    HashMap mapB2 = androidx.appcompat.widget.k.b("popTrackTag", "true");
                                    q.d(e2, new StringBuilder(), InitSecurityBridge.BLANK_STRING, mapB2, "errorMsg");
                                    j.g("CanvasViewModel_getBaseConfigItem_Error", mapB2);
                                    baseConfigItem = null;
                                }
                            }
                            baseConfigItem = baseConfigItemW;
                            canvas.addViewByLevel(r1, iJ, z2, viewGroupX, baseConfigItem);
                            if (zBooleanValue) {
                                cVar.s(viewG);
                            }
                            if (viewG instanceof PopLayerBaseView) {
                                ((PopLayerBaseView) viewG).onViewUIAdded();
                            }
                            k30.b.a(popRequestE2, PopRequest.Status.SHOWING);
                            cVar.u();
                            f.f("%s. add Layer {level:%s}.", toString(), Integer.valueOf(cVar.j()));
                            cVar.c();
                            aVar = this;
                            i = 2;
                            c = 0;
                            z = true;
                        }
                        viewGroupX = viewGroup;
                        cVar.t(viewGroupX);
                        int iJ2 = cVar.j();
                        iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-62676361")) {
                            baseConfigItemW = (BaseConfigItem) iSurgeon.surgeon$dispatch("-62676361", new Object[]{this, popRequestE2});
                        } else {
                            baseConfigItemW = ((k) popRequestE2).w();
                        }
                        baseConfigItem = baseConfigItemW;
                        canvas.addViewByLevel(r1, iJ2, z2, viewGroupX, baseConfigItem);
                        if (zBooleanValue) {
                            cVar.s(viewG);
                        }
                        if (viewG instanceof PopLayerBaseView) {
                            ((PopLayerBaseView) viewG).onViewUIAdded();
                        }
                        k30.b.a(popRequestE2, PopRequest.Status.SHOWING);
                        cVar.u();
                        f.f("%s. add Layer {level:%s}.", toString(), Integer.valueOf(cVar.j()));
                        cVar.c();
                        aVar = this;
                        i = 2;
                        c = 0;
                        z = true;
                    }
                }
            }
            aVar = this;
            i = 2;
            c = 0;
            z = true;
        }
    }

    public final void j(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2106183355")) {
            iSurgeon.surgeon$dispatch("2106183355", new Object[]{this, kVar});
            return;
        }
        c cVarFindLayerInfoByLevel = this.a.findLayerInfoByLevel(((b) kVar.j()).e);
        if (cVarFindLayerInfoByLevel.e() != kVar) {
            f.f("%s.viewReadyNotify=>request not match!", toString());
            return;
        }
        f.f("%s.viewReadyNotify=>readyToShow!", toString());
        cVarFindLayerInfoByLevel.q();
        i();
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1613239709")) {
            return (String) iSurgeon.surgeon$dispatch("-1613239709", new Object[]{this});
        }
        return "CanvasViewModel{mDomain=" + Domain.toString(2) + "}";
    }
}
