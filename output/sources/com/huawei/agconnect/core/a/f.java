package com.huawei.agconnect.core.a;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends rl1.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ArrayList f46712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f46713c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f46714d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f46715e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rl1.e f46716a;

    public f(rl1.e eVar) {
        ArrayList<ul1.a> arrayList;
        this.f46716a = eVar;
        new g(f46712b);
        g gVar = new g(null);
        if (!(eVar instanceof tl1.d) || (arrayList = ((tl1.d) eVar).f69449h) == null) {
            return;
        }
        for (ul1.a aVar : arrayList) {
            aVar.getClass();
            gVar.f46717a.put(null, aVar);
        }
    }

    public static rl1.d c(String str) {
        rl1.d dVar;
        synchronized (f46713c) {
            try {
                dVar = (rl1.d) f46714d.get(str);
                if (dVar == null) {
                    "DEFAULT_INSTANCE".equals(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVar;
    }

    public static rl1.d d(rl1.e eVar, boolean z12) {
        rl1.d fVar;
        synchronized (f46713c) {
            HashMap map = f46714d;
            fVar = (rl1.d) map.get(eVar.getIdentifier());
            if (fVar == null || z12) {
                fVar = new f(eVar);
                map.put(eVar.getIdentifier(), fVar);
            }
        }
        return fVar;
    }

    public static synchronized void e(Context context) {
        if (f46714d.size() > 0) {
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
            HashMap map = rl1.f.f67534a;
            map.put("/agcgw/url", bVar);
            map.put("/agcgw/backurl", new d());
            map.put("/service/analytics/collector_url", new e());
            tl1.c.a(context);
            if (f46712b == null) {
                f46712b = new c(context).a();
            }
            d(aVar, true);
            f46715e = "DEFAULT_INSTANCE";
            ((tl1.e) aVar).a();
            Iterator it = a.f46710a.iterator();
            while (it.hasNext()) {
                ((rl1.a.InterfaceC0905a) it.next()).onFinish();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // rl1.d
    public final Context a() {
        return this.f46716a.getContext();
    }

    @Override // rl1.d
    public final rl1.e b() {
        return this.f46716a;
    }
}
