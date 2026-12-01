package com.huawei.agconnect.core.a;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends rl1.d {
    public static ArrayList b;
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public static String e;
    public final rl1.e a;

    public f(rl1.e eVar) {
        ArrayList<ul1.a> arrayList;
        this.a = eVar;
        new g(b);
        g gVar = new g(null);
        if (!(eVar instanceof tl1.d) || (arrayList = ((tl1.d) eVar).h) == null) {
            return;
        }
        for (ul1.a aVar : arrayList) {
            aVar.getClass();
            gVar.a.put(null, aVar);
        }
    }

    public static rl1.d c(String str) {
        rl1.d dVar;
        synchronized (c) {
            try {
                dVar = (rl1.d) d.get(str);
                if (dVar == null) {
                    "DEFAULT_INSTANCE".equals(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    public static rl1.d d(rl1.e eVar, boolean z) {
        rl1.d fVar;
        synchronized (c) {
            HashMap map = d;
            fVar = (rl1.d) map.get(eVar.getIdentifier());
            if (fVar == null || z) {
                fVar = new f(eVar);
                map.put(eVar.getIdentifier(), fVar);
            }
        }
        return fVar;
    }

    public static synchronized void e(Context context) {
        if (d.size() > 0) {
            return;
        }
        f(context, sl1.a.b(context));
    }

    public static synchronized void f(Context context, sl1.a aVar) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            b bVar = new b();
            HashMap map = rl1.f.a;
            map.put("/agcgw/url", bVar);
            map.put("/agcgw/backurl", new d());
            map.put("/service/analytics/collector_url", new e());
            tl1.c.a(context);
            if (b == null) {
                b = new c(context).a();
            }
            d(aVar, true);
            e = "DEFAULT_INSTANCE";
            ((tl1.e) aVar).a();
            Iterator it = a.a.iterator();
            while (it.hasNext()) {
                ((rl1.a.InterfaceC0123a) it.next()).onFinish();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // rl1.d
    public final Context a() {
        return this.a.getContext();
    }

    @Override // rl1.d
    public final rl1.e b() {
        return this.a;
    }
}
