package com.google.firebase.components;

import androidx.annotation.GuardedBy;
import com.google.firebase.concurrent.UiExecutor;
import com.google.firebase.messaging.s;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements sk1.d, sk1.c {

    @GuardedBy("this")
    public final HashMap a = new HashMap();

    @GuardedBy("this")
    public ArrayDeque b = new ArrayDeque();
    public final UiExecutor c;

    public k(UiExecutor uiExecutor) {
        this.c = uiExecutor;
    }

    @Override // sk1.d
    public final void a(s sVar) {
        c(this.c, sVar);
    }

    @Override // sk1.d
    public final synchronized void b(sk1.b bVar) {
        bVar.getClass();
        if (this.a.containsKey(mk1.b.class)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a.get(mk1.b.class);
            concurrentHashMap.remove(bVar);
            if (concurrentHashMap.isEmpty()) {
                this.a.remove(mk1.b.class);
            }
        }
    }

    @Override // sk1.d
    public final synchronized void c(Executor executor, sk1.b bVar) {
        try {
            bVar.getClass();
            executor.getClass();
            if (!this.a.containsKey(mk1.b.class)) {
                this.a.put(mk1.b.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(mk1.b.class)).put(bVar, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized Set<Map.Entry<sk1.b<Object>, Executor>> d(sk1.a<?> aVar) {
        Map map;
        try {
            HashMap map2 = this.a;
            aVar.getClass();
            map = (Map) map2.get(null);
        } catch (Throwable th) {
            throw th;
        }
        return map == null ? Collections.EMPTY_SET : map.entrySet();
    }

    public final void e(sk1.a<?> aVar) {
        aVar.getClass();
        synchronized (this) {
            try {
                ArrayDeque arrayDeque = this.b;
                if (arrayDeque != null) {
                    arrayDeque.add(aVar);
                    return;
                }
                for (Map.Entry<sk1.b<Object>, Executor> entry : d(aVar)) {
                    entry.getValue().execute(new com.aliexpress.android.aeaicart.ui.g(entry, aVar, 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
