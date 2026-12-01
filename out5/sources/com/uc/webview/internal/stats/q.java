package com.uc.webview.internal.stats;

import android.os.Message;
import com.uc.webview.base.Log;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q implements Runnable {
    public final Message a;

    public q(Message message) {
        this.a = message;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:? A[LOOP:1: B:47:0x00da->B:59:?, LOOP_END, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        Message message = this.a;
        int i = message.what;
        int iE = 0;
        if (i == 1) {
            Object obj = message.obj;
            if (obj instanceof l) {
                l lVar = (l) obj;
                if (o.d.contains(lVar.c().a)) {
                    String str = lVar.c().a;
                    HashMap mapG = lVar.g();
                    o.b.contains(str);
                    n.a(true ^ o.a.contains(str), o.c.contains(str), str, mapG);
                } else {
                    r<l> rVarC = lVar.c();
                    if (lVar.d()) {
                        r rVarC2 = lVar.c();
                        if (rVarC2.size() <= 50) {
                            if (lVar.h() * rVarC2.size() <= 10000) {
                                if (rVarC2.size() > 7) {
                                    Iterator<E> it = rVarC2.iterator();
                                    while (it.hasNext()) {
                                        iE += ((l) it.next()).e();
                                    }
                                    if (iE > 50000) {
                                    }
                                }
                                if (rVarC.isEmpty()) {
                                    rVarC.add(lVar);
                                } else {
                                    for (l lVar2 : rVarC) {
                                        if (!lVar2.a(lVar)) {
                                            lVar2.b(lVar);
                                            lVar.toString();
                                            int i2 = Log.c;
                                        }
                                    }
                                    rVarC.add(lVar);
                                }
                            }
                        }
                        int i3 = Log.c;
                    } else if (rVarC.isEmpty()) {
                        while (r2.hasNext()) {
                            if (!lVar2.a(lVar)) {
                                lVar2.b(lVar);
                                lVar.toString();
                                int i4 = Log.c;
                            }
                        }
                        rVarC.add(lVar);
                    } else {
                        rVarC.add(lVar);
                    }
                }
            }
        } else if (i == 2) {
            StatsManager.a = false;
            StatsManager.c();
        } else if (i == 3) {
            StatsManager.b = false;
            if (StatsManager.e()) {
                StatsManager.c();
            }
        } else if (i == 4) {
            Object obj2 = message.obj;
            if (obj2 instanceof p) {
                p pVar = (p) obj2;
                if (o.d.contains(pVar.a)) {
                    n.a(true, false, pVar.a, pVar.b);
                } else {
                    StatsManager.e.add(pVar);
                }
            }
        }
        message.recycle();
    }
}
