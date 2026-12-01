package com.ahe.android.hybridengine;

import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadLocal<r> f5313c = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AHERuntimeContext f5314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AHERenderOptions f5315b;

    public final AHERootView a(r rVar, AHEEngineConfig aHEEngineConfig, AHERuntimeContext aHERuntimeContext, g gVar) {
        ArrayList arrayList;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1722012915")) {
            return (AHERootView) iSurgeon.surgeon$dispatch("-1722012915", new Object[]{this, rVar, aHEEngineConfig, aHERuntimeContext, gVar});
        }
        AHEOptimizeRootView aHEOptimizeRootView = new AHEOptimizeRootView(aHERuntimeContext.q());
        AHERenderOptions aHERenderOptions = this.f5315b;
        f0<AHERootView> f0VarL = rVar.l(aHEOptimizeRootView, aHERuntimeContext, -1, aHERenderOptions);
        aHEOptimizeRootView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        aHEOptimizeRootView.setAHETemplateItem(aHERuntimeContext.k());
        if (gVar.e() != null) {
            aHEOptimizeRootView.setBindingXManagerWeakReference(gVar.e().f4894s);
        }
        if (f0VarL != null && f0VarL.f5124a != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon2, "1902012953")) {
                if (aHERuntimeContext.e0()) {
                    h hVarF = aHERuntimeContext.f();
                    if (hVarF != null && (arrayList = hVarF.f5156c) != null && arrayList.size() > 0) {
                        Iterator it = hVarF.f5156c.iterator();
                        while (it.hasNext()) {
                            int i10 = ((h.a) it.next()).f5162d;
                            boolean z10 = i10 != 100002;
                            boolean z11 = i10 < 71001 || i10 > 710010;
                            if (z10 && z11) {
                                zBooleanValue = false;
                                break;
                            }
                        }
                    } else {
                        zBooleanValue = false;
                        break;
                    }
                }
            } else {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1902012953", new Object[]{this, aHERuntimeContext})).booleanValue();
            }
            if (zBooleanValue) {
                if (aHERenderOptions.f() == 4) {
                    i4.d.d().g(f0VarL.f5124a, aHEEngineConfig.e(), aHERuntimeContext.k().getIdentifier());
                    return aHEOptimizeRootView;
                }
                i4.d.d().a(f0VarL.f5124a, aHERuntimeContext.k(), aHEEngineConfig.e());
            }
        }
        return aHEOptimizeRootView;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 5161. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ahe.android.hybridengine.s.run():void");
    }
}
