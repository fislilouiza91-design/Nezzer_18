package com.twitter.sdk.android.core.identity;

import android.app.Activity;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static b b;
    public Serializable a;

    public static b b() {
        if (b == null) {
            b bVar = new b();
            bVar.a = new HashMap();
            try {
                throw null;
            } catch (Exception unused) {
                b = bVar;
            }
        }
        return b;
    }

    public boolean a(Activity activity, a aVar) {
        AtomicReference atomicReference = (AtomicReference) this.a;
        boolean z = false;
        if (atomicReference.get() != null) {
            com.twitter.sdk.android.core.i.b().getClass();
            return false;
        }
        if (aVar.a(activity)) {
            do {
                if (atomicReference.compareAndSet(null, aVar)) {
                    z = true;
                    break;
                }
            } while (atomicReference.get() == null);
            if (!z) {
                com.twitter.sdk.android.core.i.b().getClass();
            }
        }
        return z;
    }
}
