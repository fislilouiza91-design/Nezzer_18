package i5;

import android.text.TextUtils;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.optimize.widget.AHEOptimizeScrollerWidgetNode;
import com.ahe.android.hybridengine.view.AHENativeAutoLoopRecyclerView;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o implements AHENativeAutoLoopRecyclerView.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e5.c f13962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f13964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f13965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p4.g f13966e = new p4.g(-8975195222378757716L);

    public o(k kVar, e5.c cVar) {
        this.f13962a = cVar;
        AHEOptimizeScrollerWidgetNode aHEOptimizeScrollerWidgetNode = (AHEOptimizeScrollerWidgetNode) cVar.i();
        this.f13963b = aHEOptimizeScrollerWidgetNode.getItemWidget() == null ? 0 : aHEOptimizeScrollerWidgetNode.getItemWidget().size();
        this.f13964c = kVar;
        this.f13965d = (c) cVar.b();
    }

    @Override // com.ahe.android.hybridengine.view.AHENativeAutoLoopRecyclerView.b
    public final void onPageSelected(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-959044474")) {
            iSurgeon.surgeon$dispatch("-959044474", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        e5.c cVar = this.f13962a;
        int i11 = this.f13963b;
        if (i11 == 0) {
            AHERuntimeContext aHERuntimeContext = cVar.i().getAHERuntimeContext();
            TextUtils.isEmpty(aHERuntimeContext.m());
            ArrayList arrayList = new ArrayList();
            System.nanoTime();
            aHERuntimeContext.k();
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Engine", "Engine_Render", 200000);
            aVar.f5163e = androidx.appcompat.view.menu.c.a(i10, "position=");
            arrayList.add(aVar);
            return;
        }
        AHERuntimeContext aHERuntimeContext2 = cVar.i().getAHERuntimeContext();
        if (aHERuntimeContext2 == null) {
            return;
        }
        AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = (AHENativeAutoLoopRecyclerView) aHERuntimeContext2.K();
        if (aHENativeAutoLoopRecyclerView != null) {
            aHENativeAutoLoopRecyclerView.setSaveInstanceState(null);
            k kVar = this.f13964c;
            boolean z10 = kVar.f13931h;
            p4.g gVar = this.f13966e;
            if (z10) {
                gVar.f(i10 % i11);
            } else {
                gVar.f(i10);
            }
            kVar.p(gVar.f15251d);
            this.f13965d.k(gVar);
            return;
        }
        com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContext2.m());
        hVar.f5155b = aHERuntimeContext2.k();
        com.ahe.android.hybridengine.h.a aVar2 = new com.ahe.android.hybridengine.h.a("Engine", "Engine_Render", 200001);
        aVar2.f5163e = "flattenWidgetNode isnullweakReferenceView isnull";
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("thread info:");
            sb2.append(Thread.currentThread().getName());
            AHEWidgetNode aHEWidgetNodeB0 = aHERuntimeContext2.b0();
            if (aHEWidgetNodeB0 != null) {
                sb2.append("expandedWT != null\n ");
                if (aHEWidgetNodeB0.getReferenceNode() == null) {
                    sb2.append("flatten == null");
                }
            } else {
                sb2.append("expandedWT == null\n ");
            }
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace != null) {
                for (int i12 = 0; i12 < stackTrace.length; i12++) {
                    sb2.append(stackTrace[i12].getClassName() + Constants.Prefix.COLOR_PREFIX + stackTrace[i12].getMethodName() + " #" + stackTrace[i12].getLineNumber() + "\n");
                }
            }
            b5.b.a(sb2.toString());
            aVar2.f5163e += sb2.toString();
            hVar.f5156c.add(aVar2);
            AHEAppMonitor.h(hVar);
        } catch (Throwable th2) {
            try {
                n4.a.b(th2);
            } finally {
                hVar.f5156c.add(aVar2);
                AHEAppMonitor.h(hVar);
            }
        }
    }
}
