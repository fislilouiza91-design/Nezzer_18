package com.google.android.gms.common.internal;

import io.reactivex.internal.queue.MpscLinkedQueue;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w {
    public static final kotlin.reflect.jvm.internal.impl.name.c a(String str, kotlin.reflect.jvm.internal.impl.name.c cVar) {
        return cVar.a(kotlin.reflect.jvm.internal.impl.name.f.i(str));
    }

    public static boolean b(boolean z, boolean z2, io.reactivex.observers.c cVar, av1.f fVar, io.reactivex.disposables.b bVar, io.reactivex.internal.observers.e eVar) {
        if (eVar.d) {
            fVar.clear();
            bVar.dispose();
            return true;
        }
        if (!z || !z2) {
            return false;
        }
        if (bVar != null) {
            bVar.dispose();
        }
        cVar.onComplete();
        return true;
    }

    public static void c(MpscLinkedQueue mpscLinkedQueue, io.reactivex.observers.c cVar, io.reactivex.disposables.b bVar, io.reactivex.internal.observers.e eVar) {
        int iAddAndGet = 1;
        while (true) {
            MpscLinkedQueue mpscLinkedQueue2 = mpscLinkedQueue;
            io.reactivex.observers.c cVar2 = cVar;
            io.reactivex.disposables.b bVar2 = bVar;
            io.reactivex.internal.observers.e eVar2 = eVar;
            if (b(eVar.e, mpscLinkedQueue.isEmpty(), cVar2, mpscLinkedQueue2, bVar2, eVar2)) {
                return;
            }
            while (true) {
                boolean z = eVar2.e;
                Object objPoll = mpscLinkedQueue2.poll();
                boolean z2 = objPoll == null;
                boolean z3 = z2;
                if (b(z, z2, cVar2, mpscLinkedQueue2, bVar2, eVar2)) {
                    return;
                }
                if (z3) {
                    break;
                } else {
                    eVar2.a(cVar2, objPoll);
                }
            }
            iAddAndGet = eVar2.a.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            cVar = cVar2;
            mpscLinkedQueue = mpscLinkedQueue2;
            bVar = bVar2;
            eVar = eVar2;
        }
    }

    public static boolean d(long j, oz1.c cVar, Queue queue, AtomicLong atomicLong, yu1.e eVar) {
        boolean asBoolean;
        boolean asBoolean2;
        long j2 = j & Long.MIN_VALUE;
        while (true) {
            if (j2 != j) {
                try {
                    asBoolean = eVar.getAsBoolean();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.a(th);
                    asBoolean = true;
                }
                if (asBoolean) {
                    break;
                }
                Object objPoll = queue.poll();
                if (objPoll == null) {
                    cVar.onComplete();
                    return true;
                }
                cVar.onNext(objPoll);
                j2++;
            } else {
                try {
                    asBoolean2 = eVar.getAsBoolean();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.a(th2);
                    asBoolean2 = true;
                }
                if (asBoolean2) {
                    break;
                }
                if (queue.isEmpty()) {
                    cVar.onComplete();
                    return true;
                }
                j = atomicLong.get();
                if (j == j2) {
                    long jAddAndGet = atomicLong.addAndGet(-(j2 & Long.MAX_VALUE));
                    if ((Long.MAX_VALUE & jAddAndGet) == 0) {
                        return false;
                    }
                    j2 = jAddAndGet & Long.MIN_VALUE;
                    j = jAddAndGet;
                } else {
                    continue;
                }
            }
        }
        return true;
    }
}
