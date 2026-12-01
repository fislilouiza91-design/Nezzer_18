package com.google.firebase.components;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m<T> implements wk1.a<Set<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Set<wk1.a<T>> f46395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Set<T> f46396b;

    public m() {
        throw null;
    }

    public final synchronized void a() {
        try {
            Iterator<wk1.a<T>> it = this.f46395a.iterator();
            while (it.hasNext()) {
                this.f46396b.add(it.next().get());
            }
            this.f46395a = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // wk1.a
    public final Object get() {
        if (this.f46396b == null) {
            synchronized (this) {
                try {
                    if (this.f46396b == null) {
                        this.f46396b = Collections.newSetFromMap(new ConcurrentHashMap());
                        a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return Collections.unmodifiableSet(this.f46396b);
    }
}
