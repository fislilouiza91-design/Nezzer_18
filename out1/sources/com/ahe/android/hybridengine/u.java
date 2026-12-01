package com.ahe.android.hybridengine;

import android.text.TextUtils;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u extends com.ahe.android.hybridengine.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.collection.f<String, a> f5340d;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AHEWidgetNode f5341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public h f5342b;

        public final boolean a() {
            ArrayList arrayList;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1993255086")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1993255086", new Object[]{this})).booleanValue();
            }
            h hVar = this.f5342b;
            return (hVar == null || (arrayList = hVar.f5156c) == null || arrayList.size() <= 0) ? false : true;
        }
    }

    public final a d(AHEWidgetNode aHEWidgetNode, h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-618083532")) {
            return (a) iSurgeon.surgeon$dispatch("-618083532", new Object[]{this, aHEWidgetNode, hVar});
        }
        a aVar = new a();
        aVar.f5341a = aHEWidgetNode;
        aVar.f5342b = hVar;
        return aVar;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "466588280")) {
            iSurgeon.surgeon$dispatch("466588280", new Object[]{this});
        } else {
            this.f5340d.evictAll();
        }
    }

    public final a f(AHERuntimeContext aHERuntimeContext) {
        androidx.collection.f<String, a> fVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2114423417")) {
            return (a) iSurgeon.surgeon$dispatch("2114423417", new Object[]{this, aHERuntimeContext});
        }
        String strN = aHERuntimeContext.n();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1811190789")) {
            return (a) iSurgeon2.surgeon$dispatch("-1811190789", new Object[]{this, strN});
        }
        if (!this.f4912a.y() || TextUtils.isEmpty(strN) || (fVar = this.f5340d) == null) {
            return null;
        }
        return fVar.get(strN);
    }

    public final boolean g(AHEWidgetNode aHEWidgetNode, AHERenderOptions aHERenderOptions) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-692437035")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-692437035", new Object[]{this, aHEWidgetNode, aHERenderOptions})).booleanValue();
        }
        return (!this.f4912a.y() || aHERenderOptions.l() || (aHEWidgetNode != null && aHEWidgetNode.getParentWidget() != null) || aHERenderOptions.f() == 1 || aHERenderOptions.f() == 2) ? false : true;
    }

    public final void h(AHERuntimeContext aHERuntimeContext, a aVar) {
        androidx.collection.f<String, a> fVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1930462670")) {
            iSurgeon.surgeon$dispatch("1930462670", new Object[]{this, aHERuntimeContext, aVar});
            return;
        }
        String strN = aHERuntimeContext.n();
        if (!this.f4912a.y() || TextUtils.isEmpty(strN) || (fVar = this.f5340d) == null) {
            return;
        }
        fVar.put(strN, aVar);
    }

    public final AHEWidgetNode i(AHERuntimeContext aHERuntimeContext, AHERootView aHERootView) {
        AHEWidgetNode aHEWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-110716140")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-110716140", new Object[]{this, aHERuntimeContext, aHERootView});
        }
        try {
            a aVarF = f(aHERuntimeContext);
            if (aVarF != null && (aHEWidgetNode = aVarF.f5341a) != null && aHERuntimeContext.t() == aHEWidgetNode.getAHERuntimeContext().t()) {
                if (aVarF.a()) {
                    aHERuntimeContext.f4867k.f5156c.addAll(aVarF.f5342b.f5156c);
                }
                aHEWidgetNode.bindRuntimeContext(aHERuntimeContext, true);
                if (aHERootView != null) {
                    aHERootView.setTag(2131362120, aHEWidgetNode);
                }
                return aHEWidgetNode;
            }
            return null;
        } catch (Exception e10) {
            AHEAppMonitor.k(this.f4913b, aHERuntimeContext.k(), "Render", "Render_Get_Expand_Tree_Crash", 40007, n4.a.a(e10));
            return null;
        }
    }

    public final void j(String str) {
        androidx.collection.f<String, a> fVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-491085815")) {
            iSurgeon.surgeon$dispatch("-491085815", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str) || (fVar = this.f5340d) == null) {
                return;
            }
            fVar.remove(str);
        }
    }
}
