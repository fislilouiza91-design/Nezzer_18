package mh;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import oh.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements oh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f61832a;

    @Override // oh.e
    public final h b() {
        c cVar = this.f61832a;
        if (cVar == null) {
            return null;
        }
        if (cVar.f61830f >= a.b().f61822g) {
            cVar.f61831g = true;
            cVar.f61827c = "";
            return null;
        }
        try {
            cVar.a();
        } catch (Throwable th2) {
            ph.e.h("SipStrategyList", th2, new Object[0]);
        }
        ArrayList arrayList = cVar.f61825a;
        if (arrayList == null || arrayList.isEmpty()) {
            cVar.f61827c = "";
            return null;
        }
        b bVar = (b) arrayList.get(0);
        if (bVar == null) {
            cVar.f61827c = "";
            return null;
        }
        if (bVar.f61824b >= a.b().f61821f) {
            cVar.f61827c = "";
            return null;
        }
        h hVar = new h();
        String str = bVar.f61823a;
        hVar.f64249a = str;
        hVar.f64251c = 2;
        hVar.f64252d = 2;
        cVar.f61827c = str;
        return hVar;
    }

    @Override // oh.e
    public final void c(oh.b bVar) {
        ArrayList<b> arrayList;
        b bVar2;
        c cVar = this.f61832a;
        if (cVar != null) {
            boolean zA = bVar.a();
            if (TextUtils.isEmpty(cVar.f61827c) || (arrayList = cVar.f61825a) == null || arrayList.isEmpty() || (bVar2 = (b) arrayList.get(0)) == null || !cVar.f61827c.equalsIgnoreCase(bVar2.f61823a)) {
                return;
            }
            if (zA) {
                bVar2.f61824b = 0;
                cVar.f61830f = 0;
            } else {
                bVar2.f61824b++;
                cVar.f61830f++;
                Collections.sort(arrayList, cVar.f61828d);
            }
            if (ph.e.f65685a) {
                if (arrayList.size() == 0) {
                    ph.e.f("", "sipConnStrategyList is Empty");
                    return;
                }
                for (b bVar3 : arrayList) {
                    ph.e.f("SipStrategyList", "ip", bVar3.f61823a, "failCount", Integer.valueOf(bVar3.f61824b));
                }
                ph.e.f("SipStrategyList", "amdcSipFailCountAll", Integer.valueOf(cVar.f61830f), "AmdcSipFailCountAll config", Integer.valueOf(a.b().f61822g));
            }
        }
    }
}
