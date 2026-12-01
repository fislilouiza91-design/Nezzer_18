package com.uc.webview.internal.stats;

import android.os.Handler;
import android.os.Message;
import com.uc.webview.base.annotations.Interface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class StatsManager {
    private static volatile boolean a = false;
    private static volatile boolean b = false;
    private static long c = System.currentTimeMillis();
    private static final ArrayList d = new ArrayList();
    private static final ArrayList e = new ArrayList();
    public static final /* synthetic */ int f = 0;

    public static void c() {
        c = System.currentTimeMillis();
        synchronized (StatsManager.class) {
            try {
                ArrayList arrayList = d;
                if (arrayList.isEmpty()) {
                    return;
                }
                for (r<l> rVar : (ArrayList) arrayList.clone()) {
                    if (!rVar.isEmpty()) {
                        for (l lVar : rVar) {
                            String str = lVar.c().a;
                            HashMap mapG = lVar.g();
                            o.b.contains(str);
                            n.a(!o.a.contains(str), o.c.contains(str), str, mapG);
                        }
                        rVar.clear();
                    }
                }
                ArrayList<p> arrayList2 = e;
                if (arrayList2.isEmpty()) {
                    return;
                }
                for (p pVar : arrayList2) {
                    n.a(true, false, pVar.a, pVar.b);
                }
                e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Interface
    public static void commit(String str, Map<String, String> map) {
        k kVar = (k) com.uc.webview.stats.a.a.get(str);
        if (kVar != null) {
            com.uc.webview.base.task.c.a.a.a.execute(new q(Message.obtain(null, 1, kVar.a(map))));
        } else {
            com.uc.webview.base.task.c.a.a.a.execute(new q(Message.obtain(null, 4, new p(str, map))));
        }
    }

    @Interface
    public static void commitOnAppropriateTime() {
        if (b) {
            return;
        }
        com.uc.webview.base.task.c.a.a.a.execute(new q(Message.obtain((Handler) null, 3)));
        b = true;
    }

    public static boolean e() {
        return System.currentTimeMillis() - c > 300000;
    }

    @Interface
    public static void timeToCommit() {
        if (a) {
            return;
        }
        com.uc.webview.base.task.c.a.a.a.execute(new q(Message.obtain((Handler) null, 2)));
        a = true;
    }

    public static void a(r rVar) {
        synchronized (StatsManager.class) {
            d.add(rVar);
        }
    }
}
