package j6;

import android.text.TextUtils;
import com.ahe.android.hybridengine.d0;
import com.ahe.android.hybridengine.h;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d5.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements e.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14212c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList<a> f14211b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f14210a = new HashMap();

    public b() {
        e.d().e(this);
    }

    @Override // d5.e.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-581683472")) {
            iSurgeon.surgeon$dispatch("-581683472", new Object[]{this});
            return;
        }
        int i10 = this.f14212c;
        if (i10 != 2) {
            this.f14212c = i10 + 1;
            return;
        }
        int i11 = 0;
        while (true) {
            CopyOnWriteArrayList<a> copyOnWriteArrayList = this.f14211b;
            if (i11 >= copyOnWriteArrayList.size()) {
                copyOnWriteArrayList.clear();
                this.f14212c = 0;
                return;
            } else {
                b(copyOnWriteArrayList.get(i11));
                i11++;
            }
        }
    }

    public final void b(a aVar) {
        List list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "942907362")) {
            iSurgeon.surgeon$dispatch("942907362", new Object[]{this, aVar});
            return;
        }
        if (aVar == null || TextUtils.isEmpty(aVar.f14209b) || (list = (List) this.f14210a.get(aVar.f14209b)) == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((d) it.next()).a(aVar);
        }
    }

    public final void c(c cVar) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-563420321")) {
            iSurgeon.surgeon$dispatch("-563420321", new Object[]{this, cVar});
            return;
        }
        while (true) {
            CopyOnWriteArrayList<a> copyOnWriteArrayList = this.f14211b;
            try {
                if (i10 >= copyOnWriteArrayList.size()) {
                    copyOnWriteArrayList.add(cVar);
                    return;
                } else if (copyOnWriteArrayList.get(i10).a(cVar)) {
                    return;
                } else {
                    i10++;
                }
            } catch (Throwable th2) {
                n4.a.b(th2);
                h hVar = new h("AHE");
                h.a aVar = new h.a("ControlEventCenter", "ControlEventCenter_Exception", 111001);
                aVar.f5163e = n4.a.a(th2);
                hVar.f5156c.add(aVar);
                AHEAppMonitor.h(hVar);
                return;
            }
        }
    }

    public final void d(d0 d0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1308611404")) {
            iSurgeon.surgeon$dispatch("1308611404", new Object[]{this, d0Var, "AHE_EVENT_PIPELINE_SCHEDULE"});
            return;
        }
        if (TextUtils.isEmpty("AHE_EVENT_PIPELINE_SCHEDULE")) {
            return;
        }
        HashMap map = this.f14210a;
        List list = (List) map.get("AHE_EVENT_PIPELINE_SCHEDULE");
        if (list != null) {
            list.add(d0Var);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(d0Var);
        map.put("AHE_EVENT_PIPELINE_SCHEDULE", arrayList);
    }
}
