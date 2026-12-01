package com.twitter.sdk.android.core.identity;

import android.app.Activity;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static b f49074b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Serializable f49075a;

    public static b b() {
        if (f49074b == null) {
            b bVar = new b();
            bVar.f49075a = new HashMap();
            try {
                throw null;
            } catch (Exception unused) {
                f49074b = bVar;
            }
        }
        return f49074b;
    }

    public boolean a(Activity activity, a aVar) {
        AtomicReference atomicReference = (AtomicReference) this.f49075a;
        boolean z12 = false;
        if (atomicReference.get() != null) {
            com.twitter.sdk.android.core.i.b().getClass();
            return false;
        }
        if (aVar.a(activity)) {
            do {
                if (atomicReference.compareAndSet(null, aVar)) {
                    z12 = true;
                    break;
                }
            } while (atomicReference.get() == null);
            if (!z12) {
                com.twitter.sdk.android.core.i.b().getClass();
            }
        }
        return z12;
    }
}
