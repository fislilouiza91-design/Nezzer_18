package io.reactivex.internal.subscriptions;

import androidx.credentials.e;
import bv1.a;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.util.b;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oz1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum SubscriptionHelper implements d {
    CANCELLED;

    public static void deferredRequest(AtomicReference<d> atomicReference, AtomicLong atomicLong, long j12) {
        d dVar = atomicReference.get();
        if (dVar != null) {
            dVar.request(j12);
            return;
        }
        if (validate(j12)) {
            b.a(atomicLong, j12);
            d dVar2 = atomicReference.get();
            if (dVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    dVar2.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<d> atomicReference, AtomicLong atomicLong, d dVar) {
        if (!setOnce(atomicReference, dVar)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        dVar.request(andSet);
        return true;
    }

    public static boolean replace(AtomicReference<d> atomicReference, d dVar) {
        while (true) {
            d dVar2 = atomicReference.get();
            if (dVar2 != CANCELLED) {
                while (!atomicReference.compareAndSet(dVar2, dVar)) {
                    if (atomicReference.get() != dVar2) {
                    }
                }
                return true;
            }
            if (dVar == null) {
                return false;
            }
            dVar.cancel();
            return false;
        }
    }

    public static void reportMoreProduced(long j12) {
        a.b(new ProtocolViolationException(e.b(j12, "More produced than requested: ")));
    }

    public static void reportSubscriptionSet() {
        a.b(new ProtocolViolationException("Subscription already set!"));
    }

    public static boolean set(AtomicReference<d> atomicReference, d dVar) {
        while (true) {
            d dVar2 = atomicReference.get();
            if (dVar2 == CANCELLED) {
                if (dVar == null) {
                    return false;
                }
                dVar.cancel();
                return false;
            }
            do {
                if (atomicReference.compareAndSet(dVar2, dVar)) {
                    if (dVar2 == null) {
                        return true;
                    }
                    dVar2.cancel();
                    return true;
                }
            } while (atomicReference.get() == dVar2);
        }
    }

    public static boolean setOnce(AtomicReference<d> atomicReference, d dVar) {
        io.reactivex.internal.functions.a.b(dVar, "s is null");
        while (!atomicReference.compareAndSet(null, dVar)) {
            if (atomicReference.get() != null) {
                dVar.cancel();
                if (atomicReference.get() == CANCELLED) {
                    return false;
                }
                reportSubscriptionSet();
                return false;
            }
        }
        return true;
    }

    public static boolean validate(d dVar, d dVar2) {
        if (dVar2 == null) {
            a.b(new NullPointerException("next is null"));
            return false;
        }
        if (dVar == null) {
            return true;
        }
        dVar2.cancel();
        reportSubscriptionSet();
        return false;
    }

    @Override // oz1.d
    public void cancel() {
    }

    @Override // oz1.d
    public void request(long j12) {
    }

    public static boolean cancel(AtomicReference<d> atomicReference) {
        d andSet;
        d dVar = atomicReference.get();
        SubscriptionHelper subscriptionHelper = CANCELLED;
        if (dVar == subscriptionHelper || (andSet = atomicReference.getAndSet(subscriptionHelper)) == subscriptionHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static boolean validate(long j12) {
        if (j12 > 0) {
            return true;
        }
        a.b(new IllegalArgumentException(e.b(j12, "n > 0 required but it was ")));
        return false;
    }

    public static boolean setOnce(AtomicReference<d> atomicReference, d dVar, long j12) {
        if (!setOnce(atomicReference, dVar)) {
            return false;
        }
        dVar.request(j12);
        return true;
    }
}
